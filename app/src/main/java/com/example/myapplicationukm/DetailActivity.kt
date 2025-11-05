package com.example.myapplicationukm

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("ukm_name")
        val desc = intent.getStringExtra("ukm_desc")
        val fullDesc = intent.getStringExtra("ukm_fullDesc") // ⬅️ Tambahkan ini
        val imageRes = intent.getIntExtra("ukm_image", 0)

        val imageDetail = findViewById<ImageView>(R.id.imageDetail)
        val nameDetail = findViewById<TextView>(R.id.nameDetail)
        val descDetail = findViewById<TextView>(R.id.descDetail)
        val fullDescDetail = findViewById<TextView>(R.id.fullDescDetail) // pastikan ID ini ada di XML

        nameDetail.text = name
        descDetail.text = desc
        fullDescDetail.text = fullDesc
        imageDetail.setImageResource(imageRes)
    }
}
