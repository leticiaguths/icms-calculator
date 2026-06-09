package br.com.weg.kotlin_26_04

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editEstado = findViewById<EditText>(R.id.textEstado)
        val editValor = findViewById<EditText>(R.id.textValor)
        val textPorcentagem = findViewById<TextView>(R.id.textPorcentagem)
        val textValorTotal = findViewById<TextView>(R.id.textValorTotal)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val containerResultado = findViewById<LinearLayout>(R.id.containerResultado)

        btnCalcular.setOnClickListener {
            val estadoInput = editEstado.text.toString().trim().uppercase()
            val valorInput = editValor.text.toString().trim()

            if (estadoInput.isEmpty() || valorInput.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val valorMercadoria = valorInput.toDoubleOrNull()
            if (valorMercadoria == null) {
                Toast.makeText(this, "Digite um valor numérico válido!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val porcentagemIcms = obterPorcentagemIcms(estadoInput)

            if (porcentagemIcms == 0.0) {
                Toast.makeText(this, "Estado inválido!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val valorIcms = valorMercadoria * (porcentagemIcms / 100)
            val valorTotal = valorMercadoria + valorIcms

            textPorcentagem.text = getString(R.string.formato_porcentagem, porcentagemIcms).replace(".", ",")

            val formatadorMoeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"))
            textValorTotal.text = formatadorMoeda.format(valorTotal)

            if (containerResultado != null) {
                if (porcentagemIcms <= 17.0) {
                    containerResultado.setBackgroundColor(Color.rgb(63, 142, 111))
                } else {
                    containerResultado.setBackgroundColor(Color.rgb(211, 47, 47))                }
            }
        }

    }

    private fun obterPorcentagemIcms(uf: String): Double {
        return when (uf) {
            "SC", "ES", "MS", "RS" -> 17.0
            "GO" -> 17.5
            "SP", "PR" -> 18.0

            "AC", "AL", "AP", "AM", "BA", "CE", "DF", "MA",
            "MT", "PA", "PB", "PE", "PI", "RN", "RO", "RR",
            "SE", "TO" -> 18.0

            "RJ" -> 20.0
            "MG" -> 18.0

            else -> 0.0
        }
    }

}