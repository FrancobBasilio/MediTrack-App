package com.tuusuario.meditrack.data.dao


import android.content.ContentValues
import android.content.Context
import com.tuusuario.meditrack.data.AppDatabaseHelper
import com.tuusuario.meditrack.model.Persona

class PersonaDAO(context: Context) {

    private val dbHelper = AppDatabaseHelper(context)


    fun insertar(persona: Persona): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(AppDatabaseHelper.COLUMN_NOMBRES_APELLIDOS, persona.nombresApellidos)
            put(AppDatabaseHelper.COLUMN_EDAD, persona.edad)
            put(AppDatabaseHelper.COLUMN_PESO, persona.peso)
            put(AppDatabaseHelper.COLUMN_ALTURA, persona.altura)
            put(AppDatabaseHelper.COLUMN_PRESION_ARTERIAL, persona.presionArterial)
            put(AppDatabaseHelper.COLUMN_COMENTARIO, persona.comentario)
            put(AppDatabaseHelper.COLUMN_IMC, persona.calcularIMC())
            put(AppDatabaseHelper.COLUMN_FECHA_REGISTRO, persona.fechaRegistro)
            put(AppDatabaseHelper.COLUMN_HORA_REGISTRO, persona.horaRegistro)
        }

        val id = db.insert(AppDatabaseHelper.TABLE_CONTROL, null, values)
        db.close()
        return id
    }

    fun obtenerTodos(): List<Persona> {
        val listaPersonas = mutableListOf<Persona>()
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            AppDatabaseHelper.TABLE_CONTROL,
            null,
            null,
            null,
            null,
            null,
            "${AppDatabaseHelper.COLUMN_ID} DESC"
        )

        if (cursor.moveToFirst()) {
            do {
                val persona = Persona(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_ID)),
                    nombresApellidos = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_NOMBRES_APELLIDOS)),
                    edad = cursor.getInt(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_EDAD)),
                    peso = cursor.getDouble(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_PESO)),
                    altura = cursor.getDouble(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_ALTURA)),
                    presionArterial = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_PRESION_ARTERIAL)),
                    comentario = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_COMENTARIO)),
                    imc = cursor.getDouble(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_IMC)),
                    fechaRegistro = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_FECHA_REGISTRO)),
                    horaRegistro = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_HORA_REGISTRO))
                )
                listaPersonas.add(persona)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return listaPersonas
    }

    fun obtenerPorId(id: Int): Persona? {
        val db = dbHelper.readableDatabase
        var persona: Persona? = null

        val cursor = db.query(
            AppDatabaseHelper.TABLE_CONTROL,
            null,
            "${AppDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )

        if (cursor.moveToFirst()) {
            persona = Persona(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_ID)),
                nombresApellidos = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_NOMBRES_APELLIDOS)),
                edad = cursor.getInt(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_EDAD)),
                peso = cursor.getDouble(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_PESO)),
                altura = cursor.getDouble(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_ALTURA)),
                presionArterial = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_PRESION_ARTERIAL)),
                comentario = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_COMENTARIO)),
                imc = cursor.getDouble(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_IMC)),
                fechaRegistro = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_FECHA_REGISTRO)),
                horaRegistro = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COLUMN_HORA_REGISTRO))
            )
        }

        cursor.close()
        db.close()
        return persona
    }

    fun eliminar(id: Int): Int {
        val db = dbHelper.writableDatabase
        val filasEliminadas = db.delete(
            AppDatabaseHelper.TABLE_CONTROL,
            "${AppDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(id.toString())
        )
        db.close()
        return filasEliminadas
    }
}