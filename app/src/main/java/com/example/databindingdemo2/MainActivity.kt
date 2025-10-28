package com.example.databindingdemo2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.databindingdemo2.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    var score: Int=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    //        var binding: ActivityMainBinding=DataBindingUtil.setContentView(
    //            this, R.layout.activity_main)
    //Work: Click button and the score increase
    //1. Traditional Way
    //        setContentView(R.layout.activity_main)
    //        var btn = findViewById<Button>(R.id.btnClick)
    //        btn.setOnClickListener {
    //            var txtView = findViewById<TextView>(R.id.txtView)
    //            txtView.text = ""+score++
    //        }

    //2. Traditional Binding
//        var binding: ActivityMainBinding=DataBindingUtil.setContentView(this, R.layout.activity_main)
//        binding.btnClick.setOnClickListener {
//            binding.txtView.text =""+score++;
//        }
    //3. Variable Binding
        var binding: ActivityMainBinding=DataBindingUtil.setContentView(this, R.layout.activity_main)
        binding.btnClick.setOnClickListener {
            binding.textContent =""+score++;
        }
    }

}