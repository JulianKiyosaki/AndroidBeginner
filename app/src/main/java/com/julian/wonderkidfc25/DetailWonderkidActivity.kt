package com.julian.wonderkidfc25

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailWonderkidActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_wonderkid)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val wonderkid = intent.getParcelableExtra<Wonderkid>(MainActivity.INTENT_PARCELABLE)

        val imgWonderkid = findViewById<ImageView>(R.id.img_item_photo)
        val nameWonderkid = findViewById<TextView>(R.id.rv_item_name)
        val descWonderkid = findViewById<TextView>(R.id.rv_item_description)
        val biography = findViewById<TextView>(R.id.rv_item_biography)

        if (wonderkid != null) {

            if (wonderkid.nameWonderkid == "Special Character") {
                imgWonderkid.setImageResource(R.drawable.ambalingham)
                nameWonderkid.text = "Amballingham"
            } else {
                imgWonderkid.setImageResource(wonderkid.imgWonderkid)
                nameWonderkid.text = wonderkid.nameWonderkid
            }

            descWonderkid.text = wonderkid.descWonderkid.joinToString("\n")
            biography.text = wonderkid.biography
        } else {
            imgWonderkid.setImageResource(R.drawable.locked)
            nameWonderkid.text = "Data not found"
            descWonderkid.text = "Description not found"
            biography.text = "Biography not found"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
