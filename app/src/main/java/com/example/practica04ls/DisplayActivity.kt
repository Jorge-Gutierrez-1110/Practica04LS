package com.example.practica04ls

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class DisplayActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display)

        val lvResultados = findViewById<ListView>(R.id.lvResultados)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val objetosRecibidos = intent.getSerializableExtra("lista") as? Array<EventoDeportivo>

        if (objetosRecibidos != null) {
            val listaStrings = objetosRecibidos.map { evento ->
                "Nombre: ${evento.nombre}\n" +
                        "Disciplina: ${evento.disciplina}\n" +
                        "Capacidad: ${evento.capacidad}\n" +
                        "Categoría: ${evento.categoria}\n" +
                        "VIP: ${if (evento.esVip) "Sí" else "No"}"
            }

            val adaptador = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                listaStrings
            )

            lvResultados.adapter = adaptador
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}
