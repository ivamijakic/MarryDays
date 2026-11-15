package com.example.merrydays

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.merrydays.ui.theme.MerryDaysTheme
import java.util.Calendar
import kotlin.random.Random

// ---------- Palette ----------
private val bgTop = Color(0xFF0F3324)
private val bgBottom = Color(0xFF184A33)
private val doorDarkGreen = Color(0xFF0B2A1C)
private val doorRed = Color(0xFFA8261A)
private val ivory = Color(0xFFF6F1E3)
private val gold = Color(0xFFD4AF6A)
private val burgundy = Color(0xFF9E2A2B)
private val darkGreen = Color(0xFF123B29)

/**
 * For testing: pretend it is this day of December.
 * Set to null before release so the real date is used.
 */
private val TEST_DAY: Int? = 8

private const val COLUMNS = 4

private val decorations = listOf(
    "🎄", "❄️", "🎁", "⭐",
    "⛄", "🔔", "🦌", "✨",
    "🎅", "🍪", "🎄", "❄️",
    "🕯️", "✨", "☃️", "🎁",
    "⭐", "🦌", "🕯️", "🔔",
    "🎄", "🎅", "✨", "❄️"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MerryDaysTheme {
                CalendarScreen()
            }
        }
    }
}

enum class DoorState { LOCKED, AVAILABLE, TODAY, OPENED }

/** Returns 1..24 during December, 0 outside December (everything locked). */
private fun realCurrentDay(): Int {
    val cal = Calendar.getInstance()
    return if (cal.get(Calendar.MONTH) == Calendar.DECEMBER) {
        cal.get(Calendar.DAY_OF_MONTH).coerceAtMost(24)
    } else {
        0
    }
}

/**
 * Random door colours where no door has the same colour as the door
 * to its left or the door above it.
 */
private fun generateDoorColors(): List<Color> {
    val palette = listOf(doorDarkGreen, doorRed, ivory)
    val result = mutableListOf<Color>()

    for (i in 0 until 24) {
        val left = if (i % COLUMNS != 0) result[i - 1] else null
        val above = if (i >= COLUMNS) result[i - COLUMNS] else null
        result.add(palette.filter { it != left && it != above }.random(Random))
    }
    return result
}

@Composable
fun CalendarScreen() {

    var selectedDay by remember { mutableStateOf<Int?>(null) }
    val openedDays = remember { mutableStateListOf<Int>() }
    val currentDay = remember { TEST_DAY ?: realCurrentDay() }
    val doorColors = remember { generateDoorColors() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(bgTop, bgBottom)))
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ----- Header -----
            Text(
                text = "24 DAYS OF TREATS",
                fontSize = 26.sp,
                fontFamily = FontFamily.Serif,
                letterSpacing = 4.sp,
                color = ivory,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Box(
                Modifier
                    .width(48.dp)
                    .height(1.dp)
                    .background(gold)
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Behind each door is a daily surprise",
                fontSize = 13.sp,
                color = ivory.copy(alpha = 0.75f),
                textAlign = TextAlign.Center
            )

            Text(
                text = "Made especially for you!",
                fontSize = 13.sp,
                color = ivory.copy(alpha = 0.75f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(18.dp))

            // ----- The 24 doors -----
            LazyVerticalGrid(
                columns = GridCells.Fixed(COLUMNS),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(24) { index ->
                    val day = index + 1

                    val state = when {
                        day in openedDays -> DoorState.OPENED
                        day > currentDay -> DoorState.LOCKED
                        day == currentDay -> DoorState.TODAY
                        else -> DoorState.AVAILABLE
                    }

                    CalendarDoor(
                        day = day,
                        decoration = decorations[index],
                        backgroundColor = doorColors[index],
                        state = state,
                        onClick = { selectedDay = day }
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = "✦  A little magic every day  ✦",
                color = gold.copy(alpha = 0.85f),
                fontSize = 12.sp,
                letterSpacing = 1.sp,
                fontFamily = FontFamily.Serif
            )
        }

        // ----- Dialog -----
        selectedDay?.let { day ->
            val isLocked = day > currentDay

            AlertDialog(
                onDismissRequest = { selectedDay = null },
                shape = RoundedCornerShape(20.dp),
                containerColor = ivory,
                title = {
                    Text(
                        text = "Day $day",
                        fontFamily = FontFamily.Serif,
                        color = darkGreen
                    )
                },
                text = {
                    Text(
                        text = if (isLocked) {
                            "This door opens on December $day."
                        } else {
                            "A little surprise is waiting for you! ♡"
                        },
                        color = darkGreen.copy(alpha = 0.8f)
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (!isLocked && day !in openedDays) {
                                openedDays.add(day)
                            }
                            selectedDay = null
                        }
                    ) {
                        Text("Close", color = burgundy)
                    }
                }
            )
        }
    }
}

@Composable
fun CalendarDoor(
    day: Int,
    decoration: String,
    backgroundColor: Color,
    state: DoorState,
    onClick: () -> Unit
) {
    val isLightDoor = backgroundColor == ivory

    val numberColor = if (isLightDoor) darkGreen else ivory
    val decorationColor = if (isLightDoor) darkGreen else gold

    // Locked and opened doors are faded, available doors are at full strength
    val targetAlpha = when (state) {
        DoorState.LOCKED -> 0.3f
        DoorState.OPENED -> 0.6f
        else -> 1f
    }
    val doorAlpha by animateFloatAsState(targetAlpha, label = "doorAlpha")

    // Today's door gets a thicker, brighter gold frame
    val borderWidth = if (state == DoorState.TODAY) 2.dp else 1.dp
    val borderColor = if (state == DoorState.TODAY) gold else gold.copy(alpha = 0.55f)

    val shape = RoundedCornerShape(10.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.72f)
            .alpha(doorAlpha)
            .clip(shape)
            .background(backgroundColor)
            .border(borderWidth, borderColor, shape)
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {

        // Door number (top-left corner)
        Text(
            text = day.toString(),
            color = numberColor,
            fontSize = 16.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.TopStart)
        )

        // Decoration (centre)
        Text(
            text = decoration,
            color = decorationColor,
            fontSize = 28.sp,
            modifier = Modifier.align(Alignment.Center)
        )

        // Small gold mark on opened doors (bottom-right corner)
        if (state == DoorState.OPENED) {
            Text(
                text = "✦",
                color = if (isLightDoor) burgundy else gold,
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }
    }
}