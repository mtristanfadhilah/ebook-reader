package com.app.ebookreader.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.app.ebookreader.databinding.FragmentSettingsBinding
import com.app.ebookreader.utils.AppPreferences

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private lateinit var prefs: AppPreferences

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = AppPreferences(requireContext())
        setupSettings()
    }

    private fun setupSettings() {
        // Dark Mode
        binding.switchDarkMode.isChecked = prefs.isDarkMode
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            prefs.isDarkMode = isChecked
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Notifications
        binding.switchNotifications.isChecked = prefs.notificationsEnabled
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.notificationsEnabled = isChecked
        }

        // Keep Screen On
        binding.switchKeepScreen.isChecked = prefs.keepScreenOn
        binding.switchKeepScreen.setOnCheckedChangeListener { _, isChecked ->
            prefs.keepScreenOn = isChecked
        }

        // Auto Scroll
        binding.switchAutoScroll.isChecked = prefs.autoScrollEnabled
        binding.switchAutoScroll.setOnCheckedChangeListener { _, isChecked ->
            prefs.autoScrollEnabled = isChecked
        }

        // Text Size
        binding.tvTextSizeValue.text = "${prefs.textSize}sp"
        binding.btnTextSizeDecrease.setOnClickListener {
            if (prefs.textSize > 12) {
                prefs.textSize -= 2
                binding.tvTextSizeValue.text = "${prefs.textSize}sp"
            }
        }
        binding.btnTextSizeIncrease.setOnClickListener {
            if (prefs.textSize < 28) {
                prefs.textSize += 2
                binding.tvTextSizeValue.text = "${prefs.textSize}sp"
            }
        }

        // App version
        binding.tvAppVersion.text = "EBook Reader v1.0"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}