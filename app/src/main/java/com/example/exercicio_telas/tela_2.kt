package com.example.exercicio_telas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.exercicio_telas.databinding.ActivityTela2Binding

class tela_2 : AppCompatActivity() {

    private lateinit var binding: ActivityTela2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

       binding = ActivityTela2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVoltar.setOnClickListener {
            finish()
        }

    }
}