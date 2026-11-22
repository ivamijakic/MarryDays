package com.example.merrydays

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.ui.viewinterop.AndroidView
import android.view.Gravity
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import android.media.MediaMetadataRetriever

private val correctGreen = Color(0xFF2E7D4F)

@Composable
fun DoorContentScreen(
    day: Int,
    content: DoorContent?,
    onClose: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(bgTop, bgBottom)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "DAY $day",
                    color = gold,
                    fontFamily = FontFamily.Serif,
                    fontSize = 16.sp,
                    letterSpacing = 3.sp
                )
                Spacer(Modifier.weight(1f))
                TextButton(onClick = onClose) {
                    Text("Close ✕", color = ivory)
                }
            }

            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(ivory)
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp)
            ) {
                if (content == null) {
                    Text(
                        text = "Nothing in this door yet.",
                        color = darkGreen,
                        fontFamily = FontFamily.Serif,
                        fontSize = 18.sp
                    )
                } else {
                    Text(
                        text = content.title,
                        color = darkGreen,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp
                    )

                    Spacer(Modifier.height(8.dp))
                    Box(
                        Modifier
                            .width(48.dp)
                            .height(2.dp)
                            .background(gold)
                    )
                    Spacer(Modifier.height(18.dp))

                    when (content) {
                        is Photo -> PhotoView(content)
                        is Video -> VideoPlayerView(content)
                        is Playlist -> LinkView(
                            description = content.description,
                            buttonText = "♫  Open in ${content.platform}",
                            url = content.url
                        )
                        is Quiz -> QuizView(content)
                        is Joke -> JokeView(content)
                        is Challenge -> ChallengeView(content)

                    }
                }
            }
        }
    }
}

// =====================================================================
//  SMALL HELPERS
// =====================================================================

private fun openLink(context: Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "No app found to open this link", Toast.LENGTH_SHORT).show()
    }
}

@Composable
private fun CalendarButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = darkGreen,
            contentColor = ivory
        )
    ) {
        Text(text, fontSize = 15.sp)
    }
}

@Composable
private fun BodyText(text: String) {
    Text(
        text = text,
        color = darkGreen.copy(alpha = 0.9f),
        fontSize = 17.sp,
        lineHeight = 26.sp
    )
}

//  ONE VIEW PER CONTENT TYPE


@Composable
private fun PhotoView(photo: Photo) {
    val context = LocalContext.current
    var enlarged by rememberSaveable { mutableStateOf(false) }

    // Looks the picture up by its file name in res/drawable
    val resId = remember(photo.imageName) {
        @Suppress("Discouraged")
        context.resources.getIdentifier(photo.imageName, "drawable", context.packageName)
    }

    if (resId != 0) {
        Image(
            painter = painterResource(resId),
            contentDescription = photo.caption,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable { enlarged = true }
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Tap the photo to enlarge",
            color = darkGreen.copy(alpha = 0.5f),
            fontSize = 12.sp
        )

        if (enlarged) {
            FullScreenImageDialog(
                resId = resId,
                description = photo.caption,
                onDismiss = { enlarged = false }
            )
        }
    } else {
        // Shown until you add the real picture
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(darkGreen.copy(alpha = 0.08f))
                .border(1.dp, gold, RoundedCornerShape(14.dp))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🖼️\nAdd a picture named\n\"${photo.imageName}\"\nto res/drawable",
                color = darkGreen.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                fontSize = 14.sp
            )
        }
    }

    Spacer(Modifier.height(14.dp))
    Text(
        text = photo.caption,
        color = darkGreen.copy(alpha = 0.85f),
        fontFamily = FontFamily.Serif,
        fontStyle = FontStyle.Italic,
        fontSize = 16.sp
    )
}

@Composable
private fun FullScreenImageDialog(
    resId: Int,
    description: String,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        var scale by remember { mutableStateOf(1f) }
        var offset by remember { mutableStateOf(Offset.Zero) }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                // Pinch to zoom and drag
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        scale = (scale * zoom).coerceIn(1f, 5f)
                        offset = if (scale == 1f) Offset.Zero else offset + pan
                    }
                }
                // Double tap to zoom in or out
                .pointerInput(Unit) {
                    detectTapGestures(
                        onDoubleTap = {
                            if (scale > 1f) {
                                scale = 1f
                                offset = Offset.Zero
                            } else {
                                scale = 2.5f
                            }
                        }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(resId),
                contentDescription = description,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        translationX = offset.x
                        translationY = offset.y
                    }
            )

            TextButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .systemBarsPadding()
                    .padding(8.dp)
            ) {
                Text("Close ✕", color = Color.White)
            }
        }
    }
}

/** Used for both videos and playlists: a description and a button that opens the link. */
@Composable
private fun LinkView(description: String, buttonText: String, url: String) {
    val context = LocalContext.current

    BodyText(description)
    Spacer(Modifier.height(22.dp))
    CalendarButton(text = buttonText, onClick = { openLink(context, url) })
}

@Composable
private fun VideoPlayerView(video: Video) {
    val context = LocalContext.current
    var fullScreen by rememberSaveable { mutableStateOf(false) }

    // Remembers the small player so we can pause it when going full screen
    val inlineRef = remember { arrayOfNulls<VideoView>(1) }

    // Looks the video up by its file name in res/raw
    val resId = remember(video.videoName) {
        @Suppress("Discouraged")
        context.resources.getIdentifier(video.videoName, "raw", context.packageName)
    }

    // Reads the real shape of the video (width / height)
    val ratio = remember(resId) {
        if (resId == 0) {
            video.aspectRatio
        } else {
            try {
                val retriever = MediaMetadataRetriever()
                val afd = context.resources.openRawResourceFd(resId)
                retriever.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()

                val w = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)
                    ?.toFloatOrNull()
                val h = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
                    ?.toFloatOrNull()
                val rotation = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)
                    ?.toIntOrNull() ?: 0
                retriever.release()

                if (w != null && h != null && w > 0f && h > 0f) {
                    // Phone videos filmed upright are stored rotated
                    if (rotation == 90 || rotation == 270) h / w else w / h
                } else {
                    video.aspectRatio
                }
            } catch (e: Exception) {
                video.aspectRatio
            }
        }
    }

    BodyText(video.description)
    Spacer(Modifier.height(18.dp))

    if (resId != 0) {
        // Upright videos are shown narrower so they don't become too tall
        val widthFraction = if (ratio < 1f) 0.65f else 1f

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            AndroidView(
                factory = { ctx ->
                    VideoView(ctx).apply {
                        setVideoURI(Uri.parse("android.resource://${ctx.packageName}/$resId"))
                        val controller = MediaController(ctx)
                        controller.setAnchorView(this)
                        setMediaController(controller)
                        seekTo(1) // shows the first frame as a preview
                        inlineRef[0] = this
                    }
                },
                modifier = Modifier
                    .fillMaxWidth(widthFraction)
                    .aspectRatio(ratio)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.Black)
            )
        }

        Spacer(Modifier.height(14.dp))
        CalendarButton(
            text = "⛶  Full screen",
            onClick = {
                inlineRef[0]?.pause()
                fullScreen = true
            }
        )

        if (fullScreen) {
            FullScreenVideoDialog(resId = resId, onDismiss = { fullScreen = false })
        }
    } else {
        // Shown until you add the real video
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(darkGreen.copy(alpha = 0.08f))
                .border(1.dp, gold, RoundedCornerShape(14.dp))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🎬\nAdd a video named\n\"${video.videoName}\"\nto res/raw",
                color = darkGreen.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun FullScreenVideoDialog(resId: Int, onDismiss: () -> Unit) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            AndroidView(
                factory = { ctx ->
                    val player = VideoView(ctx).apply {
                        setVideoURI(Uri.parse("android.resource://${ctx.packageName}/$resId"))
                        val controller = MediaController(ctx)
                        controller.setAnchorView(this)
                        setMediaController(controller)
                        setOnPreparedListener { start() }
                    }
                    // The frame keeps the video centred on the screen
                    FrameLayout(ctx).apply {
                        addView(
                            player,
                            FrameLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                Gravity.CENTER
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

            TextButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .systemBarsPadding()
                    .padding(8.dp)
            ) {
                Text("Close ✕", color = Color.White)
            }
        }
    }
}
@Composable
private fun JokeView(joke: Joke) {
    var revealed by remember { mutableStateOf(false) }

    Text(
        text = joke.setup,
        color = darkGreen,
        fontFamily = FontFamily.Serif,
        fontSize = 20.sp,
        lineHeight = 28.sp
    )
    Spacer(Modifier.height(22.dp))

    if (revealed) {
        Text(
            text = joke.punchline,
            color = burgundy,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            lineHeight = 28.sp
        )
    } else {
        CalendarButton(text = "Reveal the punchline", onClick = { revealed = true })
    }
}

@Composable
private fun ChallengeView(challenge: Challenge) {
    var done by remember { mutableStateOf(false) }

    BodyText(challenge.task)
    Spacer(Modifier.height(22.dp))

    CalendarButton(
        text = if (done) "Done ✓  (nice work!)" else "Mark as done",
        onClick = { done = !done }
    )
}


@Composable
private fun QuizView(quiz: Quiz) {
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }

    val total = quiz.questions.size

    if (index >= total) {
        // ----- Result -----
        Text(
            text = "You got $score of $total right!",
            color = darkGreen,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )
        Spacer(Modifier.height(8.dp))
        BodyText(
            when {
                score == total -> "Perfect score! 🎉"
                score * 2 >= total -> "Well done! 🎄"
                else -> "Good try! Want another go? ⭐"
            }
        )
        Spacer(Modifier.height(20.dp))
        CalendarButton(text = "Play again", onClick = {
            index = 0
            selected = null
            score = 0
        })
        return
    }

    val question = quiz.questions[index]

    // ----- Question -----
    Text(
        text = "QUESTION ${index + 1} OF $total",
        color = gold,
        fontSize = 12.sp,
        letterSpacing = 2.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(8.dp))
    Text(
        text = question.question,
        color = darkGreen,
        fontFamily = FontFamily.Serif,
        fontSize = 20.sp,
        lineHeight = 28.sp
    )
    Spacer(Modifier.height(16.dp))

    // ----- Answer options -----
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        question.options.forEachIndexed { i, option ->

            val isCorrect = i == question.correctIndex
            val isChosen = i == selected

            val background = when {
                selected == null -> darkGreen.copy(alpha = 0.06f)
                isCorrect -> correctGreen.copy(alpha = 0.25f)
                isChosen -> doorRed.copy(alpha = 0.25f)
                else -> darkGreen.copy(alpha = 0.04f)
            }
            val border = when {
                selected == null -> darkGreen.copy(alpha = 0.25f)
                isCorrect -> correctGreen
                isChosen -> doorRed
                else -> darkGreen.copy(alpha = 0.1f)
            }
            val shape = RoundedCornerShape(12.dp)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(background)
                    .border(1.dp, border, shape)
                    .clickable(enabled = selected == null) {
                        selected = i
                        if (isCorrect) score++
                    }
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = option,
                    color = darkGreen,
                    fontSize = 16.sp
                )
            }
        }
    }

    // ----- Feedback and Next button -----
    if (selected != null) {
        Spacer(Modifier.height(16.dp))

        Text(
            text = if (selected == question.correctIndex) "Correct! ✓" else "Not quite.",
            color = if (selected == question.correctIndex) correctGreen else doorRed,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        question.explanation?.let {
            Spacer(Modifier.height(4.dp))
            Text(text = it, color = darkGreen.copy(alpha = 0.8f), fontSize = 14.sp)
        }

        Spacer(Modifier.height(16.dp))
        CalendarButton(
            text = if (index == total - 1) "See result" else "Next question",
            onClick = {
                index++
                selected = null
            }
        )
    }
}