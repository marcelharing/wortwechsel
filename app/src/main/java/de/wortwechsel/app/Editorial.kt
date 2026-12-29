package de.wortwechsel.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.Hyphens
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

private val gloock = FontFamily(Font(R.font.gloock_regular))
private val inter = FontFamily(Font(R.font.inter_regular))
private val defaults = Typography()

internal val editorialTypography = Typography(
    headlineLarge = defaults.headlineLarge.copy(fontFamily = gloock),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = gloock),
    titleLarge = defaults.titleLarge.copy(fontFamily = inter),
    titleMedium = defaults.titleMedium.copy(fontFamily = inter, fontWeight = FontWeight.Normal),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = inter),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = inter),
    bodySmall = defaults.bodySmall.copy(fontFamily = inter),
    labelLarge = defaults.labelLarge.copy(fontFamily = inter, fontWeight = FontWeight.Normal),
    labelMedium = defaults.labelMedium.copy(fontFamily = inter, fontWeight = FontWeight.Normal)
)

private fun Modifier.editorialScroll(state: ScrollState, ink: Color): Modifier =
    drawWithContent {
        drawContent()
        if (state.maxValue > 0 && state.viewportSize > 0) {
            val inset = 4.dp.toPx()
            val width = 3.dp.toPx()
            val available = (size.height - inset * 2).coerceAtLeast(0f)
            val contentHeight = state.viewportSize.toFloat() + state.maxValue
            val thumb = (available * state.viewportSize / contentHeight)
                .coerceIn(minOf(24.dp.toPx(), available), available)
            val top = inset + (available - thumb) * state.value.toFloat() / state.maxValue
            drawRoundRect(
                color = ink.copy(alpha = 0.6f),
                topLeft = Offset(size.width - inset - width, top),
                size = Size(width, thumb),
                cornerRadius = CornerRadius(width / 2)
            )
        }
    }.verticalScroll(state)

internal fun Modifier.editorialScroll(): Modifier = composed {
    editorialScroll(rememberScrollState(), MaterialTheme.colorScheme.onSurface)
}

internal fun Modifier.editorialScroll(state: ScrollState): Modifier = composed {
    editorialScroll(state, MaterialTheme.colorScheme.onSurface)
}

@Composable
internal fun Opener(language: Language) {
    val ink = MaterialTheme.colorScheme.onSurface
    val background = MaterialTheme.colorScheme.background
    val textMeasurer = rememberTextMeasurer()
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val layoutWidth = maxWidth.coerceAtMost(440.dp)
        val w = layoutWidth.value
        Column(Modifier.align(Alignment.TopCenter).width(layoutWidth)) {
            Canvas(
                Modifier.width(layoutWidth).height((w * .80f).dp)
                    .clearAndSetSemantics { contentDescription = "Wortwechsel" }
            ) {
                val u = size.width
                val stroke = Stroke(width = u * .00671875f)
                // Both bubbles share a mild counter-clockwise tilt, as in the wordmark.
                val tilt = -7f

                // Rounded bubble holding "Wort", sitting upper-left.
                val wc = Offset(u * .315f, u * .19f)
                val hw = u * .272f
                val hh = u * .128f
                val wr = u * .092f
                val left = wc.x - hw
                val right = wc.x + hw
                val top = wc.y - hh
                val bottom = wc.y + hh
                val wortBubble = Path().apply {
                    moveTo(left + wr, top)
                    lineTo(right - wr, top)
                    quadraticTo(right, top, right, top + wr)
                    // Tail flicks out to the right, into the gap above the oval.
                    lineTo(right, wc.y - hh * .12f)
                    lineTo(right + u * .078f, wc.y + hh * .58f)
                    lineTo(right, wc.y + hh * .30f)
                    lineTo(right, bottom - wr)
                    quadraticTo(right, bottom, right - wr, bottom)
                    lineTo(left + wr, bottom)
                    quadraticTo(left, bottom, left, bottom - wr)
                    lineTo(left, top + wr)
                    quadraticTo(left, top, left + wr, top)
                    close()
                }

                // Oval bubble holding "Wechsel", layered over the lower-right of the first.
                val oc = Offset(u * .594f, u * .452f)
                val orx = u * .320f
                val ory = u * .202f
                fun ovalPoint(degrees: Float): Offset {
                    val angle = Math.toRadians(degrees.toDouble())
                    return Offset(
                        oc.x + orx * cos(angle).toFloat(),
                        oc.y + ory * sin(angle).toFloat()
                    )
                }
                val wechselBubble = Path().apply {
                    // Keep the oval round; omit only a short lower-left arc for the triangular tail.
                    val start = 145f
                    val end = 480f
                    val first = ovalPoint(start)
                    moveTo(first.x, first.y)
                    val steps = 160
                    for (step in 1..steps) {
                        val point = ovalPoint(start + (end - start) * step / steps)
                        lineTo(point.x, point.y)
                    }
                    // Short pointed tail, attached only to the lower-left edge.
                    lineTo(oc.x - orx * .97f, oc.y + ory * 1.18f)
                    close()
                }

                rotate(tilt, pivot = wc) {
                    drawPath(wortBubble, background)
                    drawPath(wortBubble, ink, style = stroke)
                }
                rotate(tilt, pivot = oc) {
                    drawPath(wechselBubble, background)
                    drawPath(wechselBubble, ink, style = stroke)
                }

                // Fit each word to its bubble so it grows with the layout but never overflows.
                fun fittedSize(text: String, targetWidth: Float): Float {
                    val probe = textMeasurer.measure(text, TextStyle(fontFamily = gloock, fontSize = 100.sp, color = ink))
                    return 100f * targetWidth / probe.size.width
                }

                val wortStyle = TextStyle(fontFamily = gloock, fontSize = fittedSize("Wort", hw * 2f * .79f).sp, color = ink)
                val wort = textMeasurer.measure("Wort", wortStyle)
                rotate(tilt, pivot = wc) {
                    drawText(wort, topLeft = Offset(wc.x - wort.size.width / 2f, wc.y - wort.size.height / 2f))
                }

                val wechselStyle = TextStyle(fontFamily = gloock, fontSize = fittedSize("Wechsel", orx * 2f * .89f).sp, color = ink)
                val wechsel = textMeasurer.measure("Wechsel", wechselStyle)
                rotate(tilt, pivot = oc) {
                    drawText(wechsel, topLeft = Offset(oc.x - wechsel.size.width / 2f, oc.y - wechsel.size.height / 2f))
                }
            }
            Spacer(Modifier.height((w * .03f).dp))
            HomeTagline(language, layoutWidth, Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

private val taglineOpening = Text("Gute", "Good", "Le belle", "Les belles", "Las buenas", "Goede", "Dobre", "Boas", "Dobré")
private val taglineSubject = Text("Gespräche", "conversations", "conversazioni", "conversations", "conversaciones", "gesprekken", "rozmowy", "conversas", "rozhovory")
private val taglineVerb = Text("beginnen", "start", "iniziano", "commencent", "empiezan", "beginnen", "zaczynają się", "começam", "začínají")
private val taglineEmphasis = Text("hier", "here", "qui", "ici", "aquí", "hier", "tutaj", "aqui", "tady")

@Composable
private fun HomeTagline(language: Language, width: Dp, modifier: Modifier) {
    val opening = taglineOpening[language]
    val subject = taglineSubject[language]
    val verb = taglineVerb[language]
    val emphasis = taglineEmphasis[language]
    val density = LocalDensity.current
    val measurer = rememberTextMeasurer(cacheSize = 48)
    val headline = MaterialTheme.typography.headlineLarge
    val gap = 12.dp
    val gapPx = with(density) { gap.roundToPx() }
    val availablePx = with(density) { width.roundToPx() }
    val minimumSize = 28f
    val preferredSize = (width.value * .14f).coerceAtLeast(minimumSize)

    fun lineStyle(size: Float) = headline.copy(fontSize = size.sp, lineHeight = (size * 1.09f).sp)
    fun closingStyle(size: Float, proportion: Float) =
        headline.copy(fontSize = (size * proportion).sp, lineHeight = (size * 1.36f).sp)

    fun requiredWidth(size: Float): Int {
        fun measure(text: String, style: TextStyle) =
            measurer.measure(text, style, maxLines = 1, softWrap = false).size.width

        return maxOf(
            measure(opening, lineStyle(size)),
            measure(subject, lineStyle(size)),
            measure(verb, closingStyle(size, .748f)) + gapPx +
                measure(emphasis, closingStyle(size, 1.25f))
        )
    }

    val preferredWidth = requiredWidth(preferredSize)
    var fittedSize = preferredSize
    var fittedWidth = preferredWidth
    if (preferredWidth > availablePx) {
        fittedSize = minimumSize
        fittedWidth = requiredWidth(minimumSize)
        if (fittedWidth <= availablePx) {
            // Measure at each step so fitting also works with nonlinear system font scaling.
            var upperSize = preferredSize
            repeat(8) {
                val candidate = (fittedSize + upperSize) / 2f
                val candidateWidth = requiredWidth(candidate)
                if (candidateWidth <= availablePx) {
                    fittedSize = candidate
                    fittedWidth = candidateWidth
                } else {
                    upperSize = candidate
                }
            }
        }
    }

    val fitsOnThreeLines = fittedWidth <= availablePx
    val blockWidth = if (fitsOnThreeLines) with(density) { fittedWidth.toDp() } else width
    val mainStyle = lineStyle(fittedSize).copy(lineBreak = LineBreak.Paragraph)
    val verbStyle = closingStyle(fittedSize, .748f)
    val emphasisStyle = closingStyle(fittedSize, 1.25f)
    Column(modifier.width(blockWidth)) {
        Text(opening, Modifier.fillMaxWidth(), style = mainStyle, textAlign = TextAlign.Start)
        Text(subject, Modifier.fillMaxWidth(), style = mainStyle, textAlign = TextAlign.End)
        if (fitsOnThreeLines) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text(verb, Modifier.alignByBaseline(), style = verbStyle, softWrap = false)
                Spacer(Modifier.width(gap))
                Text(emphasis, Modifier.alignByBaseline(), style = emphasisStyle, softWrap = false)
            }
        } else {
            val closing = buildAnnotatedString {
                append(verb)
                append(" ")
                withStyle(SpanStyle(fontSize = emphasisStyle.fontSize)) { append(emphasis) }
            }
            Text(
                closing,
                Modifier.fillMaxWidth(),
                style = verbStyle.copy(lineBreak = LineBreak.Paragraph),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
internal fun ModeLink(title: String, onClick: () -> Unit) {
    val ink = MaterialTheme.colorScheme.onSurface
    HorizontalDivider(color = ink)
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 52.dp).padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val actionStyle = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp, lineHeight = 24.sp)
        Text(title, Modifier.weight(1f), style = actionStyle)
        Text(">>", style = actionStyle)
    }
}

@Composable
internal fun DeckLink(deck: Deck, language: Language, onClick: () -> Unit) {
    val ink = MaterialTheme.colorScheme.onSurface
    HorizontalDivider(color = ink)
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 72.dp).padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(deck.title[language], style = MaterialTheme.typography.headlineMedium, fontSize = 25.sp, lineHeight = 31.sp)
            Spacer(Modifier.height(5.dp))
            Text(deck.description[language], style = MaterialTheme.typography.bodyMedium)
            deck.profile?.let {
                Spacer(Modifier.height(12.dp))
                DeckProfileView(it, language)
            }
        }
        Spacer(Modifier.width(12.dp))
        Text(">>", style = MaterialTheme.typography.titleLarge)
    }
}

private enum class ProfileIcon { THINKING, LIGHTNESS, DEPTH }

@Composable
internal fun DeckProfileView(profile: DeckProfile, language: Language) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        ProfileRow(Text("Denken", "Thinking", "Riflessione", "Réflexion", "Reflexión", "Nadenken", "Refleksja", "Reflexão", "Přemýšlení")[language], profile.thinking, ProfileIcon.THINKING, language)
        ProfileRow(Text("Leichtigkeit", "Lightness", "Leggerezza", "Légèreté", "Ligereza", "Luchtigheid", "Lekkość", "Leveza", "Lehkost")[language], profile.lightness, ProfileIcon.LIGHTNESS, language)
        ProfileRow(Text("Tiefe", "Depth", "Profondità", "Profondeur", "Profundidad", "Diepgang", "Głębia", "Profundidade", "Hloubka")[language], profile.depth, ProfileIcon.DEPTH, language)
    }
}

@Composable
private fun ProfileRow(label: String, value: Int, icon: ProfileIcon, language: Language) {
    val ink = MaterialTheme.colorScheme.onSurface
    Row(
        Modifier.widthIn(max = 220.dp).fillMaxWidth().clearAndSetSemantics {
            contentDescription = Text("$label: $value von 3", "$label: $value out of 3", "$label: $value su 3", "$label : $value sur 3", "$label: $value de 3", "$label: $value van 3", "$label: $value z 3", "$label: $value em 3", "$label: $value ze 3")[language]
        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileSymbol(icon)
        Spacer(Modifier.width(8.dp))
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            repeat(3) { index ->
                Canvas(Modifier.size(7.dp)) {
                    drawCircle(ink, style = if (index < value) androidx.compose.ui.graphics.drawscope.Fill else Stroke(width = 1.dp.toPx()))
                }
            }
        }
    }
}

@Composable
private fun ProfileSymbol(icon: ProfileIcon) {
    val ink = MaterialTheme.colorScheme.onSurface
    Canvas(Modifier.size(19.dp)) {
        scale(size.width / 24f, size.height / 24f, pivot = Offset.Zero) {
            val stroke = Stroke(width = 1.5f, cap = StrokeCap.Round)
            when (icon) {
                ProfileIcon.THINKING -> {
                    val bulb = Path().apply {
                        moveTo(8f, 16f)
                        cubicTo(8f, 14f, 5f, 12.5f, 5f, 9f)
                        cubicTo(5f, 5f, 8f, 2f, 12f, 2f)
                        cubicTo(16f, 2f, 19f, 5f, 19f, 9f)
                        cubicTo(19f, 12.5f, 16f, 14f, 16f, 16f)
                        close()
                    }
                    drawPath(bulb, ink, style = stroke)
                    drawLine(ink, Offset(8.5f, 19f), Offset(15.5f, 19f), 1.5f, cap = StrokeCap.Round)
                    drawLine(ink, Offset(10f, 22f), Offset(14f, 22f), 1.5f, cap = StrokeCap.Round)
                }
                ProfileIcon.LIGHTNESS -> {
                    drawCircle(ink, radius = 9f, center = Offset(12f, 12f), style = stroke)
                    drawCircle(ink, radius = 1f, center = Offset(9f, 10f))
                    drawCircle(ink, radius = 1f, center = Offset(15f, 10f))
                    val smile = Path().apply {
                        moveTo(8f, 14f)
                        quadraticTo(12f, 18f, 16f, 14f)
                    }
                    drawPath(smile, ink, style = stroke)
                }
                ProfileIcon.DEPTH -> {
                    val heart = Path().apply {
                        moveTo(12f, 21f)
                        cubicTo(10f, 19f, 3f, 14f, 3f, 8.5f)
                        cubicTo(3f, 3f, 9f, 2f, 12f, 6f)
                        cubicTo(15f, 2f, 21f, 3f, 21f, 8.5f)
                        cubicTo(21f, 14f, 14f, 19f, 12f, 21f)
                        close()
                    }
                    drawPath(heart, ink, style = stroke)
                }
            }
        }
    }
}

@Composable
internal fun TextAction(
    label: String,
    onClick: () -> Unit,
    marker: String = ">>",
    style: TextStyle = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp, lineHeight = 24.sp)
) {
    Box(
        Modifier.clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 48.dp).padding(end = 16.dp, top = 8.dp, bottom = 8.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(if (marker.isEmpty()) label else "$label  $marker", style = style)
    }
}

@Composable
internal fun CardAction(label: String, onClick: () -> Unit, marker: String = ">>") {
    TextAction(label = label, onClick = onClick, marker = marker)
}

internal fun questionFontSize(widthDp: Float): Float =
    (widthDp * .095f + 2f).coerceIn(29f, 38f)

@Composable
internal fun QuestionText(text: String) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val size = questionFontSize(maxWidth.value)
        Text(
            text,
            style = MaterialTheme.typography.headlineLarge.copy(
                lineBreak = LineBreak.Paragraph,
                hyphens = Hyphens.Auto
            ),
            fontSize = size.sp,
            lineHeight = (size * 1.17f).sp
        )
    }
}
