package com.example.modul5

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    val edtText = findViewById<EditText>(R.id.edtText)
    val btnShare = findViewById<Button>(R.id.btnShareTo)
    val edtPhone = findViewById<EditText>(R.id.edtPhoneNumber)
    val btnCall = findViewById<Button>(R.id.btnCall)
    val edtLocation = findViewById<EditText>(R.id.edtLocation)
    val btnMap = findViewById<Button>(R.id.btnOpenGoogleMap)
    val edtWeb = findViewById<EditText>(R.id.edtWebsite)
    val btnWeb = findViewById<Button>(R.id.btnOpenWebsite)
    val btnCamera = findViewById<Button>(R.id.btnOpenCamera)
    val btnGallery = findViewById<Button>(R.id.btnOpenGallery)
    val btnAlarm = findViewById<Button>(R.id.btnOpenAlarm)

    btnShare.setOnClickListener {
      val intent = Intent(Intent.ACTION_SEND)
      intent.type = "text/plain"
      intent.putExtra(Intent.EXTRA_TEXT, edtText.text.toString())
      startActivity(Intent.createChooser(intent, "Bagikan melalui:"))
    }

    btnCall.setOnClickListener {
      val phoneNumber = edtPhone.text.toString()
      val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
      startActivity(intent)
    }

    btnMap.setOnClickListener {
      val location = edtLocation.text.toString()
      val gmmIntentUri = Uri.parse("geo:0,0?q=$location")
      val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
      mapIntent.setPackage("com.google.android.apps.maps")
      startActivity(mapIntent)
    }

    btnWeb.setOnClickListener {
      var url = edtWeb.text.toString()
      if (!url.startsWith("http://") && !url.startsWith("https://")) {
        url = "https://$url"
      }
      val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
      startActivity(intent)
    }

    btnCamera.setOnClickListener {
      val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
      startActivity(intent)
    }

    btnGallery.setOnClickListener {
      val intent = Intent(Intent.ACTION_PICK)
      intent.type = "image/*"
      startActivity(intent)
    }

    btnAlarm.setOnClickListener {
      val intent = Intent(AlarmClock.ACTION_SET_ALARM).apply {
        putExtra(AlarmClock.EXTRA_MESSAGE, "Alarm dari Aplikasi")
        putExtra(AlarmClock.EXTRA_HOUR, 7)
        putExtra(AlarmClock.EXTRA_MINUTES, 0)
      }
      startActivity(intent)
    }
  }
}