package com.tops.thenote

import android.content.Context
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        val lang = prefs.getString("LANG", "en") // default English
        val context = LocaleHelper.setLocale(newBase, lang!!)
        super.attachBaseContext(context)
    }

}