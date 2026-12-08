package com.magnetometr.magnetometr

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.sqrt
import android.widget.TextView
import android.graphics.Color
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity(), SensorEventListener {
    private lateinit var sensorManager: SensorManager
    private var magnetometer: Sensor? = null
    private lateinit var textFieldValue: TextView
    private lateinit var textFieldInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textFieldValue = findViewById(R.id.textFieldValue)
        textFieldInfo = findViewById(R.id.textFieldInfo)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        magnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        if (magnetometer == null) {
            textFieldInfo.text = getString(R.string.no_magnetometer)
        }
    }

    override fun onResume() {
        super.onResume()

        magnetometer?.also {
            sensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_UI
            )
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        val magnitude = sqrt(x*x + y*y + z*z)
        val rounded = magnitude.roundToInt()

        textFieldValue.text = String.format("%d µT", rounded)

        if(magnitude < 60) {
            textFieldInfo.text = getString(R.string.low_field)
            textFieldInfo.setTextColor(Color.parseColor("#08AA54"))
        }
        else if(magnitude < 100) {
            textFieldInfo.text = getString(R.string.elevated_field)
            textFieldInfo.setTextColor(Color.parseColor("#EEBD25"))
        }
        else if(magnitude >= 100) {
            textFieldInfo.text = getString(R.string.strong_interference)
            textFieldInfo.setTextColor(Color.parseColor("#FF525D"))
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}