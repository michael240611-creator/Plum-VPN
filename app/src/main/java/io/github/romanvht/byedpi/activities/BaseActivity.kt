package io.github.romanvht.byedpi.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.github.romanvht.byedpi.utility.SettingsUtils
import io.github.romanvht.byedpi.utility.getPreferences
import io.github.romanvht.byedpi.utility.getStringNotNull

abstract class BaseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val prefs = getPreferences()
        val lang = prefs.getStringNotNull("language", "system")
        SettingsUtils.setLang(lang)
        val theme = prefs.getStringNotNull("app_theme", "system")
        SettingsUtils.setTheme(theme)
        super.onCreate(savedInstanceState)
    }

    // setupToolbar() полностью удален
}
