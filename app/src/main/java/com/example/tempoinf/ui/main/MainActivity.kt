package com.example.tempoinf.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tempoinf.R
import com.example.tempoinf.ui.relatorio.RelatorioActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputCidade = findViewById<EditText>(R.id.inputCidade)
        val btnPrevisao = findViewById<Button>(R.id.btnPrevisao)

        btnPrevisao.setOnClickListener {

            val cidade = inputCidade.text.toString()

            if (cidade.isBlank()) {
                Toast.makeText(this, "Digite uma cidade!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, RelatorioActivity::class.java)
            intent.putExtra("cidade", cidade)
            startActivity(intent)
        }
    }
}