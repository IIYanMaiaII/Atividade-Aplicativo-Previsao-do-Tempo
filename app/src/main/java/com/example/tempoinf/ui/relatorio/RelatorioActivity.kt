package com.example.tempoinf.ui.relatorio

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tempoinf.R
import com.example.tempoinf.ui.viewModel.WeatherViewModel
import androidx.activity.viewModels
import coil.load

class RelatorioActivity : AppCompatActivity() {

    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        val cidade = intent.getStringExtra("cidade") ?: ""

        val btnVoltar = findViewById<ImageView>(R.id.btnVoltar)
        val txtCidade = findViewById<TextView>(R.id.txtCidade)
        val txtTempSituacao = findViewById<TextView>(R.id.txtTempSituacao)
        val txtMax = findViewById<TextView>(R.id.txtMax)
        val txtMin = findViewById<TextView>(R.id.txtMin)
        val txtSensacao = findViewById<TextView>(R.id.txtSensacao)
        val txtVento = findViewById<TextView>(R.id.txtVento)
        val txtHumidade = findViewById<TextView>(R.id.txtHumidade)
        val imgIconeTempo = findViewById<ImageView>(R.id.imgIconeTempo)


        txtCidade.text = cidade

        // OBSERVA DADOS
        viewModel.weatherData.observe(this) { dados ->

            val iconCode = dados.weather[0].icon
            val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"

            imgIconeTempo.load(iconUrl)

            txtTempSituacao.text = "${dados.main.temp}°C, ${dados.weather[0].description}"
            txtMax.text = "Temperatura Máx: ${dados.main.temp_max}°C"
            txtMin.text = "Temperatura Mín: ${dados.main.temp_min}°C"
            txtSensacao.text = "Sensação Térmica: ${dados.main.feels_like}°C"
            txtVento.text = "Vento: ${dados.wind.speed} km/h"
            txtHumidade.text = "Humidade: ${dados.main.humidity}%"
        }

        // OBSERVA ERROS
        viewModel.errorMessage.observe(this) {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }

        // CHAMA A BUSCA
        viewModel.buscarClima(cidade)

        btnVoltar.setOnClickListener { finish() }
    }
}