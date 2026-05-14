package com.br.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val intent /* intent é a interacao entre duas telas*/ =
            Intent(this, PainelActivity2::class.java)
        val btnLogin = findViewById<Button>(R.id.buttonLogin)
        val editTextEmailLogin = findViewById<EditText>(R.id.editTextEmailLogin)
        val editTextSenhaLogin = findViewById<EditText>(R.id.editTextSenhaLogin)
        btnLogin.setOnClickListener {
            if (editTextEmailLogin.text.isEmpty() || editTextSenhaLogin.text.isEmpty()) {
                Toast.makeText(
                    this,
                    "Eita! Parece que você deixou de escrever algo..",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                if (editTextEmailLogin.text.toString()
                        .equals("teste@teste.com") && editTextSenhaLogin.text.toString()
                        .equals("123")
                ) {
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Usuário ou senha inválido", Toast.LENGTH_LONG).show()
                }
            }

            val intention = Intent(this, CadastroActivity3::class.java)
            val btnCadastro = findViewById<Button>(R.id.buttonCadastrar)
            btnCadastro.setOnClickListener {
                startActivity((intention))
            }
        }
    }
}
