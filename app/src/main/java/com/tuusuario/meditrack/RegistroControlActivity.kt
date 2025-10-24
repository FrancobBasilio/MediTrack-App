package com.tuusuario.meditrack

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.tuusuario.meditrack.data.dao.PersonaDAO
import com.tuusuario.meditrack.model.Persona
import java.text.SimpleDateFormat
import java.util.*

class RegistroControlActivity : AppCompatActivity() {

    private lateinit var etNombresApellidos: EditText
    private lateinit var etEdad: EditText
    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var etPresionArterial: EditText
    private lateinit var etComentario: EditText
    private lateinit var btnGuardar: Button
    private lateinit var btnCancelar: Button

    private lateinit var personaDAO: PersonaDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_control)

        personaDAO = PersonaDAO(this)
        inicializarVistas()
        configurarListeners()
    }

    private fun inicializarVistas() {
        etNombresApellidos = findViewById(R.id.etNombresApellidos)
        etEdad = findViewById(R.id.etEdad)
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        etPresionArterial = findViewById(R.id.etPresionArterial)
        etComentario = findViewById(R.id.etComentario)
        btnGuardar = findViewById(R.id.btnGuardar)
        btnCancelar = findViewById(R.id.btnCancelar)
    }

    private fun configurarListeners() {
        btnGuardar.setOnClickListener {
            if (validarCampos()) {
                guardarRegistro()
            }
        }

        btnCancelar.setOnClickListener {
            finish()
        }
    }

    private fun validarCampos(): Boolean {
        if (etNombresApellidos.text.toString().trim().isEmpty()) {
            etNombresApellidos.error = "Ingrese nombres y apellidos"
            etNombresApellidos.requestFocus()
            return false
        }

        if (etEdad.text.toString().trim().isEmpty()) {
            etEdad.error = "Ingrese la edad"
            etEdad.requestFocus()
            return false
        }

        if (etPeso.text.toString().trim().isEmpty()) {
            etPeso.error = "Ingrese el peso"
            etPeso.requestFocus()
            return false
        }

        if (etAltura.text.toString().trim().isEmpty()) {
            etAltura.error = "Ingrese la altura"
            etAltura.requestFocus()
            return false
        }

        if (etPresionArterial.text.toString().trim().isEmpty()) {
            etPresionArterial.error = "Ingrese la presión arterial"
            etPresionArterial.requestFocus()
            return false
        }

        return true
    }

    private fun guardarRegistro() {
        val calendario = Calendar.getInstance()
        val formatoFecha = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val formatoHora = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

        val fechaActual = formatoFecha.format(calendario.time)
        val horaActual = formatoHora.format(calendario.time)

        val persona = Persona(
            nombresApellidos = etNombresApellidos.text.toString().trim(),
            edad = etEdad.text.toString().toInt(),
            peso = etPeso.text.toString().toDouble(),
            altura = etAltura.text.toString().toDouble(),
            presionArterial = etPresionArterial.text.toString().trim(),
            comentario = etComentario.text.toString().trim(),
            fechaRegistro = fechaActual,
            horaRegistro = horaActual
        )

        val resultado = personaDAO.insertar(persona)

        if (resultado > 0) {
            mostrarAlertaExito()
        } else {
            Toast.makeText(this, "Error al guardar el registro", Toast.LENGTH_SHORT).show()
        }
    }

    private fun mostrarAlertaExito() {
        AlertDialog.Builder(this)
            .setTitle("Registro correcto")
            .setMessage("Su registro de control medico se realizo correctamente")
            .setPositiveButton("Entendido") { dialog, _ ->
                dialog.dismiss()
                limpiarCampos()
                finish()
            }
            .setCancelable(false)
            .show()
    }

    private fun limpiarCampos() {
        etNombresApellidos.text.clear()
        etEdad.text.clear()
        etPeso.text.clear()
        etAltura.text.clear()
        etPresionArterial.text.clear()
        etComentario.text.clear()
    }
}