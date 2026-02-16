package com.example.practica04ls

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var misEventos = arrayOfNulls<EventoDeportivo>(5)
    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etDisciplina = findViewById<EditText>(R.id.etDisciplina)
        val etCapacidad = findViewById<EditText>(R.id.etCapacidad)
        val spCategoria = findViewById<Spinner>(R.id.spCategoria)
        val swVip = findViewById<androidx.appcompat.widget.SwitchCompat>(R.id.swVip)

        val opciones = arrayOf("Amateur", "Profesional", "Elite")
        spCategoria.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)

        findViewById<Button>(R.id.btnRegistrar).setOnClickListener {
            if (etNombre.text.isBlank() || etDisciplina.text.isBlank()) {
                Toast.makeText(this, "Captura datos primero", Toast.LENGTH_SHORT).show()
            } else if (contador < 5) {
                misEventos[contador] = EventoDeportivo(
                    etNombre.text.toString(),
                    etDisciplina.text.toString(),
                    etCapacidad.text.toString().toIntOrNull() ?: 0,
                    swVip.isChecked,
                    spCategoria.selectedItem.toString()
                )
                contador++
                Toast.makeText(this, "Registro realizado", Toast.LENGTH_SHORT).show()
                limpiarCampos(etNombre, etDisciplina, etCapacidad, swVip)
            }
        }

        findViewById<Button>(R.id.btnBuscar).setOnClickListener {
            val encontrado = misEventos.find { it?.nombre == etNombre.text.toString() }
            if (encontrado != null) {
                etDisciplina.setText(encontrado.disciplina)
                etCapacidad.setText(encontrado.capacidad.toString())
                swVip.isChecked = encontrado.esVip
            } else {
                Toast.makeText(this, "No se encontró el evento", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            limpiarCampos(etNombre, etDisciplina, etCapacidad, swVip)
        }

        findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            val nombre = etNombre.text.toString()
            var exito = false
            for (i in 0 until contador) {
                if (misEventos[i]?.nombre == nombre) {
                    misEventos[i] = null
                    exito = true
                    break
                }
            }
            if (exito) {
                Toast.makeText(this, "Evento eliminado", Toast.LENGTH_SHORT).show()
                limpiarCampos(etNombre, etDisciplina, etCapacidad, swVip)
            } else {
                Toast.makeText(this, "No se encontró", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnImprimir).setOnClickListener {
            val intent = Intent(this, DisplayActivity::class.java)
            val datos = misEventos.filterNotNull().toTypedArray()
            intent.putExtra("lista", datos)
            startActivity(intent)
        }
    }

    private fun limpiarCampos(
        n: EditText,
        d: EditText,
        c: EditText,
        s: androidx.appcompat.widget.SwitchCompat
    ) {
        n.text.clear()
        d.text.clear()
        c.text.clear()
        s.isChecked = false
    }
}
