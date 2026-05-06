package com.android.appwidgets

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import android.widget.TextView

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 1 – Mostrar Nombre
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * En Android, la UI vive en el XML y la lógica en Kotlin.
 * Para conectarlos usamos findViewById<T>(R.id.xxxx), que
 * devuelve la referencia al View con ese ID.
 *
 * Flujo de este ejercicio:
 *   1. El usuario escribe su nombre en el TextInputEditText.
 *   2. Pulsa el MaterialButton.
 *   3. Leemos el texto con .text.toString().
 *   4. Lo mostramos en el TextView.
 *
 * COMPONENTES CLAVE
 * ─────────────────
 * • TextInputLayout  → el "contenedor" (maneja hint flotante y errores)
 * • TextInputEditText → el campo real donde el usuario escribe
 * • MaterialButton   → botón con estilos MD3
 * • TextView         → muestra texto de solo lectura
 */
class Ejercicio1Activity : AppCompatActivity() {

    // ── Referencias a las vistas ──────────────────────────────────────────────
    // Se declaran como lateinit porque se inicializan en onCreate(), no en la
    // declaración. Kotlin garantiza que estarán listas antes de cualquier uso.
    private lateinit var tilNombre: TextInputLayout
    private lateinit var etNombre: TextInputEditText
    private lateinit var btnSaludar: MaterialButton
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio1)

        // ── 1. Conectar vistas con findViewById ───────────────────────────────
        // findViewById<T> busca el View por su R.id dentro del layout inflado.
        // El tipo genérico <T> determina el casteo; si no coincide, lanza ClassCastException.
        tilNombre   = findViewById(R.id.tilNombre)
        etNombre    = findViewById(R.id.etNombre)
        btnSaludar  = findViewById(R.id.btnSaludar)
        tvResultado = findViewById(R.id.tvResultado)

        // ── 2. Escuchar el clic del botón ─────────────────────────────────────
        btnSaludar.setOnClickListener {
            mostrarSaludo()
        }
    }

    /**
     * Lee el nombre y actualiza el TextView.
     * Extrae la lógica del listener para que sea testeable y legible.
     */
    private fun mostrarSaludo() {
        // .text devuelve un Editable (no un String); .toString() lo convierte.
        // .trim() elimina espacios al inicio y al final.
        val nombre = etNombre.text.toString().trim()

        if (nombre.isEmpty()) {
            // TextInputLayout.setError muestra el mensaje BAJO el campo con color rojo.
            // Para limpiar el error, se llama setError(null).
            tilNombre.error = "Por favor escribe tu nombre"
            tvResultado.text = ""
            return
        }

        // Limpiar error si ya fue corregido
        tilNombre.error = null

        // Actualizar el TextView con el mensaje de saludo
        tvResultado.text = "Hola, $nombre"
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: Castear a EditText en lugar de TextInputEditText
    //  ──────────────────────────────────────────────────────────
    //  val etNombre = findViewById<EditText>(R.id.etNombre)
    //
    //  Por qué falla: TextInputEditText extiende EditText, así que este casteo
    //  compila, PERO pierdes las funcionalidades de MD3 (hint flotante,
    //  estados de error integrados con TextInputLayout). Aunque no da error
    //  en tiempo de ejecución, es semánticamente incorrecto.
    //
    //  ERROR 2: No llamar .toString() sobre .text
    //  ──────────────────────────────────────────
    //  val nombre = etNombre.text   // tipo: Editable, NO String
    //  tvResultado.text = "Hola, $nombre"
    //
    //  Por qué falla: .text en EditText devuelve un Editable. Aunque Kotlin
    //  llama automáticamente toString() en la interpolación de cadenas, la
    //  intención no queda clara y puede causar bugs si usas el valor en
    //  comparaciones directas (nombre == "Juan" daría false).
    //
    //  ERROR 3: Llamar setError en el EditText en lugar de en el Layout
    //  ─────────────────────────────────────────────────────────────────
    //  etNombre.error = "Por favor escribe tu nombre"
    //
    //  Por qué es incorrecto: EditText tiene su propio .error que muestra
    //  un popup naranja. Cuando usas TextInputLayout, el error debe ir
    //  en el Layout (tilNombre.error) para que se muestre correctamente
    //  con los estilos de Material Design 3.
    //
    //  ERROR 4: Lógica dentro del listener sin extraer a función
    //  ──────────────────────────────────────────────────────────
    //  btnSaludar.setOnClickListener {
    //      val nombre = etNombre.text.toString().trim()
    //      if (nombre.isEmpty()) { ... }
    //      tvResultado.text = "Hola, $nombre"
    //      // ... más y más lógica aquí
    //  }
    //
    //  Por qué es malo: mezcla evento de UI con lógica de negocio.
    //  No es testeable unitariamente y dificulta el mantenimiento.


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. PÉRDIDA DE ESTADO EN ROTACIÓN
    //     Si el usuario rota el dispositivo, tvResultado.text se pierde porque
    //     la Activity se destruye y recrea. Solución a corto plazo:
    //       override fun onSaveInstanceState(outState: Bundle) {
    //           super.onSaveInstanceState(outState)
    //           outState.putString("resultado", tvResultado.text.toString())
    //       }
    //     override fun onRestoreInstanceState(savedInstanceState: Bundle) {
    //           super.onRestoreInstanceState(savedInstanceState)
    //           tvResultado.text = savedInstanceState.getString("resultado", "")
    //       }
    //     Solución a largo plazo: ViewModel + LiveData (MVVM).
    //
    //  2. UX: FEEDBACK INMEDIATO vs AL PULSAR
    //     Actualmente el error aparece solo al pulsar el botón. Para una mejor
    //     experiencia, puedes usar TextWatcher para validar mientras escribe:
    //       etNombre.addTextChangedListener { tilNombre.error = null }
    //
    //  3. ACCESIBILIDAD
    //     El hint en TextInputLayout ya actúa como label accesible.
    //     Pero el tvResultado debería tener contentDescription actualizado
    //     para lectores de pantalla (TalkBack).
    //
    //  4. EVOLUCIÓN A VIEWBINDING
    //     Con ViewBinding eliminas todos los findViewById:
    //       private lateinit var binding: ActivityEjercicio1Binding
    //       binding = ActivityEjercicio1Binding.inflate(layoutInflater)
    //       setContentView(binding.root)
    //       binding.btnSaludar.setOnClickListener { ... }
    //
    //  5. EVOLUCIÓN A MVVM
    //     Mover mostrarSaludo() a un ViewModel con LiveData<String>
    //     para separar completamente lógica de UI.
}
