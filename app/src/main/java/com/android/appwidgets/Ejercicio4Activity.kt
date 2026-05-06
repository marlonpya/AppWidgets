package com.android.appwidgets

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import android.widget.TextView

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 4 – CheckBox (Selección Múltiple)
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * CheckBox permite selección MÚLTIPLE e INDEPENDIENTE.
 * Cada caja es un estado booleano: marcada (true) o desmarcada (false).
 * Son INDEPENDIENTES entre sí — marcar uno NO desmarca los otros.
 * (Contraste con RadioButton del Ejercicio 5, donde solo uno puede estar activo).
 *
 * Propiedad clave: `isChecked: Boolean`
 *   - true  → el usuario marcó esa opción
 *   - false → no marcada
 *
 * Flujo:
 *   1. El usuario marca/desmarca los CheckBox.
 *   2. Al pulsar el botón, leemos `isChecked` de cada uno.
 *   3. Construimos una lista de los seleccionados.
 *   4. La mostramos en el TextView.
 *
 * COMPONENTES CLAVE
 * ─────────────────
 * • MaterialCheckBox (×3) → Deporte, Música, Tecnología
 * • MaterialButton        → dispara la lectura de selección
 * • TextView              → muestra resultado
 */
class Ejercicio4Activity : AppCompatActivity() {

    private lateinit var cbDeporte: MaterialCheckBox
    private lateinit var cbMusica: MaterialCheckBox
    private lateinit var cbTecnologia: MaterialCheckBox
    private lateinit var btnMostrarIntereses: MaterialButton
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio4)

        cbDeporte           = findViewById(R.id.cbDeporte)
        cbMusica            = findViewById(R.id.cbMusica)
        cbTecnologia        = findViewById(R.id.cbTecnologia)
        btnMostrarIntereses = findViewById(R.id.btnMostrarIntereses)
        tvResultado         = findViewById(R.id.tvResultado)

        btnMostrarIntereses.setOnClickListener {
            mostrarIntereses()
        }
    }

    /**
     * Lee el estado `isChecked` de cada CheckBox y construye
     * una lista legible con los intereses seleccionados.
     *
     * Usamos buildList {} de Kotlin para construir la lista
     * de forma declarativa y legible.
     */
    private fun mostrarIntereses() {
        // Recolectar solo los seleccionados
        val seleccionados = buildList {
            if (cbDeporte.isChecked)    add("Deporte")
            if (cbMusica.isChecked)     add("Música")
            if (cbTecnologia.isChecked) add("Tecnología")
        }

        // Manejar el caso de "ninguno seleccionado"
        tvResultado.text = if (seleccionados.isEmpty()) {
            "No seleccionaste ningún interés."
        } else {
            "Tus intereses:\n• ${seleccionados.joinToString("\n• ")}"
        }
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: Usar .text en lugar de .isChecked
    //  ──────────────────────────────────────────
    //  if (cbDeporte.text == "Deporte") { ... }  // ❌
    //
    //  Por qué es incorrecto: .text es la ETIQUETA del checkbox, no su estado.
    //  La etiqueta siempre dice "Deporte" sin importar si está marcado o no.
    //  Para saber si está marcado, la propiedad correcta es .isChecked (Boolean).
    //
    //  ERROR 2: No manejar el caso de "ninguno seleccionado"
    //  ──────────────────────────────────────────────────────
    //  val seleccionados = mutableListOf<String>()
    //  if (cbDeporte.isChecked) seleccionados.add("Deporte")
    //  if (cbMusica.isChecked) seleccionados.add("Música")
    //  if (cbTecnologia.isChecked) seleccionados.add("Tecnología")
    //  tvResultado.text = "Tus intereses: ${seleccionados.joinToString(", ")}"
    //  // ❌ Si la lista está vacía, muestra "Tus intereses: " — confuso para el usuario
    //
    //  Siempre validar el caso vacío y dar feedback claro.
    //
    //  ERROR 3: Construir el mensaje con concatenación manual
    //  ────────────────────────────────────────────────────────
    //  var resultado = ""
    //  if (cbDeporte.isChecked) resultado += "Deporte, "
    //  if (cbMusica.isChecked) resultado += "Música, "
    //  if (cbTecnologia.isChecked) resultado += "Tecnología, "
    //  tvResultado.text = resultado  // ❌ termina con coma: "Deporte, Música, "
    //
    //  Usando una lista + joinToString() se evitan comas finales y el código
    //  es más limpio y fácil de extender.
    //
    //  ERROR 4: setOnCheckedChangeListener mal usado para leer en el botón
    //  ────────────────────────────────────────────────────────────────────
    //  cbDeporte.setOnCheckedChangeListener { _, isChecked ->
    //      // Reaccionar CADA VEZ que cambia es válido para feedback inmediato,
    //      // pero si solo necesitas saber el estado AL PULSAR el botón,
    //      // simplemente lee .isChecked en el listener del botón.
    //  }


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. ESCALABILIDAD: LISTA DINÁMICA DE CHECKBOXES
    //     Con 3 opciones hardcodeadas el código es manejable.
    //     Con 10+ opciones, deberías usar un RecyclerView con un adapter
    //     que maneje una lista de modelos tipo:
    //       data class Interes(val nombre: String, var seleccionado: Boolean)
    //
    //  2. ESTADO EN ROTACIÓN
    //     MaterialCheckBox sí guarda su estado automáticamente si tiene un ID
    //     único (android:id). Pero si usas CheckBoxes dinámicos (RecyclerView),
    //     debes gestionar el estado manualmente con ViewModel.
    //
    //  3. FEEDBACK INMEDIATO
    //     En lugar de esperar al botón, puedes actualizar el TextView cada
    //     vez que el usuario marca/desmarca:
    //       cbDeporte.setOnCheckedChangeListener { _, _ -> mostrarIntereses() }
    //       cbMusica.setOnCheckedChangeListener { _, _ -> mostrarIntereses() }
    //       cbTecnologia.setOnCheckedChangeListener { _, _ -> mostrarIntereses() }
    //
    //  4. "SELECCIONAR TODO" / INDETERMINATE STATE
    //     MaterialCheckBox soporta un tercer estado: indeterminado (útil para
    //     "seleccionar todo" que está parcialmente marcado):
    //       cbTodos.isIndeterminate = true
    //
    //  5. ACCESIBILIDAD
    //     Los CheckBoxes con texto ya son accesibles. Si usas íconos en vez
    //     de texto, agrega contentDescription a cada uno.
}
