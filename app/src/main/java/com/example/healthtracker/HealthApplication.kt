package com.example.healthtracker

import android.app.Application

class HealthApplication : Application() {
    val db by lazy { AppDatabase.getInstance(this) }
}