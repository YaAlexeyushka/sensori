package com.example.mysensors

import android.hardware.SensorManager
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var sensorManager: SensorManager
    private lateinit var spinner: Spinner
    private lateinit var listSensor: TextView

    private val sensorTypes = arrayOf(
        intArrayOf(2, 5, 6, 12, 13),
        intArrayOf(1, 4, 8, 9, 10, 11, 15, 16, 17, 18, 19, 30),
        intArrayOf(21, 31, 34)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        spinner = findViewById(R.id.spinner)
        listSensor = findViewById(R.id.list_sensor)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.type_sensors,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                showSensors(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun showSensors(categoryIndex: Int) {
        val sb = StringBuilder()
        for (type in sensorTypes[categoryIndex]) {
            val sensors = sensorManager.getSensorList(type)
            for (sensor in sensors) {
                sb.append(sensor.name).append("\n")
            }
        }
        listSensor.text = sb.toString()
    }
}
