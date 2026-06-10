package br.com.weg.production_planning_control

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RelatorioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        val txtResumoMaquina = findViewById<TextView>(R.id.txtResumoMaquina)
        val txtResumoTurno = findViewById<TextView>(R.id.txtResumoTurno)
        val txtResumoProduzidas = findViewById<TextView>(R.id.txtResumoProduzidas)
        val txtResumoRejeitadas = findViewById<TextView>(R.id.txtResumoRejeitadas)
        val txtResumoAprovadas = findViewById<TextView>(R.id.txtResumoAprovadas)
        val txtResumoPercentual = findViewById<TextView>(R.id.txtResumoPercentual)
        val txtResumoSituacao = findViewById<TextView>(R.id.txtResumoSituacao)
        val btnNovoRegistro = findViewById<Button>(R.id.btnNovoRegistro)

        // CAPTURAR DADOS DA INTENT
        val maquina = intent.getStringExtra("MAQUINA") ?: ""
        val turno = intent.getStringExtra("TURNO") ?: ""
        val produzidas = intent.getIntExtra("PRODUZIDAS", 0)
        val rejeitadas = intent.getIntExtra("REJEITADAS", 0)
        val aprovadas = intent.getIntExtra("APROVADAS", 0)
        val percentual = intent.getFloatExtra("PERCENTUAL", 0.0f)
        val situacao = intent.getStringExtra("SITUACAO") ?: ""

        // EXIBIR OS DADOS RECEBIDOS
        txtResumoMaquina.text = "Máquina: $maquina"
        txtResumoTurno.text = "Turno: $turno"
        txtResumoProduzidas.text = "Quantidade Produzida: $produzidas"
        txtResumoRejeitadas.text = "Quantidade Rejeitada: $rejeitadas"
        txtResumoAprovadas.text = "Quantidade Aprovada: $aprovadas"
        txtResumoPercentual.text = String.format("Percentual Rejeição: %.2f%%", percentual)
        txtResumoSituacao.text = "Situação da Produção: $situacao"

        // EVENTO PARA FECHAR A TELA E RETORNAR
        btnNovoRegistro.setOnClickListener {
            finish() // Fecha a tela de relatório e volta para a tela inicial limpa
        }
    }
}