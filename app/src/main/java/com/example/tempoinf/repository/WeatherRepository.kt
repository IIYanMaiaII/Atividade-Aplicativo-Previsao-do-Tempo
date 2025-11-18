package com.example.tempoinf.repository

import com.example.tempoinf.network.RetrofitClient

class WeatherRepository {

    fun getWeather(city: String, apiKey: String) =
        RetrofitClient.instance.getWeatherByCity(city, apiKey)
}
