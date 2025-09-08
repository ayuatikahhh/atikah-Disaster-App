package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.disasterapp.databinding.ActivityMainBinding
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapterDisaster = DisasterAdapter(generateDummy()) {disaster ->
            Toast.makeText(this, "You clicked on ${disaster.nameDisaster}", Toast.LENGTH_SHORT).show()
        }

        with(binding){
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = GridLayoutManager(this@MainActivity, 2) // Grid 2 kolom
                // kalau mau daftar biasa, pakai: LinearLayoutManager(this@MainActivity)
            }
        }
    }
    private fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster("Tsunami", "Natural"),
            Disaster("Volcanic Eruption", "Natural"),
            Disaster("Earthquake", "Natural"),
            Disaster("Flood", "Natural"),
            Disaster("Wildfire", "Natural"),
            Disaster("Hurricane", "Natural"),
            Disaster("Landslide", "Natural"),
            Disaster("Drought", "Natural"),
            Disaster("Blizzard", "Natural"),
            Disaster("Heatwave", "Natural"),
            Disaster("Cyclone", "Natural"),
            Disaster("Avalanche", "Natural"),
            Disaster("Nuclear Accident", "Man-made"),
            Disaster("Terrorist Attack", "Man-made"),
            Disaster("War", "Man-made"),
            Disaster("Chemical Spill", "Man-made"),
            Disaster("Plane Crash", "Man-made"),
            Disaster("Oil Spill", "Man-made"),
            Disaster("Industrial Explosion", "Man-made"),
            Disaster("Building Collapse", "Man-made"),
            Disaster("Dam Failure", "Man-made"),
            Disaster("Power Outage", "Man-made"),
            Disaster("Cyber Attack", "Man-made"),
            Disaster("Transportation Accident", "Man-made"),
            Disaster("Gas Leak", "Man-made"),
            Disaster("Nuclear Test Fallout", "Man-made"),
            Disaster("Bridge Collapse", "Man-made"),
            Disaster("Radiation Exposure", "Man-made"),
            Disaster("Water Contamination", "Man-made"),
            Disaster("Mining Accident", "Man-made"),
            Disaster("Biological Attack", "Man-made"),
            Disaster("Arson", "Man-made")


        )
    }
}