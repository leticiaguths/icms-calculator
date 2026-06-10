package br.com.weg.production_planning_control

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editMaquina = findViewById<EditText>(R.id.editMaquina)
        val editProducao = findViewById<EditText>(R.id.editProducao)
        val editRejeitadas = findViewById<EditText>(R.id.editRejeitadas)
        val spinnerTurno = findViewById<Spinner>(R.id.spinnerTurno)
        val btnGerarRelatorio = findViewById<Button>(R.id.btnGerarRelatorio)

        btnGerarRelatorio.setOnClickListener {
            val maquina = editMaquina.text.toString().trim()
            val producaoStr = editProducao.text.toString().trim()
            val rejeitadasStr = editRejeitadas.text.toString().trim()
            val turno = spinnerTurno.selectedItem.toString()

            if (maquina.isEmpty() || producaoStr.isEmpty() || rejeitadasStr.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val produzidas = producaoStr.toInt()
            val rejeitadas = rejeitadasStr.toInt()

            if (produzidas <= 0) {
                Toast.makeText(this, "A produção deve ser maior que zero!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rejeitadas > produzidas) {
                Toast.makeText(this, "Rejeitadas não podem superar a produção total!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // REGRAS DE NEGÓCIO
            val aprovadas = produzidas - rejeitadas
            val percentualRejeicao = (rejeitadas.toFloat() * 100) / produzidas

            val situacao = when {
                percentualRejeicao <= 3.0f -> "Excelente"
                percentualRejeicao <= 7.0f -> "Atenção"
                else -> "Crítica"
            }

            // ENVIAR DADOS PARA A TELA 2 VIA INTENT
            val intent = Intent(this, RelatorioActivity::class.java)
            intent.putExtra("MAQUINA", maquina)
            intent.putExtra("TURNO", turno)
            intent.putExtra("PRODUZIDAS", produzidas)
            intent.putExtra("REJEITADAS", rejeitadas)
            intent.putExtra("APROVADAS", aprovadas)
            intent.putExtra("PERCENTUAL", percentualRejeicao)
            intent.putExtra("SITUACAO", situacao)
            startActivity(intent)
        }
    }
}