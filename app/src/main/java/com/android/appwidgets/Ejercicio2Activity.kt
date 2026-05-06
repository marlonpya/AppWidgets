package com.android.appwidgets

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.widget.TextView

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 2 – Contador
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * Este ejercicio enseña el concepto fundamental de "estado de la UI":
 * la pantalla es un REFLEJO de las variables de la Activity.
 *
 * Flujo:
 *   1. La variable `contador` guarda el estado actual (número).
 *   2. Los botones modifican esa variable.
 *   3. Después de cada cambio, actualizamos el TextView → la UI refleja el estado.
 *
 * Regla de oro: NUNCA leas el estado desde la UI (leer el texto del
 * TextView para saber el valor actual). Siempre guarda el estado en
 * variables y la UI solo lo muestra.
 *
 * COMPONENTES CLAVE
 * ─────────────────
 * • MaterialButton (×2) → botones +1 y −1
 * • TextView             → muestra el valor del contador
 */
class Ejercicio2Activity : AppCompatActivity() {

    // ── Estado de la Activity ─────────────────────────────────────────────────
    // Esta variable ES el estado. La UI solo lo refleja.
    // Usar Int, no String, porque necesitamos operar con él numéricamente.
    private var contador: Int = 0

    // ── Referencias a las vistas ──────────────────────────────────────────────
    private lateinit var tvContador: TextView
    private lateinit var btnIncrementar: MaterialButton
    private lateinit var btnDecrementar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio2)

        // Restaurar el estado guardado si la Activity fue recreada (ej. rotación)
        if (savedInstanceState != null) {
            contador = savedInstanceState.getInt(KEY_CONTADOR, 0)
        }

        // ── 1. Conectar vistas ────────────────────────────────────────────────
        tvContador    = findViewById(R.id.tvContador)
        btnIncrementar = findViewById(R.id.btnIncrementar)
        btnDecrementar = findViewById(R.id.btnDecrementar)

        // ── 2. Mostrar valor inicial (o restaurado) ───────────────────────────
        actualizarUI()

        // ── 3. Listeners ──────────────────────────────────────────────────────
        btnIncrementar.setOnClickListener {
            contador++        // modifica el estado
            actualizarUI()    // refleja el nuevo estado en la UI
        }

        btnDecrementar.setOnClickListener {
            contador--        // modifica el estado
            actualizarUI()    // refleja el nuevo estado en la UI
        }
    }

    /**
     * Única función responsable de sincronizar la UI con el estado.
     * Centralizar aquí evita inconsistencias si el contador cambia desde
     * múltiples lugares.
     */
    private fun actualizarUI() {
        tvContador.text = contador.toString()
    }

    // ── Persistencia de estado en rotación ────────────────────────────────────
    // Android destruye y recrea la Activity al rotar. Sin este código,
    // el contador volvería a 0 cada vez.
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CONTADOR, contador)
    }

    companion object {
        private const val KEY_CONTADOR = "key_contador"
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: Guardar el estado en un String en lugar de Int
    //  ────────────────────────────────────────────────────────
    //  private var contador: String = "0"   // ❌
    //
    //  btnIncrementar.setOnClickListener {
    //      val valorActual = contador.toInt()   // conversión manual innecesaria
    //      contador = (valorActual + 1).toString()
    //      tvContador.text = contador
    //  }
    //
    //  Por qué es malo: el estado es NUMÉRICO. Guardarlo como String
    //  obliga a convertir constantemente, es propenso a errores (NumberFormatException
    //  si el String contiene un valor inesperado) y no refleja la intención real.
    //
    //  ERROR 2: Leer el estado DESDE la UI
    //  ────────────────────────────────────
    //  btnIncrementar.setOnClickListener {
    //      val valorActual = tvContador.text.toString().toInt()  // ❌
    //      tvContador.text = (valorActual + 1).toString()
    //  }
    //
    //  Por qué es malo: la UI es una VISTA, no una fuente de verdad.
    //  Si cambias el texto del TextView por otra razón (animación, error),
    //  o si el TextView no se actualizó a tiempo, leerás un valor incorrecto.
    //  Además, si el texto es "" o no es un número, lanza NumberFormatException.
    //
    //  ERROR 3: No actualizar la UI después de cambiar el estado
    //  ──────────────────────────────────────────────────────────
    //  btnIncrementar.setOnClickListener {
    //      contador++
    //      // Olvidaron llamar actualizarUI() → el TextView no cambia
    //  }
    //
    //  Por qué falla: la variable se incrementa en memoria, pero el
    //  TextView no se entera. En Android, la UI NO es reactiva por defecto
    //  (a diferencia de Compose o LiveData). Debes actualizar manualmente.


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. LÍMITES DEL CONTADOR
    //     ¿Puede ser negativo? ¿Tiene un máximo? Agregar límites hace el
    //     componente más real. Ejemplo:
    //       if (contador > 0) { contador--; actualizarUI() }
    //       else { btnDecrementar.isEnabled = false }
    //
    //  2. PERSISTENCIA REAL (más allá de la rotación)
    //     onSaveInstanceState persiste solo mientras el proceso vive.
    //     Si el usuario cierra la app, se pierde. Para persistencia real:
    //     → SharedPreferences (simple) o Room (base de datos).
    //
    //  3. EVOLUCIÓN A VIEWMODEL
    //     La variable `contador` debería vivir en un ViewModel para
    //     sobrevivir rotaciones sin onSaveInstanceState manual:
    //       class ContadorViewModel : ViewModel() {
    //           val contador = MutableLiveData(0)
    //           fun incrementar() { contador.value = (contador.value ?: 0) + 1 }
    //       }
    //     La Activity solo observa el LiveData y actualiza la UI.
    //
    //  4. ACCESIBILIDAD
    //     Agregar contentDescription a los botones:
    //       android:contentDescription="Incrementar contador"
    //     Y al tvContador anunciar el cambio con AccessibilityEvent
    //     para que TalkBack lo lea automáticamente.
    //
    //  5. UX: ANIMACIÓN EN EL NÚMERO
    //     Para dar feedback visual al usuario, animar el cambio de número
    //     con una animación de fade o slide usando ObjectAnimator.
}
