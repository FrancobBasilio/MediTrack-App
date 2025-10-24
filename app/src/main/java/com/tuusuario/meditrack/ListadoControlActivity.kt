package com.tuusuario.meditrack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tuusuario.meditrack.adapters.PersonaAdapter
import com.tuusuario.meditrack.data.dao.PersonaDAO

class ListadoControlActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var btnNuevoRegistro: Button
    private lateinit var personaAdapter: PersonaAdapter
    private lateinit var personaDAO: PersonaDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listado_control)

        personaDAO = PersonaDAO(this)

        inicializarVistas()

        configurarRecyclerView()

        configurarListeners()

        cargarDatos()
    }

    override fun onResume() {
        super.onResume()
        cargarDatos()
    }

    private fun inicializarVistas() {
        recyclerView = findViewById(R.id.recyclerViewPersonas)
        btnNuevoRegistro = findViewById(R.id.btnNuevoRegistro)
    }

    private fun configurarRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(this)
        personaAdapter = PersonaAdapter(emptyList()) { persona ->
            val intent = Intent(this, DetalleControlActivity::class.java)
            intent.putExtra("PERSONA_ID", persona.id)
            startActivity(intent)
        }
        recyclerView.adapter = personaAdapter
    }

    private fun configurarListeners() {
        btnNuevoRegistro.setOnClickListener {
            val intent = Intent(this, RegistroControlActivity::class.java)
            startActivity(intent)
        }
    }

    private fun cargarDatos() {
        val listaPersonas = personaDAO.obtenerTodos()
        personaAdapter.actualizarLista(listaPersonas)
    }
}