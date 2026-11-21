package com.example.merrydays

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

// ---------------------------------------------------------------------
//  Edit these texts to make the welcome screen your own
// ---------------------------------------------------------------------
private const val WELCOME_EYEBROW = "24 DOORS. 24 LITTLE SURPRISES."
private const val WELCOME_TITLE = "MERRY DAYS"

private const val WELCOME_BUTTON = "OPEN THE CALENDAR"
private const val WELCOME_FOOTER = "Made with love by yours truly \uD83D\uDC9B"

private class Snowflake(
    val x: Float,        // 0..1 across the screen
    val offset: Float,   // where it starts on its way down
    val speed: Int,      // 1, 2 or 3 (whole numbers keep the loop seamless)
    val radius: Float,   // in dp
    val alpha: Float
)

@Composable
fun WelcomeScreen(onStart: () -> Unit) {

    val snowflakes = remember {
        val random = Random(7)
        List(40) {
            Snowflake(
                x = random.nextFloat(),
                offset = random.nextFloat(),
                speed = random.nextInt(1, 4),
                radius = 1.5f + random.nextFloat() * 2.5f,
                alpha = 0.25f + random.nextFloat() * 0.5f
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "snow")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 24000, easing = LinearEasing)
        ),
        label = "snowProgress"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(bgTop, bgBottom)))
    ) {

        // Falling snow
        Canvas(modifier = Modifier.fillMaxSize()) {
            snowflakes.forEach { flake ->
                val y = ((progress * flake.speed + flake.offset) % 1f) * size.height
                drawCircle(
                    color = Color.White.copy(alpha = flake.alpha),
                    radius = flake.radius.dp.toPx(),
                    center = Offset(flake.x * size.width, y)
                )
            }
        }

        // Text and button
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 32.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(text = "🎄", fontSize = 64.sp)

            Spacer(Modifier.height(24.dp))

            Text(
                text = WELCOME_EYEBROW,
                color = gold,
                fontSize = 11.sp,
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = WELCOME_TITLE,
                color = ivory,
                fontFamily = FontFamily.Serif,
                fontSize = 34.sp,
                lineHeight = 44.sp,
                letterSpacing = 3.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(16.dp))

            Box(
                Modifier
                    .width(56.dp)
                    .height(1.dp)
                    .background(gold)
            )


            Spacer(Modifier.height(40.dp))

            Button(
                onClick = onStart,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = gold,
                    contentColor = darkGreen
                ),
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(52.dp)
            ) {
                Text(
                    text = WELCOME_BUTTON,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    letterSpacing = 2.sp
                )
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = WELCOME_FOOTER,
                color = ivory.copy(alpha = 0.55f),
                fontSize = 12.sp
            )
        }
    }
}
