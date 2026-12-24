package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.CharDhamShrine
import com.example.ui.theme.AipanTertiary
import com.example.ui.theme.ForestLeaf
import com.example.ui.theme.GlacierBlue
import com.example.ui.theme.MarigoldSecondary
import com.example.ui.theme.PinePrimary
import com.example.ui.theme.SunsetRose

/**
 * Custom Canvas Himalayan landscape backdrop for destinations and heritage cards
 * without a dedicated photograph. Matches our Pine, Marigold, Glacier & Aipan palette.
 */
@Composable
fun MountainArtworkBackground(
    accentIndex: Int,
    modifier: Modifier = Modifier
) {
    val palette = when (accentIndex % 4) {
        0 -> Triple(PinePrimary, ForestLeaf, MarigoldSecondary)
        1 -> Triple(AipanTertiary, SunsetRose, MarigoldSecondary)
        2 -> Triple(GlacierBlue, PinePrimary, Color(0xFFE0F2FE))
        else -> Triple(Color(0xFF3F2E21), AipanTertiary, MarigoldSecondary)
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    palette.third.copy(alpha = 0.28f),
                    palette.second.copy(alpha = 0.85f),
                    palette.first
                )
            )
        )

        // Dawn sun halo
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.third.copy(alpha = 0.72f),
                    palette.third.copy(alpha = 0.18f),
                    Color.Transparent
                ),
                center = Offset(w * 0.72f, h * 0.30f),
                radius = h * 0.56f
            ),
            radius = h * 0.56f,
            center = Offset(w * 0.72f, h * 0.30f)
        )

        // Distant ridge
        val farRidge = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.62f)
            lineTo(w * 0.20f, h * 0.40f)
            lineTo(w * 0.38f, h * 0.56f)
            lineTo(w * 0.56f, h * 0.32f)
            lineTo(w * 0.76f, h * 0.52f)
            lineTo(w * 0.90f, h * 0.38f)
            lineTo(w, h * 0.50f)
            lineTo(w, h)
            close()
        }
        drawPath(farRidge, color = Color.White.copy(alpha = 0.22f))

        // Mid Himalayan peak
        val midRidge = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.72f)
            lineTo(w * 0.18f, h * 0.54f)
            lineTo(w * 0.36f, h * 0.68f)
            lineTo(w * 0.62f, h * 0.46f)
            lineTo(w * 0.82f, h * 0.66f)
            lineTo(w, h * 0.56f)
            lineTo(w, h)
            close()
        }
        drawPath(midRidge, color = palette.first.copy(alpha = 0.72f))

        // Subtle snow cap glint
        val snowCap = Path().apply {
            moveTo(w * 0.56f, h * 0.32f)
            lineTo(w * 0.49f, h * 0.43f)
            lineTo(w * 0.55f, h * 0.40f)
            lineTo(w * 0.61f, h * 0.44f)
            close()
        }
        drawPath(snowCap, color = Color.White.copy(alpha = 0.50f))

        // Foreground pine hill shadow
        val frontRidge = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.80f)
            lineTo(w * 0.30f, h * 0.70f)
            lineTo(w * 0.60f, h * 0.84f)
            lineTo(w * 0.88f, h * 0.72f)
            lineTo(w, h * 0.78f)
            lineTo(w, h)
            close()
        }
        drawPath(frontRidge, color = Color.Black.copy(alpha = 0.28f))
    }
}

/**
 * Delicate Kumaoni Aipan-inspired geometric border frieze.
 */
@Composable
fun AipanBorderDivider(
    modifier: Modifier = Modifier
) {
    val lineColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
    val dotColor = MaterialTheme.colorScheme.secondary

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(14.dp)
    ) {
        val midY = size.height / 2f
        val step = 18.dp.toPx()
        var x = step / 2f

        drawLine(
            color = lineColor,
            start = Offset(0f, 1.dp.toPx()),
            end = Offset(size.width, 1.dp.toPx()),
            strokeWidth = 1.dp.toPx()
        )
        drawLine(
            color = lineColor,
            start = Offset(0f, size.height - 1.dp.toPx()),
            end = Offset(size.width, size.height - 1.dp.toPx()),
            strokeWidth = 1.dp.toPx()
        )

        while (x < size.width) {
            val d = 3.5.dp.toPx()
            val diamond = Path().apply {
                moveTo(x, midY - d)
                lineTo(x + d, midY)
                lineTo(x, midY + d)
                lineTo(x - d, midY)
                close()
            }
            drawPath(diamond, color = lineColor)
            drawCircle(
                color = dotColor,
                radius = 1.4.dp.toPx(),
                center = Offset(x, midY)
            )
            x += step
        }
    }
}

@Composable
fun LanguageTogglePill(
    language: AppLanguage,
    onToggle: () -> Unit,
    isOnDarkOverlay: Boolean = false,
    modifier: Modifier = Modifier
) {
    val containerColor = if (isOnDarkOverlay) {
        Color.Black.copy(alpha = 0.45f)
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val contentColor = if (isOnDarkOverlay) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onToggle)
            .testTag("language_toggle_button"),
        shape = RoundedCornerShape(50),
        color = containerColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Translate,
                contentDescription = stringResource(R.string.cd_toggle_language),
                tint = contentColor,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = if (language == AppLanguage.HI) "EN" else "हिंदी",
                style = MaterialTheme.typography.labelLarge,
                color = contentColor
            )
        }
    }
}

/**
 * Smooth Canvas elevation chart comparing the Char Dham shrines + Hemkund Sahib.
 */
@Composable
fun AltitudeProfileChart(
    shrines: List<CharDhamShrine>,
    visitedIds: Set<String>,
    isHindi: Boolean,
    modifier: Modifier = Modifier
) {
    if (shrines.isEmpty()) return

    val lineColor = MaterialTheme.colorScheme.primary
    val fillTop = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
    val visitedColor = MaterialTheme.colorScheme.secondary
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val nodeBorder = MaterialTheme.colorScheme.surface

    val maxAlt = 4600f
    val minAlt = 2600f

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isHindi) "ऊँचाई प्रोफ़ाइल (मीटर)" else "Elevation Profile (meters)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "3,100 – 4,329 m",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.SemiBold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val padX = 24.dp.toPx()
                val padTop = 18.dp.toPx()
                val padBottom = 14.dp.toPx()
                val usableW = size.width - padX * 2
                val usableH = size.height - padTop - padBottom

                // Subtle grid lines
                for (i in 0..2) {
                    val y = padTop + usableH * (i / 2f)
                    drawLine(
                        color = gridColor,
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1.dp.toPx()
                    )
                }

                val points = shrines.mapIndexed { idx, shrine ->
                    val x = if (shrines.size > 1) {
                        padX + usableW * (idx.toFloat() / (shrines.size - 1))
                    } else size.width / 2f
                    val ratio = ((shrine.altitudeMeters - minAlt) / (maxAlt - minAlt)).coerceIn(0f, 1f)
                    val y = padTop + usableH * (1f - ratio)
                    Offset(x, y)
                }

                val curvePath = Path().apply {
                    moveTo(points.first().x, points.first().y)
                    for (i in 0 until points.lastIndex) {
                        val p0 = points[i]
                        val p1 = points[i + 1]
                        val ctrlX = (p0.x + p1.x) / 2f
                        cubicTo(ctrlX, p0.y, ctrlX, p1.y, p1.x, p1.y)
                    }
                }

                val fillPath = Path().apply {
                    addPath(curvePath)
                    lineTo(points.last().x, size.height - padBottom)
                    lineTo(points.first().x, size.height - padBottom)
                    close()
                }

                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(fillTop, Color.Transparent),
                        startY = padTop,
                        endY = size.height
                    )
                )

                drawPath(
                    path = curvePath,
                    color = lineColor,
                    style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                )

                points.forEachIndexed { idx, point ->
                    val visited = visitedIds.contains(shrines[idx].id)
                    drawCircle(
                        color = nodeBorder,
                        radius = 7.dp.toPx(),
                        center = point
                    )
                    drawCircle(
                        color = if (visited) visitedColor else lineColor,
                        radius = 5.dp.toPx(),
                        center = point
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            shrines.forEach { shrine ->
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${shrine.altitudeMeters}m",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (visitedIds.contains(shrine.id)) visitedColor else MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isHindi) shrine.nameHi else shrine.nameEn.substringBefore(" "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
