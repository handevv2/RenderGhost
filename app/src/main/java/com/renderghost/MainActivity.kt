package com.renderghost

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvRam: TextView
    private lateinit var tvBattery: TextView
    private lateinit var tvInfo: TextView
    private lateinit var btnRefresh: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvRam = findViewById(R.id.tvRam)
        tvBattery = findViewById(R.id.tvBattery)
        tvInfo = findViewById(R.id.tvInfo)
        btnRefresh = findViewById(R.id.btnRefresh)

        btnRefresh.setOnClickListener {
            updateInfo()
        }

        updateInfo()
    }

    private fun updateInfo() {
        // RAM
        val activityManager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        val totalRam = memInfo.totalMem / (1024 * 1024)
        val availRam = memInfo.availMem / (1024 * 1024)
        val usedRam = totalRam - availRam
        tvRam.text = "RAM: $usedRam MB / $totalRam MB\nSisa: $availRam MB"

        // Baterai
        val intent = registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = intent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = intent?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        val batteryPct = if (level != -1 && scale != -1) (level * 100 / scale) else 0
        val temp = intent?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) ?: 0
        tvBattery.text = "Baterai: $batteryPct%\nSuhu: ${temp / 10.0}°C"

        // Info HP
        tvInfo.text = "HP: ${android.os.Build.MODEL}\nAndroid: ${android.os.Build.VERSION.RELEASE}"
    }
}
