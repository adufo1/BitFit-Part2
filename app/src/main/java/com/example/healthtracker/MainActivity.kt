package com.example.healthtracker

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.healthtracker.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val entries = mutableListOf<HealthEntry>()
    private lateinit var adapter: EntryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = EntryAdapter(entries)
        binding.rvEntries.adapter = adapter
        binding.rvEntries.layoutManager = LinearLayoutManager(this)

        val dao = (application as HealthApplication).db.healthEntryDao()

        // The database is the only source for the list. Any new row shows up here automatically.
        lifecycleScope.launch {
            dao.getAll().collect { list ->
                entries.clear()
                entries.addAll(list)
                adapter.notifyDataSetChanged()
                updateAverages(list)
                updateTrend(list)
            }
        }

        binding.btnSave.setOnClickListener {
            val sleep = binding.etSleep.text.toString().toDoubleOrNull()
            val water = binding.etWater.text.toString().toIntOrNull()

            if (sleep == null || water == null) {
                Toast.makeText(this, "Enter both numbers first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val today = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date())

            lifecycleScope.launch(Dispatchers.IO) {
                dao.insert(HealthEntry(date = today, sleepHours = sleep, waterCups = water))
            }

            binding.etSleep.text.clear()
            binding.etWater.text.clear()
        }
    }

    private fun updateAverages(list: List<HealthEntry>) {
        if (list.isEmpty()) {
            binding.tvAverages.text = "No entries yet"
            return
        }
        val avgSleep = list.map { it.sleepHours }.average()
        val avgWater = list.map { it.waterCups }.average()
        binding.tvAverages.text = String.format(
            Locale.getDefault(),
            "Average sleep: %.1f hours | Average water: %.1f cups",
            avgSleep, avgWater
        )
    }

    // The list is newest first, so list[0] is the latest entry.
    private fun updateTrend(list: List<HealthEntry>) {
        if (list.size < 2) {
            binding.tvTrend.text = "Add one more entry to see your trend"
            return
        }
        val latest = list[0]
        val earlier = list.drop(1)
        val sleepDiff = latest.sleepHours - earlier.map { it.sleepHours }.average()
        val waterDiff = latest.waterCups - earlier.map { it.waterCups }.average()

        binding.tvTrend.text = "Latest entry vs your earlier average:\n" +
                "Sleep: ${describeChange(sleepDiff, "hours")}\n" +
                "Water: ${describeChange(waterDiff, "cups")}"
    }

    private fun describeChange(diff: Double, unit: String): String {
        val amount = String.format(Locale.getDefault(), "%.1f", abs(diff))
        return when {
            diff > 0.05 -> "up $amount $unit"
            diff < -0.05 -> "down $amount $unit"
            else -> "about the same"
        }
    }
}