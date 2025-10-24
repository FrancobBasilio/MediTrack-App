package com.tuusuario.meditrack.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tuusuario.meditrack.R
import com.tuusuario.meditrack.model.Persona

class PersonaAdapter(
    private var listaPersonas: List<Persona>,
    private val onItemClick: (Persona) -> Unit
) : RecyclerView.Adapter<PersonaAdapter.PersonaViewHolder>() {

    class PersonaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFechaRegistro: TextView = itemView.findViewById(R.id.tvFechaRegistro)
        val tvHoraRegistro: TextView = itemView.findViewById(R.id.tvHoraRegistro)
        val tvNombrePaciente: TextView = itemView.findViewById(R.id.tvNombrePaciente)
        val tvEdad: TextView = itemView.findViewById(R.id.tvEdad)
        val tvAltura: TextView = itemView.findViewById(R.id.tvAltura)
        val tvPresionArterial: TextView = itemView.findViewById(R.id.tvPresionArterial)
        val tvComentarios: TextView = itemView.findViewById(R.id.tvComentarios)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_persona, parent, false)
        return PersonaViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: PersonaViewHolder, position: Int) {
        val persona = listaPersonas[position]

        holder.tvFechaRegistro.text = "Fecha: ${persona.fechaRegistro}"
        holder.tvHoraRegistro.text = "Hora: ${persona.horaRegistro}"
        holder.tvNombrePaciente.text = "Paciente: ${persona.nombresApellidos}"
        holder.tvEdad.text = "Edad: ${persona.edad} años"
        holder.tvAltura.text = "Altura: ${persona.altura} m"
        holder.tvPresionArterial.text = "Presión: ${persona.presionArterial}"
        holder.tvComentarios.text = "Comentarios: ${persona.comentario}"

        holder.itemView.setOnClickListener {
            onItemClick(persona)
        }
    }

    override fun getItemCount(): Int = listaPersonas.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarLista(nuevaLista: List<Persona>) {
        listaPersonas = nuevaLista
        notifyDataSetChanged()
    }
}