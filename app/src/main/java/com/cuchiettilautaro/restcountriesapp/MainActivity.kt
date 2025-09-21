package com.cuchiettilautaro.restcountriesapp

import android.os.Bundle
import android.view.View.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cuchiettilautaro.restcountriesapp.databinding.ActivityMainBinding
import com.cuchiettilautaro.restcountriesapp.data.Country
import com.cuchiettilautaro.restcountriesapp.data.network.RetrofitClient
import com.squareup.picasso.Picasso
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpClickListener()
    }

    private fun setUpClickListener() {
        binding.btnSearch.setOnClickListener {
            val countryInput = binding.etSearch.text.toString().trim().lowercase()
            if (countryInput.isNotEmpty()) {
                searchCountry(countryInput)
            } else {
                Toast.makeText(this, "Por favor ingresa el nombre de un país", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun searchCountry(countryName: String) {
        showLoading(true)

        RetrofitClient.apiService.getCountries().enqueue(object : Callback<List<Country>> {
            override fun onResponse(call: Call<List<Country>>, response: Response<List<Country>>) {
                if (response.isSuccessful) {
                    val country = response.body()?.find {
                        it.name.common.equals(countryName, ignoreCase = true)
                    }

                    country?.let {
                        displayCountry(it)
                    } ?: showError("No se encontró información del país")
                } else {
                    when (response.code()) {
                        404 -> showError("País no encontrado")
                        500 -> showError("Hubo un error del servidor")
                        else -> showError("Error: ${response.code()}")
                    }
                }
                showLoading(false)
            }

            override fun onFailure(call: Call<List<Country>>, t: Throwable) {
                showError("Error de conexión: ${t.message}")
                showLoading(false)
            }
        })
    }

    private fun displayCountry(country: Country) {
        binding.apply {
            cardCountry.visibility = VISIBLE
            tvError.visibility = GONE

            tvCountryName.text = country.name.common
            tvCountryCapital.text = "Capital: ${country.capital?.joinToString(", ") ?: "N/A"}"
            tvCountryRegion.text = "Región: ${country.region}"
            tvCountrySubregion.text = "Subregión: ${country.subregion ?: "N/A"}"
            tvCountryPopulation.text = "Población: ${country.population}"
            tvCountryLanguages.text = "Idiomas: ${country.languages?.values?.joinToString(", ") ?: "N/A"}"
            tvCountryCurrencies.text = "Moneda: ${country.currencies?.values?.joinToString(", ") { "${it.name} (${it.symbol})" } ?: "N/A"}"

            country.flags.png.let { url ->
                Picasso.get()
                    .load(url)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_foreground)
                    .into(ivFlag)
            }
        }
    }

    private fun showError(message: String) {
        binding.tvError.text = message
        binding.tvError.visibility = VISIBLE
        binding.cardCountry.visibility = GONE
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) VISIBLE else GONE
        binding.btnSearch.isEnabled = !show
        binding.cardCountry.visibility = if (show) GONE else binding.cardCountry.visibility
        binding.tvError.visibility = if (show) GONE else binding.tvError.visibility
    }
}

