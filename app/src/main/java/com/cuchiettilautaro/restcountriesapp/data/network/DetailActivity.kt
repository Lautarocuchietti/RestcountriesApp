package com.cuchiettilautaro.restcountriesapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.cuchiettilautaro.restcountriesapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperamos el nombre enviado desde el adapter
        val countryName = intent.getStringExtra("country_name")

        // Lo mostramos en el TextView
        binding.tvCountryName.text = countryName ?: "Nombre no disponible"
    }
}
