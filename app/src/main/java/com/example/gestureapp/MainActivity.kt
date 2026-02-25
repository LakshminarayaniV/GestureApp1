package com.example.exp4

import android.content.Intent
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gestureapp.R
import kotlin.math.abs

class MainActivity : AppCompatActivity() {

    private lateinit var gestureDetector: GestureDetector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tv = findViewById<TextView>(R.id.tv)

        gestureDetector = GestureDetector(this,
            object : GestureDetector.SimpleOnGestureListener() {

                override fun onLongPress(e: MotionEvent) {
                    tv.text = "Long Press"
                    Toast.makeText(
                        this@MainActivity,
                        "Long Press",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                override fun onDoubleTap(e: MotionEvent): Boolean {
                    tv.text = "Double Tap"

                    Toast.makeText(
                        this@MainActivity,
                        "Double Tap",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(this@MainActivity, SecondActivity::class.java)
                    startActivity(intent)

                    return true
                }

                override fun onFling(
                    e1: MotionEvent?,
                    e2: MotionEvent,
                    velocityX: Float,
                    velocityY: Float
                ): Boolean {

                    val diffX = e2.x - (e1?.x ?: 0f)

                    if (abs(diffX) > 100 && abs(velocityX) > 100) {

                        if (diffX > 0) {
                            tv.text = "Right Swipe"
                        } else {
                            tv.text = "Left Swipe"
                        }
                        return true
                    }
                    return false
                }
            })

        tv.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }
    }
}