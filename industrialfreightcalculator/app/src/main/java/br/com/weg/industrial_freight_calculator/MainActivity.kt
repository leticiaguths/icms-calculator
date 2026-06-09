package br.com.weg.industrial_freight_calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editRegiao = findViewById<EditText>(R.id.editRegiao)
        val editValor = findViewById<EditText>(R.id.editValor)
        val txtPercentual = findViewById<TextView>(R.id.txtPercentual)
        val txtValorFrete = findViewById<TextView>(R.id.txtValorFrete)
        val txtValorTotal = findViewById<TextView>(R.id.txtValorTotal)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        btnCalcular.setOnClickListener {
            val regiaoInput = editRegiao.text.toString().trim().uppercase()
            val valorInput = editValor.text.toString().trim()

            if (regiaoInput.isEmpty() || valorInput.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val valorMercadoria = valorInput.toFloatOrNull()
            if (valorMercadoria == null) {
                Toast.makeText(this, "Digite um valor de mercadoria válido!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val percentual = when (regiaoInput) {
                "SUL" -> 0.05f
                "SUDESTE" -> 0.07f
                "CENTRO-OESTE", "CENTRO OESTE" -> 0.08f
                "NORDESTE" -> 0.10f
                "NORTE" -> 0.12f
                else -> -1.0f
            }

            if (percentual == -1.0f) {
                Toast.makeText(this, "Região inválida! Use Sul, Sudeste, Centro-Oeste, Nordeste ou Norte.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val valorFrete = valorMercadoria * percentual
            val valorTotal = valorMercadoria + valorFrete

            val formatadorMoeda = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))

            val porcentagemExibida = (percentual * 100).toInt()
            txtPercentual.text = "Percentual: $porcentagemExibida%"
            txtValorFrete.text = "Valor do Frete: ${formatadorMoeda.format(valorFrete)}"
            txtValorTotal.text = "Valor Total: ${formatadorMoeda.format(valorTotal)}"
        }
    }
}