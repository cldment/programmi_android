package com.pippo.mysensorapp

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        lateinit var  tvSensorlist : TextView


        lateinit var sensorManager: SensorManager

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager

        val deviceSensors: List<Sensor> = sensorManager.getSensorList(Sensor.TYPE_ALL)

        var sens_list=deviceSensors.toString()

        Toast.makeText(this, sens_list, Toast.LENGTH_LONG).show()

        tvSensorlist =  findViewById(R.id.tvSensorlist)

        tvSensorlist.text=sens_list

/*
        var locationManager:LocationManager?=null
        var locationListener:LocationListener?=null




        
                val locationManager = this.getSystemService(LOCATION_SERVICE) as LocationManager

                val provider =   locationManager.getProvider(LocationManager.GPS_PROVIDER)

                //val location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                //val location=locationManager.

                val lat= location.latitude.toString()
                 val long= location.longitude.toString()


                Toast.makeText(this, long, Toast.LENGTH_LONG).show()

                Toast.makeText(this, lat, Toast.LENGTH_LONG).show()

        */

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

