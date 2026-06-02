package com.halil.ozel.exoplayermp4sample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import com.halil.ozel.exoplayermp4sample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var exoPlayer: ExoPlayer? = null
    private var mediaSession: MediaSession? = null
    private var playbackPosition = 0L
    private var playWhenReady = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setView()
    }

    override fun onStart() {
        super.onStart()
        preparePlayer()
    }

    override fun onStop() {
        releasePlayer()
        super.onStop()
    }

    override fun onDestroy() {
        releasePlayer()
        super.onDestroy()
    }

    private fun setView() {
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    private fun preparePlayer() {
        if (exoPlayer != null) return

        val player = ExoPlayer.Builder(this)
            .setAudioAttributes(videoAudioAttributes(), true)
            .build()
            .also { exo ->
                exo.repeatMode = Player.REPEAT_MODE_ONE
                exo.setMediaItem(MediaItem.fromUri(URL))
                exo.seekTo(playbackPosition)
                exo.playWhenReady = playWhenReady
                exo.prepare()
            }

        exoPlayer = player
        mediaSession = MediaSession.Builder(this, player).build()
        binding.playerView.player = player
        binding.playerView.controllerAutoShow = true
        binding.playerView.keepScreenOn = true
    }

    private fun releasePlayer() {
        val player = exoPlayer ?: return
        playbackPosition = player.currentPosition
        playWhenReady = player.playWhenReady
        binding.playerView.player = null
        mediaSession?.release()
        mediaSession = null
        player.release()
        exoPlayer = null
    }

    private fun videoAudioAttributes(): AudioAttributes = AudioAttributes.Builder()
        .setUsage(C.USAGE_MEDIA)
        .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
        .build()

    companion object {
        private const val URL =
            "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
    }
}
