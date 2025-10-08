package com.alica.runnablekotlin

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.alica.runnablekotlin.databinding.ActivityMainBinding
import kotlinx.coroutines.Runnable

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding
    var number = 0
    var runnable : Runnable = Runnable {  }
    var handler : Handler = Handler(Looper.getMainLooper())


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
    }

    fun start(view : View){

        number = 0

        runnable = object : Runnable{
            override fun run() {
                number += 1
                binding.textView.text = "Time : ${number}"
                handler.postDelayed(runnable,1000)
            }
        }

        handler.post(runnable)
        binding.startBtn.isEnabled = false

    }

    fun stop(view : View){

        binding.startBtn.isEnabled = true
        number = 0
        binding.textView.text = "Time : 0"
        handler.removeCallbacks(runnable)


    }



}