package com.example.uitask

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var dataList: ArrayList<DataClass>
    lateinit var imageList: Array<Int>
    lateinit var titleList: Array<String>
    lateinit var subtitleList: Array<String>
    lateinit var bgcolorList: Array<Int>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        imageList = arrayOf(
            R.drawable.b_satellite_trackers,
            R.drawable.b_hiking_track,
            R.drawable.b_weather_forecast,
            R.drawable.b_nasa_api,
            R.drawable.b_world_fm,
            R.drawable.b_speed_camera,
            R.drawable.b_route_finder,
            R.drawable.car_main
        )

        titleList = arrayOf(
            "Satellite Trackers",
            "Hiking Trails",
            "Weather",
            "NASA",
            "World FM",
            "Speed Camera",
            "Offline Routes",
            "Main Car"
        )

        subtitleList = arrayOf(
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
            "Get alerts about speed Cameras",
        )

        bgcolorList = arrayOf(
            Color.parseColor("#FD6D2E"),
            Color.parseColor("#87D5FD"),
            Color.parseColor("#B0A2FF"),
            Color.parseColor("#FDB55F"),
            Color.parseColor("#7788AF"),
            Color.parseColor("#87D4FC"),
            Color.parseColor("#AC9EFE"),
            Color.parseColor("#919294"),
        )

        recyclerView = findViewById<RecyclerView>(R.id.recyclerview)
        recyclerView.layoutManager = LinearLayoutManager(this)
        dataList = arrayListOf<DataClass>()
        getData()

        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.statusBars())

    }

    private fun getData(){
        for (i in imageList.indices){
            val dataClass = DataClass(imageList[i], titleList[i], subtitleList[i], bgcolorList[i])
            dataList.add(dataClass)
        }
        recyclerView.adapter = Adapter(dataList)
    }
}