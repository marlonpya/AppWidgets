package com.android.appwidgets

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.radiobutton.MaterialRadioButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 7 – Formulario de Registro Completo (Integrador)
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * Este ejercicio integra TODOS los componentes anteriores en un formulario
 * real de registro. Los principios aplicados son:
 *
 *   1. Un solo punto de entrada de validación (btnRegistrar).
 *   2. Validaciones en orden: de arriba a abajo del formulario.
 *   3. Retorno temprano al primer error encontrado.
 *   4. Estado separado en variables (no leído desde la UI).
 *   5. Resultado mostrado en una Card que empieza oculta (View.GONE).
 *
 * DATOS DEL FORMULARIO
 * ─────────────────────
 * • Nombre     → TextInputLayout + TextInputEditText
 * • Edad       → TextInputLayout + TextInputEditText (number)
 * • Género     → RadioGroup + MaterialRadioButton
 * • País       → TextInputLayout (dropdown) + MaterialAutoCompleteTextView
 * • Intereses  → 3 × MaterialCheckBox (selección opcional)
 *
 * COMPONENTES NUEVOS EN ESTE EJERCICIO
 * ─────────────────────────────────────
 * • MaterialCardView → contenedor con bordes redondeados para el resumen.
 *   Empieza invisible (View.GONE) y se hace visible solo si todo es válido.
 */
class Ejercicio7Activity : AppCompatActivity() {

    // ── Sección: Datos personales ─────────────────────────────────────────────
    private lateinit var tilNombre: TextInputLayout
    private lateinit var etNombre: TextInputEditText
    private lateinit var tilEdad: TextInputLayout
    private lateinit var etEdad: TextInputEditText

    // ── Sección: Género ───────────────────────────────────────────────────────
    private lateinit var rgGenero: RadioGroup

    // ── Sección: País ─────────────────────────────────────────────────────────
    private lateinit var tilPais: TextInputLayout
    private lateinit var actvPais: MaterialAutoCompleteTextView

    // ── Sección: Intereses ────────────────────────────────────────────────────
    private lateinit var cbDeporte: MaterialCheckBox
    private lateinit var cbMusica: MaterialCheckBox
    private lateinit var cbTecnologia: MaterialCheckBox

    // ── Botón y resultado ────────────────────────────────────────────────────
    private lateinit var btnRegistrar: MaterialButton
    private lateinit var cardResumen: MaterialCardView
    private lateinit var tvResumen: TextView

    // Estado del dropdown: país seleccionado (null = ninguno)
    private var paisSeleccionado: String? = null

    private val paises = listOf(
        "Argentina", "Bolivia", "Chile", "Colombia", "Ecuador",
        "España", "México", "Paraguay", "Perú", "Uruguay", "Venezuela"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio7)

        // ── Conectar todas las vistas ─────────────────────────────────────────
        tilNombre    = findViewById(R.id.tilNombre)
        etNombre     = findViewById(R.id.etNombre)
        tilEdad      = findViewById(R.id.tilEdad)
        etEdad       = findViewById(R.id.etEdad)
        rgGenero     = findViewById(R.id.rgGenero)
        tilPais      = findViewById(R.id.tilPais)
        actvPais     = findViewById(R.id.actvPais)
        cbDeporte    = findViewById(R.id.cbDeporte)
        cbMusica     = findViewById(R.id.cbMusica)
        cbTecnologia = findViewById(R.id.cbTecnologia)
        btnRegistrar = findViewById(R.id.btnRegistrar)
        cardResumen  = findViewById(R.id.cardResumen)
        tvResumen    = findViewById(R.id.tvResumen)

        configurarDropdownPaises()
        configurarListeners()
    }

    private fun configurarDropdownPaises() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            paises
        )
        actvPais.setAdapter(adapter)

        actvPais.setOnItemClickListener { parent, _, position, _ ->
            // Guardar en VARIABLE de estado, no depender del texto del campo
            paisSeleccionado = parent.getItemAtPosition(position).toString()
            tilPais.error = null  // limpiar error al seleccionar
        }
    }

    private fun configurarListeners() {
        // Limpiar errores cuando el usuario vuelve a interactuar con el campo
        etNombre.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) tilNombre.error = null
        }
        etEdad.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) tilEdad.error = null
        }

        btnRegistrar.setOnClickListener {
            registrar()
        }
    }

    /**
     * Valida todos los campos y muestra el resumen si todo es correcto.
     *
     * ORDEN DE VALIDACIÓN: de arriba hacia abajo en el formulario.
     * Retorno temprano al primer error — el usuario ve un error a la vez.
     */
    private fun registrar() {
        // Ocultar resultado previo mientras validamos
        cardResumen.visibility = View.GONE

        // ── Validar Nombre ────────────────────────────────────────────────────
        val nombre = etNombre.text.toString().trim()
        if (nombre.isEmpty()) {
            tilNombre.error = "El nombre no puede estar vacío"
            etNombre.requestFocus()
            return
        }
        if (nombre.length < 2) {
            tilNombre.error = "El nombre debe tener al menos 2 caracteres"
            etNombre.requestFocus()
            return
        }
        tilNombre.error = null

        // ── Validar Edad ──────────────────────────────────────────────────────
        val edadStr = etEdad.text.toString().trim()
        if (edadStr.isEmpty()) {
            tilEdad.error = "Ingresa tu edad"
            etEdad.requestFocus()
            return
        }
        val edad = edadStr.toIntOrNull()
        if (edad == null || edad <= 0 || edad > 120) {
            tilEdad.error = "Ingresa una edad válida (1–120)"
            etEdad.requestFocus()
            return
        }
        tilEdad.error = null

        // ── Validar Género ────────────────────────────────────────────────────
        val generoId = rgGenero.checkedRadioButtonId
        if (generoId == -1) {
            tvResumen.text = "Selecciona tu género."
            cardResumen.visibility = View.VISIBLE
            return
        }
        val genero = findViewById<MaterialRadioButton>(generoId).text.toString()

        // ── Validar País ──────────────────────────────────────────────────────
        if (paisSeleccionado == null) {
            tilPais.error = "Selecciona tu país"
            return
        }
        tilPais.error = null

        // ── Leer Intereses (campo opcional — no se valida) ────────────────────
        val intereses = buildList {
            if (cbDeporte.isChecked)    add("Deporte")
            if (cbMusica.isChecked)     add("Música")
            if (cbTecnologia.isChecked) add("Tecnología")
        }
        val interesesTexto = if (intereses.isEmpty()) {
            "Ninguno especificado"
        } else {
            intereses.joinToString(", ")
        }

        // ── Todo válido: mostrar resumen ──────────────────────────────────────
        mostrarResumen(
            nombre   = nombre,
            edad     = edad,
            genero   = genero,
            pais     = paisSeleccionado!!,
            intereses = interesesTexto
        )
    }

    /**
     * Construye el texto del resumen y hace visible la tarjeta.
     *
     * Extrae la construcción del resumen en función propia para que
     * registrar() no sea responsable de formatear el texto.
     */
    private fun mostrarResumen(
        nombre: String,
        edad: Int,
        genero: String,
        pais: String,
        intereses: String
    ) {
        val resumen = buildString {
            appendLine("Nombre:     $nombre")
            appendLine("Edad:       $edad años")
            appendLine("Género:     $genero")
            appendLine("País:       $pais")
            append("Intereses: $intereses")
        }
        tvResumen.text = resumen
        cardResumen.visibility = View.VISIBLE

        // Scroll automático al resumen
        cardResumen.post {
            cardResumen.requestRectangleOnScreen(
                android.graphics.Rect(0, 0, cardResumen.width, cardResumen.height),
                true
            )
        }
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: Toda la lógica dentro del setOnClickListener
    //  ───────────────────────────────────────────────────────
    //  btnRegistrar.setOnClickListener {
    //      val nombre = etNombre.text.toString().trim()
    //      if (nombre.isEmpty()) { tilNombre.error = "..." }
    //      val edadStr = etEdad.text.toString().trim()
    //      if (edadStr.isEmpty()) { tilEdad.error = "..." }
    //      val edad = edadStr.toIntOrNull()
    //      // ... 50 líneas más dentro del mismo lambda
    //      tvResumen.text = "Nombre: $nombre\nEdad: $edad..."
    //  }
    //
    //  Por qué es malo: el listener debería tener UNA responsabilidad:
    //  llamar a registrar(). La validación y el formateo van en funciones
    //  separadas. Los lambdas enormes son una señal de que el código necesita
    //  ser refactorizado.
    //
    //  ERROR 2: Leer el país desde actvPais.text en lugar de la variable
    //  ──────────────────────────────────────────────────────────────────
    //  val pais = actvPais.text.toString()
    //  if (pais.isEmpty()) { ... }
    //
    //  Por qué es frágil: si el usuario borra el texto del campo manualmente
    //  (a pesar del inputType=""), `paisSeleccionado` seguiría siendo null
    //  pero actvPais.text estaría vacío. Usando la variable de estado
    //  tenemos una fuente de verdad única y controlada.
    //
    //  ERROR 3: Duplicar validaciones del Ejercicio 3
    //  ────────────────────────────────────────────────
    //  Copiar y pegar la validación de nombre y edad es tentador.
    //  En Clean Architecture, las reglas de negocio van en UseCases:
    //    class ValidarNombreUseCase { fun execute(nombre: String): String? }
    //  Así tanto E3 como E7 usan el mismo UseCase sin duplicar código.
    //
    //  ERROR 4: No limpiar errores anteriores al re-validar
    //  ────────────────────────────────────────────────────
    //  Si el usuario corrige un campo pero no el siguiente, los errores
    //  del campo ya corregido deben desaparecer. Sin limpiarlos, la UI
    //  es confusa. Por eso llamamos tilNombre.error = null, tilEdad.error = null
    //  cuando la validación de ese campo pasa.
    //
    //  ERROR 5: Usar View.INVISIBLE en lugar de View.GONE
    //  ────────────────────────────────────────────────────
    //  cardResumen.visibility = View.INVISIBLE  // ❌
    //
    //  INVISIBLE: oculta la vista pero mantiene el espacio que ocupa.
    //  GONE: oculta la vista Y colapsa el espacio. Para elementos que
    //  aparecen dinámicamente en un LinearLayout, GONE es lo correcto.


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. ARQUITECTURA: MVVM CON VIEWMODEL
    //     Esta Activity tiene demasiadas responsabilidades (UI + validación
    //     + formateo). La separación ideal con MVVM:
    //
    //     RegistroViewModel:
    //       - registrar(nombre, edad, generoId, pais, intereses): LiveData<RegistroState>
    //       - sealed class RegistroState { Success, Error(fields), Loading }
    //
    //     RegistroActivity (solo UI):
    //       - Observa el LiveData y actualiza la UI según el estado
    //       - No contiene ninguna regla de negocio
    //
    //  2. CLEAN ARCHITECTURE: USECASES
    //     Cada regla de negocio en su propio UseCase:
    //       ValidarNombreUseCase, ValidarEdadUseCase, ValidarRegistroUseCase
    //     Reutilizables en otras partes de la app y fácilmente testeables.
    //
    //  3. DATA CLASS PARA EL MODELO
    //     En lugar de variables sueltas, un modelo de datos:
    //       data class RegistroFormData(
    //           val nombre: String,
    //           val edad: Int,
    //           val genero: Genero,
    //           val pais: String,
    //           val intereses: List<String>
    //       )
    //
    //  4. PERSISTENCIA Y ENVÍO
    //     El formulario completo puede enviarse a:
    //       - API REST con Retrofit + coroutines
    //       - Room (base de datos local)
    //       - Firebase Firestore
    //
    //  5. ESTADOS DE CARGA
    //     Mientras el formulario se "envía" (simula una llamada de red),
    //     deshabilitar el botón y mostrar un CircularProgressIndicator:
    //       btnRegistrar.isEnabled = false
    //       progressBar.visibility = View.VISIBLE
    //
    //  6. VALIDACIÓN EN TIEMPO REAL
    //     Para formularios largos, la UX mejora con validación campo por campo
    //     al salir del foco (onFocusChange), en lugar de esperar al envío.
    //
    //  7. TESTING
    //     Esta Activity tal como está es difícil de testear porque mezcla
    //     UI con lógica. Con MVVM, el ViewModel es testeable sin Android:
    //       @Test fun `nombre vacío devuelve error`() {
    //           val vm = RegistroViewModel()
    //           val result = vm.validarNombre("")
    //           assertThat(result).isInstanceOf(ValidationError::class.java)
    //       }
}
