package com.tops.thenote

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import com.tops.thenote.databinding.ActivityLanguageBinding
import java.util.Locale

class LanguageActivity : BaseActivity() {

    private lateinit var binding: ActivityLanguageBinding
    private var selectedLang: String? = null
    private var selectedIcon: ImageView? = null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Default icons
        val defaultIcon = android.R.drawable.btn_star // outline star
        val selectedIconRes = android.R.drawable.btn_radio // filled star

        // Helper function for selecting language
        fun selectLanguage(langCode: String, icon: ImageView) {

            if (selectedLang == langCode) {
                // Case 1: Same language clicked again → deselect
                icon.setImageResource(defaultIcon)
                selectedLang = null
                selectedIcon = null
            } else {
                // Case 2: New language selected
                selectedIcon?.setImageResource(defaultIcon) // reset old
                selectedLang = langCode
                icon.setImageResource(selectedIconRes)
                selectedIcon = icon
            }
//            // Reset previously selected icon
//            selectedIcon?.setImageResource(defaultIcon)
//
//            // Update newly selected
//            selectedLang = langCode
//            icon.setImageResource(selectedIconRes)
//
//            // Save selected icon for next deselect
//            selectedIcon = icon
        }

        // Click listeners for language buttons
        binding.btnGujarati.setOnClickListener {
            selectLanguage("gu", binding.btngujarati)
        }
        binding.btnEnglish.setOnClickListener {
            selectLanguage("en", binding.btnenglish)
        }
        binding.btnHindi.setOnClickListener {
            selectLanguage("hi", binding.btnhindi)
        }
        binding.btnSpanish.setOnClickListener {
            selectLanguage("es", binding.btnspanish)
        }
        binding.btnKorean.setOnClickListener {
            selectLanguage("ko", binding.btnkorean)
        }

        // Change button click
        binding.btnChange.setOnClickListener {
            if (selectedLang != null) {
                // Save selected language
                getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                    .edit()
                    .putString("LANG", selectedLang)
                    .apply()

                // Restart from MainActivity without going back
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }
        }
    }
}

object LocaleHelper {

    fun setLocale(context: Context, languageCode: String): Context {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val config = Configuration()
        config.setLocale(locale)

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            context.createConfigurationContext(config)
        } else {
            @Suppress("DEPRECATION")
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
            context
        }
    }
}