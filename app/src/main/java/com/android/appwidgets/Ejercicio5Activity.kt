package com.android.appwidgets

import android.os.Bundle
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.radiobutton.MaterialRadioButton

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 5 – RadioButton (Selección Única)
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * RadioButton representa una selección EXCLUSIVA dentro de un grupo.
 * La exclusividad NO la da el RadioButton solo — la da el RadioGroup.
 *
 * RadioGroup es el contenedor que:
 *   a) Agrupa los RadioButtons relacionados.
 *   b) Garantiza que solo UNO puede estar marcado a la vez.
 *   c) Expone `checkedRadioButtonId` para saber cuál está seleccionado.
 *
 * Diferencia clave con CheckBox (Ejercicio 4):
 *   CheckBox  → selección MÚLTIPLE e independiente
 *   RadioButton en RadioGroup → selección ÚNICA y exclusiva
 *
 * Flujo:
 *   1. El usuario selecciona un RadioButton dentro del RadioGroup.
 *   2. RadioGroup desmarca automáticamente el anterior.
 *   3. Al pulsar el botón, leemos `checkedRadioButtonId`.
 *   4. Si es -1, no hay nada seleccionado → pedimos que elija.
 *   5. Si es un ID válido, obtenemos la vista y leemos su texto.
 *
 * COMPONENTES CLAVE
 * ─────────────────
 * • RadioGroup           → gestor de exclusividad
 * • MaterialRadioButton (×3) → opciones de género
 * • MaterialButton       → confirmar selección
 * • TextView             → muestra resultado
 */
class Ejercicio5Activity : AppCompatActivity() {

    private lateinit var rgGenero: RadioGroup
    private lateinit var btnConfirmarGenero: MaterialButton
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio5)

        rgGenero           = findViewById(R.id.rgGenero)
        btnConfirmarGenero = findViewById(R.id.btnConfirmarGenero)
        tvResultado        = findViewById(R.id.tvResultado)

        btnConfirmarGenero.setOnClickListener {
            mostrarGeneroSeleccionado()
        }
    }

    /**
     * Lee el RadioButton seleccionado desde el RadioGroup.
     *
     * checkedRadioButtonId devuelve:
     *   - El ID (Int) del RadioButton marcado, si hay uno.
     *   - -1 si ninguno está marcado (estado inicial o después de clearCheck()).
     */
    private fun mostrarGeneroSeleccionado() {
        val idSeleccionado = rgGenero.checkedRadioButtonId

        // Validar que el usuario haya elegido una opción
        if (idSeleccionado == -1) {
            tvResultado.text = "Por favor selecciona una opción."
            return
        }

        // Obtener la referencia al RadioButton seleccionado
        // y leer su texto
        val radioButton = findViewById<MaterialRadioButton>(idSeleccionado)
        val genero = radioButton.text.toString()

        tvResultado.text = "Género seleccionado: $genero"
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: RadioButtons sin RadioGroup (no hay exclusividad)
    //  ───────────────────────────────────────────────────────────
    //  <!-- En el XML, si pones RadioButtons sin RadioGroup: -->
    //  <RadioButton android:id="@+id/rbMasculino" ... />
    //  <RadioButton android:id="@+id/rbFemenino" ... />
    //
    //  // En Kotlin, ambos pueden estar marcados al mismo tiempo ❌
    //  // El usuario puede seleccionar "Masculino" Y "Femenino" simultáneamente.
    //  // La exclusividad es responsabilidad del RadioGroup, no del RadioButton.
    //
    //  ERROR 2: No validar cuando checkedRadioButtonId es -1
    //  ───────────────────────────────────────────────────────
    //  val idSeleccionado = rgGenero.checkedRadioButtonId
    //  val radioButton = findViewById<MaterialRadioButton>(idSeleccionado)
    //  // ❌ Si idSeleccionado == -1, findViewById devuelve null
    //  // y radioButton.text lanza NullPointerException en Java
    //  // o necesita null-safe en Kotlin (findViewById<T>? devuelve nullable)
    //
    //  ERROR 3: Leer isChecked individualmente sin RadioGroup
    //  ───────────────────────────────────────────────────────
    //  val rbMasculino = findViewById<MaterialRadioButton>(R.id.rbMasculino)
    //  val rbFemenino  = findViewById<MaterialRadioButton>(R.id.rbFemenino)
    //
    //  btnConfirmarGenero.setOnClickListener {
    //      when {
    //          rbMasculino.isChecked  -> tvResultado.text = "Masculino"
    //          rbFemenino.isChecked   -> tvResultado.text = "Femenino"
    //          // ❌ else -> no manejado, sin RadioGroup pueden estar AMBOS marcados
    //      }
    //  }
    //
    //  Aunque funciona si usas RadioGroup en XML (la exclusividad la gestiona el grupo),
    //  usar checkedRadioButtonId es más limpio y escalable que revisar isChecked uno por uno.
    //
    //  ERROR 4: Usar setOnCheckedChangeListener en el RadioGroup de forma incorrecta
    //  ──────────────────────────────────────────────────────────────────────────────
    //  rgGenero.setOnCheckedChangeListener { group, checkedId ->
    //      val rb = group.findViewById<MaterialRadioButton>(checkedId)
    //      // ❌ rb puede ser null si checkedId == -1 (cuando se llama clearCheck())
    //      tvResultado.text = rb.text.toString()  // NullPointerException potencial
    //  }
    //
    //  Solución: usar rb?.text ?: "" o verificar checkedId != -1 antes.


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. SEMÁNTICA DE DATOS: ENUM EN VEZ DE STRING
    //     Leer el texto del RadioButton como String es frágil (depende del
    //     idioma, de si hay typos, etc.). Mejor mapear el ID al tipo:
    //       val genero = when (idSeleccionado) {
    //           R.id.rbMasculino       -> Genero.MASCULINO
    //           R.id.rbFemenino        -> Genero.FEMENINO
    //           R.id.rbPrefieroNoDecir -> Genero.NO_ESPECIFICADO
    //           else -> null
    //       }
    //     enum class Genero { MASCULINO, FEMENINO, NO_ESPECIFICADO }
    //
    //  2. ESTADO EN ROTACIÓN
    //     RadioGroup sí guarda el estado seleccionado automáticamente
    //     (gracias a los IDs únicos en el XML). Sin embargo, en arquitecturas
    //     más complejas (ViewModel + LiveData), el estado debería vivir
    //     fuera de la View.
    //
    //  3. FEEDBACK EN TIEMPO REAL
    //     Si quieres reaccionar inmediatamente al cambio:
    //       rgGenero.setOnCheckedChangeListener { _, checkedId ->
    //           if (checkedId != -1) {
    //               val rb = findViewById<MaterialRadioButton>(checkedId)
    //               tvResultado.text = "Seleccionado: ${rb?.text}"
    //           }
    //       }
    //
    //  4. ACCESIBILIDAD
    //     RadioGroup ya actúa como grupo accesible. Agrega una etiqueta
    //     al grupo con android:contentDescription="Selector de género"
    //     para que TalkBack lo anuncie correctamente.
    //
    //  5. DISEÑO INCLUSIVO
    //     Considera siempre incluir una opción "Prefiero no decirlo" o
    //     un campo de texto libre para géneros no listados, como buena práctica
    //     de diseño inclusivo.
}
