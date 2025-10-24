package com.tuusuario.meditrack.model

data class Persona(
    var id: Int = 0,
    var nombresApellidos: String = "",
    var edad: Int = 0,
    var peso: Double = 0.0,
    var altura: Double = 0.0,
    var presionArterial: String = "",
    var comentario: String = "",
    var imc: Double = 0.0,
    var fechaRegistro: String = "",
    var horaRegistro: String = ""
) {

    fun calcularIMC(): Double {
        return if (altura > 0) {
            peso / (altura * altura)
        } else {
            0.0
        }
    }


    fun obtenerClasificacionIMC(): String {
        val imcCalculado = calcularIMC()

        return when {
            imcCalculado < 18.5 -> "Bajo peso"
            imcCalculado >= 18.5 && imcCalculado < 25.0 -> "Peso normal"
            imcCalculado >= 25.0 && imcCalculado < 30.0 -> "Sobrepeso"
            imcCalculado >= 30.0 -> "Obesidad"
            else -> "No disponible"
        }
    }
}
