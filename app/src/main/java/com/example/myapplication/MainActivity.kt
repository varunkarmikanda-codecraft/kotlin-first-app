package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val images = intArrayOf(
        R.drawable.android,
        R.drawable.angular,
        R.drawable.arch_linux,
        R.drawable.docker,
        R.drawable.nestjs,
        R.drawable.rust,
        R.drawable.type_script,
        R.drawable.apple,
        R.drawable.go,
        R.drawable.java
    )

    private var currentIndex = 0

    private lateinit var image: ImageView
    private lateinit var btnPrevious: AppCompatButton
    private lateinit var btnNext: AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        image = findViewById<ImageView>(R.id.img_image)
        btnPrevious = findViewById<AppCompatButton>(R.id.btn_previous)
        btnNext = findViewById<AppCompatButton>(R.id.btn_next)

        image.setImageResource(images[currentIndex])

        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % images.size
            image.setImageResource(images[currentIndex])
        }

        btnPrevious.setOnClickListener {
            currentIndex = if (currentIndex - 1 < 0) images.size - 1 else currentIndex - 1
            image.setImageResource(images[currentIndex])
        }
    }
}