package com.br.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PainelActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_painel2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnVagasOcupadas = findViewById<Button>(R.id.btnVagasOcupadas)
        btnVagasOcupadas.setOnClickListener {
            val intention = Intent(this, VagasOcupadasActivity::class.java)
        startActivity(intention)
        }
        val btnVagasLivresActivity = findViewById<Button>(R.id.btnVagasLivres)
        btnVagasLivresActivity.setOnClickListener {
            val intention = Intent(this, VagasLivresActivity::class.java)
        startActivity(intention)
        }
        val btnEntradaActivity = findViewById<Button>(R.id.btnEntrada)
        btnEntradaActivity.setOnClickListener {
            val intention = Intent(this, btnEntradaActivity::class.java)
        startActivity(intention)
        }
        val btnSaidaActivity = findViewById<Button>(R.id.btnSaida)
        btnSaidaActivity.setOnClickListener {
            val intention = Intent(this, btnSaidaActivity::class.java)
        startActivity(intention)
        }
        val btnHistoricoActivity = findViewById<Button>(R.id.btnHistorico)
        btnHistoricoActivity.setOnClickListener {
            val intention = Intent(this, btnHistoricoActivity::class.java)
        startActivity(intention)
        }
    }
}