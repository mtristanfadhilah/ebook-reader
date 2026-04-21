package com.app.ebookreader.ui.reader

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.View
import android.view.WindowManager
import android.widget.SeekBar
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.app.ebookreader.R
import com.app.ebookreader.data.model.AmbientSound
import com.app.ebookreader.data.model.Book
import com.app.ebookreader.data.repository.BookRepository
import com.app.ebookreader.databinding.ActivityReaderBinding
import com.app.ebookreader.ui.sounds.AmbientSoundService
import com.app.ebookreader.utils.AppPreferences
import com.google.android.material.bottomsheet.BottomSheetDialog

class ReaderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReaderBinding
    private lateinit var prefs: AppPreferences
    private var book: Book? = null
    private var currentChapterIndex = 0
    private var soundService: AmbientSoundService? = null
    private var isServiceBound = false
    private var isSoundPanelVisible = false
    private var isControlsVisible = true
    private val hideHandler = Handler(Looper.getMainLooper())
    private val hideRunnable = Runnable { hideControls() }

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as AmbientSoundService.SoundBinder
            soundService = binder.getService()
            isServiceBound = true
            updateSoundButton()
        }
        override fun onServiceDisconnected(name: ComponentName?) {
            isServiceBound = false
            soundService = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReaderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = AppPreferences(this)

        if (prefs.keepScreenOn) {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }

        val bookId = intent.getIntExtra("book_id", -1)
        book = BookRepository.getBookById(bookId)

        if (book == null) {
            finish()
            return
        }

        bindSoundService()
        setupUI()
        setupChapter()
        scheduleHideControls()
    }

    private fun setupUI() {
        val b = book ?: return

        binding.tvBookTitle.text = b.title
        binding.tvAuthorName.text = b.author

        // Set reader text size from prefs
        binding.tvChapterContent.textSize = prefs.textSize.toFloat()

        // Chapter navigation
        binding.btnPrevChapter.setOnClickListener {
            if (currentChapterIndex > 0) {
                currentChapterIndex--
                setupChapter()
            }
        }

        binding.btnNextChapter.setOnClickListener {
            if (currentChapterIndex < (book?.chapters?.size ?: 1) - 1) {
                currentChapterIndex++
                setupChapter()
            }
        }

        // Back button
        binding.btnBack.setOnClickListener { finish() }

        // Sound panel toggle
        binding.btnSoundPanel.setOnClickListener {
            toggleSoundPanel()
        }

        // Text size controls
        binding.btnDecrTextSize.setOnClickListener {
            val newSize = (binding.tvChapterContent.textSize.toInt() - 2).coerceAtLeast(12)
            binding.tvChapterContent.textSize = newSize.toFloat()
            prefs.textSize = newSize
        }

        binding.btnIncrTextSize.setOnClickListener {
            val newSize = (binding.tvChapterContent.textSize.toInt() + 2).coerceAtMost(32)
            binding.tvChapterContent.textSize = newSize.toFloat()
            prefs.textSize = newSize
        }

        // Content tap to show/hide controls
        binding.tvChapterContent.setOnClickListener {
            if (isControlsVisible) {
                hideControls()
            } else {
                showControls()
                scheduleHideControls()
            }
        }

        binding.scrollViewContent.setOnClickListener {
            if (isControlsVisible) hideControls() else { showControls(); scheduleHideControls() }
        }

        // Setup ambient sound buttons
        setupAmbientSoundButtons()

        // Volume seekbar
        binding.seekBarVolume.progress = prefs.ambientVolume
        binding.seekBarVolume.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                prefs.ambientVolume = progress
                soundService?.setVolume(progress / 100f)
                binding.tvVolumeValue.text = "$progress%"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        binding.tvVolumeValue.text = "${prefs.ambientVolume}%"
    }

    private fun setupAmbientSoundButtons() {
        val soundButtons = mapOf(
            binding.btnSoundForest to AmbientSound.FOREST,
            binding.btnSoundRain to AmbientSound.RAIN,
            binding.btnSoundCampfire to AmbientSound.CAMPFIRE,
            binding.btnSoundOcean to AmbientSound.OCEAN,
            binding.btnSoundNight to AmbientSound.NIGHT,
            binding.btnSoundCoffee to AmbientSound.COFFEE_SHOP,
            binding.btnSoundWind to AmbientSound.WIND,
            binding.btnSoundCity to AmbientSound.CITY
        )

        soundButtons.forEach { (button, sound) ->
            button.text = "${sound.emoji}\n${sound.displayName}"
            button.setOnClickListener {
                if (soundService?.getCurrentSound() == sound) {
                    soundService?.stopCurrentSound()
                    updateAllSoundButtons(soundButtons, null)
                } else {
                    soundService?.playAmbientSound(sound)
                    updateAllSoundButtons(soundButtons, sound)
                }
            }
        }
    }

    private fun updateAllSoundButtons(
        soundButtons: Map<android.widget.Button, AmbientSound>,
        activeSound: AmbientSound?
    ) {
        soundButtons.forEach { (button, sound) ->
            if (sound == activeSound) {
                button.setBackgroundResource(R.drawable.bg_sound_btn_active)
            } else {
                button.setBackgroundResource(R.drawable.bg_sound_btn_inactive)
            }
        }
        updateSoundButton()
    }

    private fun setupChapter() {
        val b = book ?: return
        if (b.chapters.isEmpty()) {
            binding.tvChapterTitle.text = b.title
            binding.tvChapterContent.text = "Konten buku belum tersedia."
            return
        }

        val chapter = b.chapters[currentChapterIndex]
        binding.tvChapterTitle.text = "Bab ${chapter.number}: ${chapter.title}"
        binding.tvChapterContent.text = chapter.content.trimIndent()

        // Update progress
        val progress = ((currentChapterIndex + 1).toFloat() / b.chapters.size * 100).toInt()
        binding.progressBarChapter.progress = progress
        binding.tvProgress.text = "Bab ${currentChapterIndex + 1}/${b.chapters.size}"

        // Update navigation buttons
        binding.btnPrevChapter.isEnabled = currentChapterIndex > 0
        binding.btnNextChapter.isEnabled = currentChapterIndex < b.chapters.size - 1

        // Scroll to top
        binding.scrollViewContent.scrollTo(0, 0)

        // Save progress
        BookRepository.updateProgress(b.id, chapter.pageStart)
    }

    private fun toggleSoundPanel() {
        isSoundPanelVisible = !isSoundPanelVisible
        binding.soundPanel.isVisible = isSoundPanelVisible
        binding.btnSoundPanel.setImageResource(
            if (isSoundPanelVisible) R.drawable.ic_sound_active else R.drawable.ic_sound
        )
    }

    private fun showControls() {
        isControlsVisible = true
        binding.topBar.animate().alpha(1f).setDuration(200).start()
        binding.bottomBar.animate().alpha(1f).setDuration(200).start()
        binding.topBar.visibility = View.VISIBLE
        binding.bottomBar.visibility = View.VISIBLE
    }

    private fun hideControls() {
        isControlsVisible = false
        binding.topBar.animate().alpha(0f).setDuration(200).withEndAction {
            binding.topBar.visibility = View.GONE
        }.start()
        binding.bottomBar.animate().alpha(0f).setDuration(200).withEndAction {
            binding.bottomBar.visibility = View.GONE
        }.start()
        if (isSoundPanelVisible) {
            isSoundPanelVisible = false
            binding.soundPanel.visibility = View.GONE
        }
    }

    private fun scheduleHideControls() {
        hideHandler.removeCallbacks(hideRunnable)
        hideHandler.postDelayed(hideRunnable, 4000)
    }

    private fun updateSoundButton() {
        val isPlaying = soundService?.isPlaying() == true
        binding.btnSoundPanel.setImageResource(
            if (isPlaying) R.drawable.ic_sound_active else R.drawable.ic_sound
        )
    }

    private fun bindSoundService() {
        Intent(this, AmbientSoundService::class.java).also { intent ->
            bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
        }
    }

    override fun onDestroy() {
        hideHandler.removeCallbacks(hideRunnable)
        if (isServiceBound) {
            unbindService(serviceConnection)
        }
        super.onDestroy()
    }
}