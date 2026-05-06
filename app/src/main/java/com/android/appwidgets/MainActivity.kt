package com.android.appwidgets

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

/**
 * Pantalla de índice de la clase.
 * Cada botón lanza la Activity correspondiente a un ejercicio.
 *
 * Patrón: Intent explícito para navegar entre Activities del mismo paquete.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cada botón lanza la Activity del ejercicio correspondiente
        findViewById<MaterialButton>(R.id.btnEjercicio1).setOnClickListener {
            startActivity(Intent(this, Ejercicio1Activity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnEjercicio2).setOnClickListener {
            startActivity(Intent(this, Ejercicio2Activity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnEjercicio3).setOnClickListener {
            startActivity(Intent(this, Ejercicio3Activity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnEjercicio4).setOnClickListener {
            startActivity(Intent(this, Ejercicio4Activity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnEjercicio5).setOnClickListener {
            startActivity(Intent(this, Ejercicio5Activity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnEjercicio6).setOnClickListener {
            startActivity(Intent(this, Ejercicio6Activity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnEjercicio7).setOnClickListener {
            startActivity(Intent(this, Ejercicio7Activity::class.java))
        }
    }
}
