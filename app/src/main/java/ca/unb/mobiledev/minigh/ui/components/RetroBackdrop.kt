package ca.unb.mobiledev.minigh.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Canvas
import ca.unb.mobiledev.minigh.ui.theme.RetroBg
import ca.unb.mobiledev.minigh.ui.theme.RetroBg2
import ca.unb.mobiledev.minigh.ui.theme.RetroNeon

@Composable
fun RetroBackdrop(content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(RetroBg, RetroBg2)
                )
            )
    ) {
        // Subtle glow vignette
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(alpha = 0.35f)
        ) {
            val r = size.minDimension * 0.65f
            drawCircle(
                color = RetroNeon.copy(alpha = 0.10f),
                radius = r,
                center = center
            )
        }

        // Scanlines
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(alpha = 0.18f)
        ) {
            val lineGap = 6.dp.toPx()
            var y = 0f
            while (y < size.height) {
                drawLine(
                    color = Color.White.copy(alpha = 0.08f),
                    start = androidx.compose.ui.geometry.Offset(0f, y),
                    end = androidx.compose.ui.geometry.Offset(size.width, y),
                    strokeWidth = 1f
                )
                y += lineGap
            }
        }

        content()
    }
}

