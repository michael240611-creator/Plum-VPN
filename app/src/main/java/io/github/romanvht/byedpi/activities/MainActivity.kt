package io.github.romanvht.byedpi.activities

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import io.github.romanvht.byedpi.databinding.ActivityMainBinding
import io.github.romanvht.byedpi.services.ServiceManager
import io.github.romanvht.byedpi.data.Mode

class MainActivity : BaseActivity() {
    private lateinit var binding: ActivityMainBinding

    private val vpnPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                ServiceManager.start(this, Mode.VPN)
                Toast.makeText(this, "VPN Запущен!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Доступ к VPN отклонен", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // ВЫЗОВ setupToolbar() УДАЛЕН

        binding.settingsButton?.setOnClickListener {
            Toast.makeText(this, "Настройки", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        binding.dnsTestButton?.setOnClickListener {
            Toast.makeText(this, "DNS Сканер", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, DnsTestActivity::class.java))
        }

        binding.statusButtonCard?.setOnClickListener {
            Toast.makeText(this, "Запуск VPN...", Toast.LENGTH_SHORT).show()
            val intent = VpnService.prepare(this)
            if (intent != null) {
                vpnPermissionLauncher.launch(intent)
            } else {
                ServiceManager.start(this, Mode.VPN)
            }
        }
    }
}
