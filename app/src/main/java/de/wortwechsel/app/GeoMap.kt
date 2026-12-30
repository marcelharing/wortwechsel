package de.wortwechsel.app

import android.graphics.Color as AndroidColor
import android.graphics.drawable.GradientDrawable
import android.graphics.Typeface
import android.os.Build
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.DialogWindowProvider
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.mapsforge.core.graphics.Canvas
import org.mapsforge.core.model.BoundingBox
import org.mapsforge.core.model.LatLong
import org.mapsforge.core.model.Point
import org.mapsforge.core.model.Rotation
import org.mapsforge.map.android.graphics.AndroidGraphicFactory
import org.mapsforge.map.android.util.AndroidUtil
import org.mapsforge.map.android.view.MapView
import org.mapsforge.map.layer.Layer
import org.mapsforge.map.layer.overlay.Marker
import org.mapsforge.map.layer.renderer.TileRendererLayer
import org.mapsforge.map.reader.MapFile
import org.mapsforge.map.rendertheme.XmlRenderTheme
import org.mapsforge.map.rendertheme.XmlRenderThemeMenuCallback
import org.mapsforge.map.rendertheme.XmlThemeResourceProvider
import java.io.ByteArrayInputStream
import java.io.File
import java.nio.charset.StandardCharsets

internal class GeoMapState {
    var center = LatLong(30.0, 10.0)
    var zoom: Byte = 2
    val markers = mutableStateListOf<LatLong>()
}

@Composable
internal fun GeoMapDialog(
    state: GeoMapState,
    language: Language,
    mapBackground: Color,
    mapInk: Color,
    onClose: () -> Unit
) {
    val uriHandler = LocalUriHandler.current
    var mapView by remember { mutableStateOf<MapView?>(null) }
    fun t(de: String, en: String, it: String = de, fr: String = de, es: String = de, nl: String = de, pl: String = de, pt: String = de, cs: String = de) = Text(de, en, it, fr, es, nl, pl, pt, cs)[language]
    val backgroundArgb = mapBackground.toArgb()
    val foregroundArgb = mapInk.toArgb()
    DisposableEffect(Unit) {
        onDispose {
            mapView?.let {
                state.center = it.model.mapViewPosition.center
                state.zoom = it.model.mapViewPosition.zoomLevel
                it.destroyAll()
            }
        }
    }
    Dialog(onDismissRequest = onClose, properties = DialogProperties(
        usePlatformDefaultWidth = false,
        decorFitsSystemWindows = false
    )) {
        val composeView = LocalView.current
        DisposableEffect(composeView, backgroundArgb, mapBackground) {
            val window = (composeView.parent as? DialogWindowProvider)?.window
            val oldStatusColor = window?.statusBarColor
            val oldNavigationColor = window?.navigationBarColor
            val oldLightStatus = window?.decorView?.systemUiVisibility ?: 0
            window?.apply {
                addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
                clearFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)
                attributes = attributes.apply { dimAmount = 0f }
                statusBarColor = AndroidColor.TRANSPARENT
                navigationBarColor = AndroidColor.TRANSPARENT
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    isNavigationBarContrastEnforced = false
                }
                WindowCompat.getInsetsController(this, decorView).apply {
                    isAppearanceLightStatusBars = mapBackground.luminance() > 0.5f
                    isAppearanceLightNavigationBars = mapBackground.luminance() > 0.5f
                }
            }
            onDispose {
                window?.apply {
                    if (oldStatusColor != null) statusBarColor = oldStatusColor
                    if (oldNavigationColor != null) navigationBarColor = oldNavigationColor
                    decorView.systemUiVisibility = oldLightStatus
                }
            }
        }
        Surface(Modifier.fillMaxSize(), color = mapBackground) {
            Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.systemBars)) {
                AndroidView(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    factory = { ctx ->
                        AndroidGraphicFactory.createInstance(ctx.applicationContext)
                        val file = File(ctx.filesDir, "world-geo-v2.map")
                        if (!file.exists()) {
                            val temporary = File(ctx.filesDir, "world-geo-v2.tmp")
                            ctx.assets.open("world.map").use { input ->
                                temporary.outputStream().use { output -> input.copyTo(output) }
                            }
                            check(temporary.renameTo(file)) { "Unable to install offline map" }
                        }
                        val root = FrameLayout(ctx)
                        root.setBackgroundColor(backgroundArgb)
                        val map = MapView(ctx).apply {
                            mapView = this
                            setBackgroundColor(backgroundArgb)
                            setBuiltInZoomControls(false)
                            model.mapViewPosition.setZoomLevelMin(3)
                            model.mapViewPosition.setZoomLevelMax(12)
                            val cache = AndroidUtil.createTileCache(ctx, "geo-map",
                                model.displayModel.tileSize, 1f, model.frameBufferModel.overdrawFactor)
                            val mapFile = MapFile(file)
                            model.mapViewPosition.setMapLimit(mapFile.boundingBox())
                            val renderer = TileRendererLayer(cache, mapFile, model.mapViewPosition, AndroidGraphicFactory.INSTANCE)
                            val backgroundHex = "#%06X".format(0xFFFFFF and backgroundArgb)
                            val foregroundHex = "#%06X".format(0xFFFFFF and foregroundArgb)
                            val theme = """
                                <?xml version="1.0" encoding="UTF-8"?>
                                <rendertheme xmlns="http://mapsforge.org/renderTheme" version="4" map-background="$backgroundHex">
                                    <rule e="way" k="natural" v="coastline"><line stroke="$foregroundHex" stroke-width="1"/></rule>
                                    <rule e="way" k="boundary" v="administrative"><line stroke="$foregroundHex" stroke-width="1"/></rule>
                                    <rule e="node" k="place" v="city" zoom-min="6">
                                        <circle r="2" fill="$foregroundHex"/>
                                        <caption k="name" font-size="11" fill="$foregroundHex" stroke="$backgroundHex" stroke-width="2" dy="7"/>
                                    </rule>
                                </rendertheme>
                            """.trimIndent()
                            renderer.setXmlRenderTheme(GeoXmlRenderTheme(theme))
                            layerManager.layers.add(renderer)
                            layerManager.layers.add(object : Layer() {
                                override fun draw(boundingBox: BoundingBox, zoomLevel: Byte, canvas: Canvas, topLeftPoint: Point, rotation: Rotation) = Unit
                                override fun onTap(tapLatLong: LatLong, layerXY: Point?, tapXY: Point?): Boolean {
                                    if (state.markers.size == 2) state.markers.removeAt(0)
                                    state.markers.add(tapLatLong)
                                    return true
                                }
                            })
                            setCenter(state.center)
                            setZoomLevel(state.zoom)
                        }
                        root.addView(map, FrameLayout.LayoutParams(
                            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT
                        ))
                        val controls = LinearLayout(ctx).apply {
                            orientation = LinearLayout.VERTICAL
                            setPadding(16, 12, 16, 16)
                            setBackgroundColor(backgroundArgb)
                            elevation = 12f
                            val bar = LinearLayout(ctx).apply {
                                orientation = LinearLayout.HORIZONTAL
                                gravity = Gravity.CENTER_VERTICAL
                            }
                            val back = TextView(ctx).apply {
                                text = t("‹  Zurück zur Frage", "‹  Back to question", "‹  Torna alla domanda", "‹  Retour à la question", "‹  Volver a la pregunta", "‹  Terug naar de vraag", "‹  Wróć do pytania", "‹  Voltar à pergunta", "‹  Zpět k otázce")
                                textSize = 17f
                                typeface = Typeface.DEFAULT_BOLD
                                setTextColor(foregroundArgb)
                                setPadding(0, 8, 20, 8)
                                setOnClickListener { onClose() }
                            }
                            val clear = TextView(ctx).apply {
                                text = t("Marker löschen", "Clear markers", "Cancella i marcatori", "Effacer les repères", "Borrar marcadores", "Markeringen wissen", "Usuń znaczniki", "Apagar marcadores", "Smazat značky")
                                textSize = 14f
                                setTextColor(foregroundArgb)
                                setPadding(16, 8, 8, 8)
                                setOnClickListener { state.markers.clear() }
                            }
                            bar.addView(back, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
                            bar.addView(clear)
                            addView(bar)
                            addView(TextView(ctx).apply {
                                text = t("Tippt auf die Karte, um bis zu zwei Orte zu markieren.",
                                    "Tap the map to mark up to two places.", "Toccate la mappa per segnare fino a due luoghi.", "Touchez la carte pour marquer jusqu’à deux lieux.", "Tocad el mapa para marcar hasta dos lugares.", "Tik op de kaart om maximaal twee plaatsen te markeren.", "Dotknijcie mapy, aby zaznaczyć maksymalnie dwa miejsca.", "Toquem no mapa para marcar até dois lugares.", "Klepnutím na mapu označte až dvě místa.")
                                textSize = 12f
                                setTextColor(foregroundArgb)
                            })
                            addView(TextView(ctx).apply {
                                text = t("© OpenStreetMap-Mitwirkende · ODbL",
                                    "© OpenStreetMap contributors · ODbL",
                                    "© Collaboratori di OpenStreetMap · ODbL",
                                    "© contributeurs OpenStreetMap · ODbL",
                                    "© colaboradores de OpenStreetMap · ODbL",
                                    "© OpenStreetMap-bijdragers · ODbL",
                                    "© współtwórcy OpenStreetMap · ODbL",
                                    "© contribuidores do OpenStreetMap · ODbL",
                                    "© přispěvatelé OpenStreetMap · ODbL")
                                textSize = 11f
                                setTextColor(foregroundArgb)
                                setPadding(0, 5, 0, 0)
                                isClickable = true
                                setOnClickListener {
                                    uriHandler.openUri("https://www.openstreetmap.org/copyright")
                                }
                            })
                        }
                        root.addView(controls, FrameLayout.LayoutParams(
                            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.TOP
                        ))
                        root
                    },
                    update = { view ->
                        val map = (view as FrameLayout).getChildAt(0) as MapView
                        val layers = map.layerManager.layers
                        val previous = (0 until layers.size()).map { layers[it] }.filterIsInstance<Marker>()
                        previous.forEach { layers.remove(it); it.onDestroy() }
                        state.markers.forEach { position ->
                            val drawable = GradientDrawable().apply {
                                shape = GradientDrawable.OVAL
                                setColor(foregroundArgb)
                                setStroke(3, backgroundArgb)
                                setSize(28, 28)
                            }
                            layers.add(Marker(position, AndroidGraphicFactory.convertToBitmap(drawable), 0, 0))
                        }
                        map.layerManager.redrawLayers()
                    }
                )
            }
        }
    }
}

private class GeoXmlRenderTheme(private val xml: String) : XmlRenderTheme {
    override fun getMenuCallback(): XmlRenderThemeMenuCallback? = null
    override fun getRelativePathPrefix(): String = ""
    override fun getRenderThemeAsStream() =
        ByteArrayInputStream(xml.toByteArray(StandardCharsets.UTF_8))
    override fun getResourceProvider(): XmlThemeResourceProvider? = null
    override fun setMenuCallback(menuCallback: XmlRenderThemeMenuCallback?) = Unit
    override fun setResourceProvider(resourceProvider: XmlThemeResourceProvider?) = Unit
}
