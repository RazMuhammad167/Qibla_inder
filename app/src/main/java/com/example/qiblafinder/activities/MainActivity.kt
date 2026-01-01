package com.example.qiblafinder.activities

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.qiblafinder.R
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity(), LocationListener {

    // UI Elements
    private lateinit var tvCurrentTime: TextView
    private lateinit var tvCurrentDate: TextView
    private lateinit var tvLocation: TextView

    // Menu Items (LinearLayouts in XML)
    private lateinit var btnQuran: LinearLayout
    private lateinit var btnPrayerTimes: LinearLayout
    private lateinit var btnCompassQibla: LinearLayout
    private lateinit var btnHadith: LinearLayout
    private lateinit var btnDua: LinearLayout
    private lateinit var btnRamadan: LinearLayout
    private lateinit var btnCalendar: LinearLayout
    private lateinit var btnEvents: LinearLayout
    private lateinit var btnGallery: LinearLayout
    private lateinit var btnTasbeeh: LinearLayout
    private lateinit var btnMedia: LinearLayout
    private lateinit var btnKalimas: LinearLayout
    private lateinit var btnNamesAllah: LinearLayout
    private lateinit var btnNamesMuhammad: LinearLayout
    private lateinit var btnZakat: LinearLayout
    private lateinit var btnSalah: LinearLayout

    private lateinit var locationManager: LocationManager
    private lateinit var geocoder: Geocoder

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Enable Edge-to-Edge
        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        // 2. Handle System Bar Insets (Padding)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 3. Initialize Views
        initViews()

        // 4. Setup Location
        locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
        geocoder = Geocoder(this, Locale.getDefault())

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0L, 0f, this)
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1)
        }

        // 5. Start Clock and Click Listeners
        updateTime()
        setupClickListeners()
    }

    private fun initViews() {
        tvCurrentTime = findViewById(R.id.tvCurrentTime)
        tvCurrentDate = findViewById(R.id.tvCurrentDate)
        tvLocation = findViewById(R.id.tvLocation)

        btnQuran = findViewById(R.id.btnQuran)
        btnPrayerTimes = findViewById(R.id.btnPrayerTimes)
        btnCompassQibla = findViewById(R.id.btnCompassQibla)
        btnHadith = findViewById(R.id.btnHadith)
        btnDua = findViewById(R.id.btnDua)
        btnRamadan = findViewById(R.id.btnRamadan)
        btnCalendar = findViewById(R.id.btnCalendar)
        btnEvents = findViewById(R.id.btnEvents)
        btnGallery = findViewById(R.id.btnGallery)
        btnTasbeeh = findViewById(R.id.btnTasbeeh)
        btnMedia = findViewById(R.id.btnMedia)
        btnKalimas = findViewById(R.id.btnKalimas)
        btnNamesAllah = findViewById(R.id.btnNamesAllah)
        btnNamesMuhammad = findViewById(R.id.btnNamesMuhammad)
        btnZakat = findViewById(R.id.btnZakat)
        btnSalah = findViewById(R.id.btnSalah)
    }

    private fun setupClickListeners() {
        btnCompassQibla.setOnClickListener {
            startActivity(Intent(this, QiblaActivity::class.java))
        }
        btnTasbeeh.setOnClickListener {
            startActivity(Intent(this, TasbeehActivity::class.java))
        }
        btnNamesAllah.setOnClickListener {
            startActivity(Intent(this, NinetyNineNamesActivity::class.java))
        }
        btnPrayerTimes.setOnClickListener {
            startActivity(Intent(this, CurrentPrayerTimesActivity::class.java))
        }

    }

    private fun updateTime() {
        val handler = Handler(Looper.getMainLooper())
        val runnable = object : Runnable {
            @SuppressLint("DefaultLocale", "SimpleDateFormat")
            override fun run() {
                val calendar = Calendar.getInstance()

                // Date Format: Wednesday, Oct 25
                val df = SimpleDateFormat("EEEE, MMM dd")
                tvCurrentDate.text = df.format(calendar.time)

                // Time Format: 12:00:00 PM
                val hour = calendar.get(Calendar.HOUR_OF_DAY)
                val minute = calendar.get(Calendar.MINUTE)
                val second = calendar.get(Calendar.SECOND)
                val amPm = if (hour < 12) "AM" else "PM"
                val displayHour = if (hour % 12 == 0) 12 else hour % 12

                tvCurrentTime.text = String.format("%02d:%02d:%02d %s", displayHour, minute, second, amPm)

                handler.postDelayed(this, 1000)
            }
        }
        handler.post(runnable)
    }

    override fun onLocationChanged(location: Location) {
        try {
            val addresses: List<Address>? = geocoder.getFromLocation(location.latitude, location.longitude, 1)
            if (!addresses.isNullOrEmpty()) {
                val cityName = addresses[0].locality
                tvLocation.text = "Current City: $cityName"
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                    locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0L, 0f, this)
                }
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Boilerplate for LocationListener
    override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
    override fun onProviderEnabled(provider: String) {}
    override fun onProviderDisabled(provider: String) {}
}