package com.app.ebookreader.ui.sounds

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import com.app.ebookreader.databinding.FragmentSoundsBinding
import com.app.ebookreader.utils.AppPreferences

class SoundsFragment : Fragment() {

    private var _binding: FragmentSoundsBinding? = null
    private val binding get() = _binding!!
    private lateinit var prefs: AppPreferences
    private var soundService: AmbientSoundService? = null
    private var isBound = false

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as AmbientSoundService.SoundBinder
            soundService = binder.getService()
            isBound = true
            updateUI()
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            isBound = false
            soundService = null
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSoundsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = AppPreferences(requireContext())
        setupVolumeControls()
        
        Intent(requireContext(), AmbientSoundService::class.java).also { intent ->
            requireContext().bindService(intent, connection, Context.BIND_AUTO_CREATE)
        }
    }

    private fun setupVolumeControls() {
        binding.seekBarMaster.progress = 70 // Mock master volume
        binding.seekBarAmbient.progress = prefs.ambientVolume
        
        binding.seekBarAmbient.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    prefs.ambientVolume = progress
                    soundService?.setVolume(progress / 100f)
                    binding.tvAmbientVolume.text = "$progress%"
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun updateUI() {
        val currentSound = soundService?.getCurrentSound()
        if (soundService?.isPlaying() == true && currentSound != null) {
            binding.tvCurrentlyPlaying.text = "▶ ${currentSound.emoji} ${currentSound.displayName} sedang diputar"
        } else {
            binding.tvCurrentlyPlaying.text = "Tidak ada suara yang diputar"
        }
        binding.tvAmbientVolume.text = "${prefs.ambientVolume}%"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        if (isBound) {
            requireContext().unbindService(connection)
            isBound = false
        }
        _binding = null
    }
}