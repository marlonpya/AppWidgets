package com.android.appwidgets

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import android.widget.TextView

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 3 – Validación Básica
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * La validación garantiza que los datos sean correctos antes de procesarlos.
 * En Android hay dos niveles de validación:
 *   a) Nivel XML: inputType, maxLength → evitan entrada inválida en origen.
 *   b) Nivel Kotlin: validamos en el listener antes de usar los datos.
 *
 * TextInputLayout.setError(msg) muestra un texto rojo bajo el campo
 * con un ícono de advertencia. Para limpiar: setError(null).
 *
 * Técnica: "retorno temprano" (early return) — si la validación falla,
 * salimos de la función inmediatamente con `return`. Esto evita los
 * if/else anidados que hacen el código difícil de leer.
 *
 * COMPONENTES CLAVE
 * ─────────────────
 * • TextInputLayout  → muestra el error con setError()
 * • TextInputEditText (×2) → campos nombre y edad
 * • MaterialButton   → dispara la validación
 * • TextView         → muestra el resultado si la validación pasa
 */
class Ejercicio3Activity : AppCompatActivity() {

    private lateinit var tilNombre: TextInputLayout
    private lateinit var etNombre: TextInputEditText
    private lateinit var tilEdad: TextInputLayout
    private lateinit var etEdad: TextInputEditText
    private lateinit var btnValidar: MaterialButton
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio3)

        tilNombre   = findViewById(R.id.tilNombre)
        etNombre    = findViewById(R.id.etNombre)
        tilEdad     = findViewById(R.id.tilEdad)
        etEdad      = findViewById(R.id.etEdad)
        btnValidar  = findViewById(R.id.btnValidar)
        tvResultado = findViewById(R.id.tvResultado)

        // Limpiar error cuando el usuario empieza a escribir de nuevo
        etNombre.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) tilNombre.error = null
        }
        etEdad.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) tilEdad.error = null
        }

        btnValidar.setOnClickListener {
            validarFormulario()
        }
    }

    /**
     * Valida los campos usando retorno temprano (early return).
     *
     * Cada validación:
     *   1. Comprueba la condición de error.
     *   2. Si falla, asigna el error al TextInputLayout y retorna.
     *   3. Solo llega al final si TODAS las validaciones pasaron.
     */
    private fun validarFormulario() {
        // Leer valores una sola vez
        val nombre = etNombre.text.toString().trim()
        val edadStr = etEdad.text.toString().trim()

        // ── Validación 1: nombre no vacío ─────────────────────────────────────
        if (nombre.isEmpty()) {
            tilNombre.error = "El nombre no puede estar vacío"
            etNombre.requestFocus()  // llevar foco al campo con error
            tvResultado.text = ""
            return  // salida temprana: no continúa si falla esta validación
        }

        // ── Validación 2: edad presente ───────────────────────────────────────
        if (edadStr.isEmpty()) {
            tilEdad.error = "Ingresa tu edad"
            etEdad.requestFocus()
            tvResultado.text = ""
            return
        }

        // ── Validación 3: edad es un número válido ────────────────────────────
        // toIntOrNull() devuelve null si la conversión falla (evita excepción)
        val edad = edadStr.toIntOrNull()
        if (edad == null) {
            tilEdad.error = "La edad debe ser un número"
            etEdad.requestFocus()
            tvResultado.text = ""
            return
        }

        // ── Validación 4: edad > 0 ────────────────────────────────────────────
        if (edad <= 0) {
            tilEdad.error = "La edad debe ser mayor a 0"
            etEdad.requestFocus()
            tvResultado.text = ""
            return
        }

        // ── Validación 5: edad razonable (negocio) ────────────────────────────
        if (edad > 120) {
            tilEdad.error = "La edad no puede superar 120 años"
            etEdad.requestFocus()
            tvResultado.text = ""
            return
        }

        // ── Todas las validaciones pasaron ────────────────────────────────────
        tilNombre.error = null
        tilEdad.error = null
        tvResultado.text = "✓ Datos válidos:\nNombre: $nombre\nEdad: $edad años"
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: Poner el error en el EditText en vez del TextInputLayout
    //  ──────────────────────────────────────────────────────────────────
    //  etNombre.error = "El nombre no puede estar vacío"  // ❌
    //
    //  Por qué es incorrecto: EditText tiene su propio mecanismo de error
    //  (popup naranja con icono). Cuando usas TextInputLayout, el error
    //  DEBE ir en el Layout. Si lo pones en el EditText, verás dos errores
    //  superpuestos o ninguno con los estilos correctos.
    //
    //  ERROR 2: if/else anidados en lugar de retorno temprano
    //  ───────────────────────────────────────────────────────
    //  if (nombre.isEmpty()) {
    //      tilNombre.error = "..."
    //  } else {
    //      if (edadStr.isEmpty()) {
    //          tilEdad.error = "..."
    //      } else {
    //          val edad = edadStr.toInt()  // ← puede lanzar NumberFormatException
    //          if (edad <= 0) {
    //              tilEdad.error = "..."
    //          } else {
    //              // lógica real aquí, enterrada en 3 niveles de indentación
    //          }
    //      }
    //  }
    //
    //  Por qué es malo: "Pyramid of doom" → difícil de leer, mantener y testear.
    //  Con retorno temprano, la lógica exitosa queda sin indentación.
    //
    //  ERROR 3: Usar toInt() en vez de toIntOrNull()
    //  ─────────────────────────────────────────────
    //  val edad = edadStr.toInt()  // ❌ lanza NumberFormatException si no es número
    //
    //  Aunque inputType="number" limita el teclado, el usuario podría pegar
    //  texto no numérico. toIntOrNull() devuelve null de forma segura.
    //
    //  ERROR 4: No limpiar el error al validar de nuevo
    //  ─────────────────────────────────────────────────
    //  Si el usuario corrige el nombre pero la edad sigue mal, el error
    //  del nombre persiste visualmente. Siempre limpiar errores antes de
    //  re-validar o en el listener de foco.


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. VALIDACIÓN EN TIEMPO REAL vs AL ENVIAR
    //     Actualmente validamos solo al pulsar el botón. La UX mejora
    //     si validamos también cuando el usuario pierde el foco del campo:
    //       etNombre.setOnFocusChangeListener { _, hasFocus ->
    //           if (!hasFocus) validarNombre()
    //       }
    //
    //  2. REGLAS DE NEGOCIO EN CAPA SEPARADA
    //     La función validarFormulario() mezcla validación con actualización
    //     de UI. En Clean Architecture, las reglas irían en un UseCase:
    //       class ValidarPersonaUseCase {
    //           fun ejecutar(nombre: String, edad: Int): Result<Persona>
    //       }
    //     Y la Activity solo manejaría el resultado (éxito/error).
    //
    //  3. FEEDBACK POSITIVO
    //     TextInputLayout también soporta helperText para orientar al usuario
    //     antes de que cometa el error:
    //       app:helperText="Mínimo 2 caracteres"
    //
    //  4. ACCESIBILIDAD Y FOCO
    //     requestFocus() es correcto para llevar al usuario al campo con error,
    //     pero también considera mostrar un snackbar general resumiendo los errores
    //     para usuarios con lectores de pantalla.
    //
    //  5. EVOLUCIÓN A MVVM
    //     ViewModel devuelve un sealed class ValidationResult:
    //       sealed class ValidationResult {
    //           object Success : ValidationResult()
    //           data class Error(val field: Field, val message: String) : ValidationResult()
    //       }
    //     La Activity solo hace UI según el resultado, sin conocer las reglas.
}
