package com.tuusuario.meditrack.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AppDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "meditrack.db"
        private const val DATABASE_VERSION = 1
        const val TABLE_CONTROL = "control_medico"
        const val COLUMN_ID = "id"
        const val COLUMN_NOMBRES_APELLIDOS = "nombres_apellidos"
        const val COLUMN_EDAD = "edad"
        const val COLUMN_PESO = "peso"
        const val COLUMN_ALTURA = "altura"
        const val COLUMN_PRESION_ARTERIAL = "presion_arterial"
        const val COLUMN_COMENTARIO = "comentario"
        const val COLUMN_IMC = "imc"
        const val COLUMN_FECHA_REGISTRO = "fecha_registro"
        const val COLUMN_HORA_REGISTRO = "hora_registro"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTableQuery = """
            CREATE TABLE $TABLE_CONTROL (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOMBRES_APELLIDOS TEXT NOT NULL,
                $COLUMN_EDAD INTEGER NOT NULL,
                $COLUMN_PESO REAL NOT NULL,
                $COLUMN_ALTURA REAL NOT NULL,
                $COLUMN_PRESION_ARTERIAL TEXT NOT NULL,
                $COLUMN_COMENTARIO TEXT,
                $COLUMN_IMC REAL,
                $COLUMN_FECHA_REGISTRO TEXT NOT NULL,
                $COLUMN_HORA_REGISTRO TEXT NOT NULL
            )
        """.trimIndent()

        db?.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_CONTROL")
        onCreate(db)
    }
}
