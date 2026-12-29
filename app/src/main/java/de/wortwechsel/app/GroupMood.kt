package de.wortwechsel.app

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp

@Composable
internal fun GroupMoodPicker(
    selected: GroupCategory,
    language: Language,
    onSelect: (GroupCategory) -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f).selectableGroup()) {
            GroupCategory.entries.forEach { category ->
                val isSelected = category == selected
                Row(
                    Modifier.fillMaxWidth()
                        .selectable(selected = isSelected, role = Role.RadioButton, onClick = { onSelect(category) })
                        .padding(vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(if (isSelected) "●" else "○", modifier = Modifier.clearAndSetSemantics {})
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(category.deck.title[language], style = MaterialTheme.typography.titleMedium)
                        Text(category.deck.description[language], style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
        GroupThermometer(selected)
    }
}

@Composable
internal fun GroupThermometer(category: GroupCategory) {
    val ink = MaterialTheme.colorScheme.onSurface
    val background = MaterialTheme.colorScheme.surface
    val levels = GroupCategory.entries.size
    val heat by animateFloatAsState(
        targetValue = (category.ordinal + 1f) / levels,
        animationSpec = tween(260),
        label = "Thermometer fill"
    )
    Canvas(Modifier.width(62.dp).height(200.dp)) {
        val ratio = minOf(size.width / 62f, size.height / 200f)
        withTransform({
            translate((size.width - 62f * ratio) / 2f, (size.height - 200f * ratio) / 2f)
            scale(ratio, ratio, pivot = Offset.Zero)
        }) {
            val center = 25f
            val top = 70f
            val bulb = 175f
            val flameSize = .43f + .69f * heat
            val flameTip = 24f + 6f * heat

            val flame = Path().apply {
                moveTo(flameTip, 9f)
                cubicTo(flameTip - 3f, 22f, 39f, 27f, 39f, 40f)
                cubicTo(39f, 49f, 33f, 55f, 25f, 55f)
                cubicTo(16f, 55f, 10f, 49f, 10f, 41f)
                cubicTo(10f, 34f, 14f, 30f, 17f, 26f)
                cubicTo(17f, 31f, 19f, 33f, 21f, 33f)
                cubicTo(25f, 27f, flameTip - 7f, 21f, flameTip, 9f)
                close()
            }
            val opening = Path().apply {
                moveTo(27f, 35f)
                cubicTo(27f, 41f, 32f, 44f, 31f, 48f)
                cubicTo(30f, 51f, 27f, 53f, 24f, 52f)
                cubicTo(19f, 51f, 18f, 46f, 21f, 42f)
                cubicTo(23f, 44f, 26f, 40f, 27f, 35f)
                close()
            }
            withTransform({
                scale(flameSize, flameSize, pivot = Offset(center, 55f))
            }) {
                drawPath(flame, ink)
                drawPath(opening, background)
            }

            val sparks = listOf(Offset(44f, 25f), Offset(11f, 15f), Offset(49f, 11f))
            sparks.take(category.ordinal + 1).forEach { (x, y) ->
                val spark = Path().apply {
                    moveTo(x, y - 4f)
                    lineTo(x + 1.3f, y - 1.3f)
                    lineTo(x + 4f, y)
                    lineTo(x + 1.3f, y + 1.3f)
                    lineTo(x, y + 4f)
                    lineTo(x - 1.3f, y + 1.3f)
                    lineTo(x - 4f, y)
                    lineTo(x - 1.3f, y - 1.3f)
                    close()
                }
                drawPath(spark, ink)
            }

            val outline = Path().apply {
                moveTo(17f, 164f)
                lineTo(17f, top)
                cubicTo(17f, 59f, 33f, 59f, 33f, top)
                lineTo(33f, 164f)
                cubicTo(37f, 166f, 39f, 170f, 39f, bulb)
                cubicTo(39f, 183f, 33f, 189f, center, 189f)
                cubicTo(17f, 189f, 11f, 183f, 11f, bulb)
                cubicTo(11f, 170f, 13f, 166f, 17f, 164f)
                close()
            }
            drawPath(outline, ink, style = Stroke(width = 1.7f))
            val fillTop = bulb - (bulb - top) * heat
            drawLine(ink, Offset(center, fillTop), Offset(center, bulb), 6f, StrokeCap.Round)
            drawCircle(ink, 9.5f, Offset(center, bulb))
            drawCircle(background, 1.6f, Offset(22f, 172f))

            repeat(levels) { index ->
                val y = bulb - (bulb - top) * (index + 1f) / levels
                drawLine(ink, Offset(41f, y), Offset(49f, y), 1.5f, StrokeCap.Round)
                if (index == category.ordinal) drawCircle(ink, 2.6f, Offset(55f, y))
            }
        }
    }
}
