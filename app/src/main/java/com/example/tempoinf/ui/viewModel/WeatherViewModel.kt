package com.example.tempoinf.ui.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.tempoinf.model.WeatherResponse
import com.example.tempoinf.repository.WeatherRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class WeatherViewModel : ViewModel() {

    private val repo = WeatherRepository()

    val weatherData = MutableLiveData<WeatherResponse>()
    val errorMessage = MutableLiveData<String>()

    private val API_KEY = "20b54e16469939f645782ca5d36e8071"

    fun buscarClima(cidade: String) {

        repo.getWeather(cidade, API_KEY).enqueue(object : Callback<WeatherResponse> {

            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {
                if (response.isSuccessful) {
                    weatherData.value = response.body()
                } else {
                    errorMessage.value = "Cidade não encontrada!"
                }
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                errorMessage.value = "Erro: ${t.message}"
            }
        })
    }
}
