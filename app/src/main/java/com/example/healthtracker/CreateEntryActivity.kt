package com.example.healthtracker

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.healthtracker.databinding.ActivityCreateEntryBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CreateEntryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreateEntryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateEntryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "New entry"

        val dao = (application as HealthApplication).db.healthEntryDao()

        binding.btnSave.setOnClickListener {
            val sleep = binding.etSleep.text.toString().toDoubleOrNull()
            val water = binding.etWater.text.toString().toIntOrNull()

            if (sleep == null || water == null) {
                Toast.makeText(this, "Enter both numbers first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val today = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date())

            // Save to the database, then close this screen. The main screen updates by itself.
            lifecycleScope.launch(Dispatchers.IO) {
                dao.insert(HealthEntry(date = today, sleepHours = sleep, waterCups = water))
                withContext(Dispatchers.Main) { finish() }
            }
        }
    }
}