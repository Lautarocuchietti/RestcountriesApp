package com.cuchiettilautaro.restcountriesapp.data.network

import com.cuchiettilautaro.restcountriesapp.data.Country
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("all")
    fun getCountries(): Call<List<Country>>
}
