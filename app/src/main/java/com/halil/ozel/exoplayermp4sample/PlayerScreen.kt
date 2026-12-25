package com.halil.ozel.exoplayermp4sample

import android.content.res.Configuration
import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.ui.PlayerView

/** The trailer of Sintel, an open movie by the Blender Foundation. */
private const val VIDEO_URL = "https://media.w3.org/2010/05/sintel/trailer.mp4"
private const val SEEK_INCREMENT_MS = 15_000L
private val Speeds = listOf(0.5f, 1f, 1.5f, 2f)

@Composable
fun PlayerScreen() {
    val context = LocalContext.current
    var position by rememberSaveable { mutableLongStateOf(0L) }
    var playWhenReady by rememberSaveable { mutableStateOf(true) }
    var speed by rememberSaveable { mutableStateOf(1f) }
    var player by remember { mutableStateOf<ExoPlayer?>(null) }
    var details by remember { mutableStateOf<String?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    // The decoder and the network are only in use while the app is visible.
    LifecycleStartEffect(Unit) {
        val exoPlayer = ExoPlayer.Builder(context)
            .setSeekBackIncrementMs(SEEK_INCREMENT_MS)
            .setSeekForwardIncrementMs(SEEK_INCREMENT_MS)
            // Pauses for a phone call, and when headphones are unplugged.
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(C.USAGE_MEDIA)
                    .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
                    .build(),
                true,
            )
            .setHandleAudioBecomingNoisy(true)
            .build()
        // Connects the media keys of headphones and keyboards to the player.
        val session = MediaSession.Builder(context, exoPlayer).build()
        exoPlayer.addListener(object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                val size = player.videoSize
                if (size.height > 0 && player.duration != C.TIME_UNSET) {
                    details = "${size.width} x ${size.height}, ${formatDuration(player.duration)}"
                }
            }

            override fun onPlayerErrorChanged(playbackError: PlaybackException?) {
                error = playbackError?.errorCodeName
            }
        })
        exoPlayer.setMediaItem(MediaItem.fromUri(VIDEO_URL), position)
        exoPlayer.repeatMode = Player.REPEAT_MODE_ONE
        exoPlayer.setPlaybackSpeed(speed)
        exoPlayer.playWhenReady = playWhenReady
        exoPlayer.prepare()
        player = exoPlayer

        onStopOrDispose {
            position = exoPlayer.currentPosition
            playWhenReady = exoPlayer.playWhenReady
            player = null
            session.release()
            exoPlayer.release()
        }
    }

    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        Video(player, Modifier.fillMaxSize())
    } else {
        Scaffold(topBar = { TopBar() }) { padding ->
            Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState())) {
                Video(player, Modifier.fillMaxWidth().aspectRatio(16f / 9f))
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Sintel, trailer", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        text = error?.let { "Playback failed: $it" } ?: details ?: "Loading the video",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    if (error != null) {
                        Button(onClick = { player?.prepare() }) { Text("Try again") }
                    }
                    Text("Speed", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Speeds.forEach {
                            FilterChip(
                                selected = speed == it,
                                onClick = {
                                    speed = it
                                    player?.setPlaybackSpeed(it)
                                },
                                label = { Text(formatSpeed(it)) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@kotlin.OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar() = TopAppBar(title = { Text("ExoPlayer MP4") })

@OptIn(UnstableApi::class)
@Composable
private fun Video(player: Player?, modifier: Modifier) {
    AndroidView(
        factory = {
            PlayerView(it).apply {
                setShowNextButton(false)
                setShowPreviousButton(false)
                setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING)
                controllerAutoShow = false
                keepScreenOn = true
            }
        },
        update = { it.player = player },
        modifier = modifier.background(Color.Black),
    )
}
