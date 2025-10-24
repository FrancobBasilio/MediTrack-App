package com.tuusuario.meditrack

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.tuusuario.meditrack.data.dao.PersonaDAO
import com.tuusuario.meditrack.model.Persona

class DetalleControlActivity : AppCompatActivity() {

    private lateinit var tvFechaRegistro: TextView
    private lateinit var tvHoraRegistro: TextView
    private lateinit var tvNombrePaciente: TextView
    private lateinit var tvEdad: TextView
    private lateinit var tvPeso: TextView
    private lateinit var tvAltura: TextView
    private lateinit var tvPresionArterial: TextView
    private lateinit var tvComentarios: TextView
    private lateinit var tvIMC: TextView
    private lateinit var tvClasificacionIMC: TextView
    private lateinit var btnEliminar: Button
    private lateinit var btnVolver: Button

    private lateinit var personaDAO: PersonaDAO
    private var personaId: Int = 0
    private var persona: Persona? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_control)

        personaDAO = PersonaDAO(this)
        personaId = intent.getIntExtra("PERSONA_ID", 0)

        inicializarVistas()
        cargarDatos()
        configurarListeners()
    }

    private fun inicializarVistas() {
        tvFechaRegistro = findViewById(R.id.tvFechaRegistro)
        tvHoraRegistro = findViewById(R.id.tvHoraRegistro)
        tvNombrePaciente = findViewById(R.id.tvNombrePaciente)
        tvEdad = findViewById(R.id.tvEdad)
        tvPeso = findViewById(R.id.tvPeso)
        tvAltura = findViewById(R.id.tvAltura)
        tvPresionArterial = findViewById(R.id.tvPresionArterial)
        tvComentarios = findViewById(R.id.tvComentarios)
        tvIMC = findViewById(R.id.tvIMC)
        tvClasificacionIMC = findViewById(R.id.tvClasificacionIMC)
        btnEliminar = findViewById(R.id.btnEliminar)
        btnVolver = findViewById(R.id.btnVolver)
    }

    @SuppressLint("SetTextI18n", "DefaultLocale")
    private fun cargarDatos() {
        persona = personaDAO.obtenerPorId(personaId)

        persona?.let {
            tvFechaRegistro.text = "Fecha: ${it.fechaRegistro}"
            tvHoraRegistro.text = "Hora: ${it.horaRegistro}"
            tvNombrePaciente.text = "Paciente: ${it.nombresApellidos}"
            tvEdad.text = "Edad: ${it.edad} años"
            tvPeso.text = "Peso: ${it.peso} kg"
            tvAltura.text = "Altura: ${it.altura} m"
            tvPresionArterial.text = "Presión Arterial: ${it.presionArterial}"
            tvComentarios.text = "Comentarios: ${it.comentario}"

            val imcCalculado = it.calcularIMC()
            tvIMC.text = "IMC: ${String.format("%.2f", imcCalculado)}"
            tvClasificacionIMC.text = "Clasificación: ${it.obtenerClasificacionIMC()}"
        } ?: run {
            Toast.makeText(this, "Error al cargar los datos", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun configurarListeners() {
        btnEliminar.setOnClickListener {
            mostrarDialogoConfirmacion()
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }

    private fun mostrarDialogoConfirmacion() {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Registro")
            .setMessage("Los datos se eliminaran permanentemente")
            .setPositiveButton("Eliminar") { dialog, _ ->
                eliminarRegistro()
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun eliminarRegistro() {
        val resultado = personaDAO.eliminar(personaId)

        if (resultado > 0) {
            Toast.makeText(this, "Registro eliminado correctamente", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Error al eliminar el registro", Toast.LENGTH_SHORT).show()
        }
    }
}