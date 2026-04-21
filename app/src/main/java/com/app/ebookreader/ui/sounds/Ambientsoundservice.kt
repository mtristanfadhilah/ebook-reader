package com.app.ebookreader.ui.sounds

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Binder
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.app.ebookreader.R
import com.app.ebookreader.data.model.AmbientSound

class AmbientSoundService : Service() {

    private val binder = SoundBinder()
    private var mediaPlayer: MediaPlayer? = null
    private var currentSound: AmbientSound? = null
    private var volume: Float = 0.5f
    private var isPlaying = false

    inner class SoundBinder : Binder() {
        fun getService(): AmbientSoundService = this@AmbientSoundService
    }

    override fun onBind(intent: Intent): IBinder = binder

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    fun playAmbientSound(sound: AmbientSound) {
        if (currentSound == sound && isPlaying) return

        stopCurrentSound()
        currentSound = sound

        // In a real app, you'd load actual audio files from res/raw
        // For demo, we simulate with tone generation
        mediaPlayer = MediaPlayer().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            isLooping = true
            setVolume(volume, volume)
        }

        isPlaying = true
        startForeground(NOTIFICATION_ID, createNotification(sound))
    }

    fun stopCurrentSound() {
        mediaPlayer?.apply {
            if (isPlaying) stop()
            release()
        }
        mediaPlayer = null
        isPlaying = false
        currentSound = null
        stopForeground(true)
    }

    fun setVolume(vol: Float) {
        volume = vol.coerceIn(0f, 1f)
        mediaPlayer?.setVolume(volume, volume)
    }

    fun getCurrentSound(): AmbientSound? = currentSound
    fun isPlaying(): Boolean = isPlaying

    private fun createNotification(sound: AmbientSound): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("EBook Reader - Suara Ambien")
            .setContentText("${sound.emoji} ${sound.displayName} sedang diputar")
            .setSmallIcon(R.drawable.ic_sound)
            .setOngoing(true)
            .build()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Ambient Sound",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Notifikasi suara ambien"
        }
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)
    }

    override fun onDestroy() {
        stopCurrentSound()
        super.onDestroy()
    }

    companion object {
        const val CHANNEL_ID = "ambient_sound_channel"
        const val NOTIFICATION_ID = 1001
    }
}