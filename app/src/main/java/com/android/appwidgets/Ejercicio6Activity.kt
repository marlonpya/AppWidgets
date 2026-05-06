package com.android.appwidgets

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputLayout

/**
 * ═══════════════════════════════════════════════════════════
 *  EJERCICIO 6 – Dropdown moderno (reemplaza al Spinner)
 * ═══════════════════════════════════════════════════════════
 *
 * 📘 EXPLICACIÓN
 * ──────────────
 * El Spinner clásico de Android está desactualizado visualmente y no sigue
 * Material Design 3. La alternativa moderna es:
 *   TextInputLayout (ExposedDropdownMenu) + MaterialAutoCompleteTextView
 *
 * Funcionamiento:
 *   1. Creamos un ArrayAdapter con la lista de opciones.
 *   2. Lo asignamos al MaterialAutoCompleteTextView.
 *   3. El usuario toca el campo → aparece el dropdown automáticamente.
 *   4. Al seleccionar, el texto del campo se actualiza y se dispara
 *      el listener onItemClickListener.
 *
 * CLAVE TÉCNICA: inputType="" en el XML
 *   Sin este atributo, el campo se comporta como un AutoComplete normal
 *   (el usuario puede escribir texto libre). Con inputType="" bloqueamos
 *   el teclado para que solo funcione como selector.
 *
 * COMPONENTES CLAVE
 * ─────────────────
 * • TextInputLayout (ExposedDropdownMenu) → contenedor con ícono de flecha
 * • MaterialAutoCompleteTextView           → el campo que abre el dropdown
 * • ArrayAdapter<String>                  → provee los datos al dropdown
 * • TextView                              → muestra el país seleccionado
 */
class Ejercicio6Activity : AppCompatActivity() {

    private lateinit var tilPais: TextInputLayout
    private lateinit var actvPais: MaterialAutoCompleteTextView
    private lateinit var tvResultado: TextView

    // Lista de opciones para el dropdown
    private val paises = listOf(
        "Argentina", "Bolivia", "Chile", "Colombia", "Ecuador",
        "España", "México", "Paraguay", "Perú", "Uruguay", "Venezuela"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio6)

        tilPais     = findViewById(R.id.tilPais)
        actvPais    = findViewById(R.id.actvPais)
        tvResultado = findViewById(R.id.tvResultado)

        configurarDropdown()
    }

    private fun configurarDropdown() {
        // ── 1. Crear el ArrayAdapter ──────────────────────────────────────────
        // ArrayAdapter conecta una lista de Strings con un View que los muestra.
        // simple_dropdown_item_1line: layout predefinido de Android para items de dropdown.
        // this: contexto necesario para inflar el layout del item.
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            paises
        )

        // ── 2. Asignar el adapter ─────────────────────────────────────────────
        // setAdapter notifica al AutoCompleteTextView de dónde obtener los items.
        actvPais.setAdapter(adapter)

        // ── 3. Listener de selección ──────────────────────────────────────────
        // onItemClickListener se dispara cuando el usuario toca un item del dropdown.
        // parent: el AdapterView (el dropdown en sí)
        // position: índice del item seleccionado (0 = primero)
        // id: row id (en listas simples es igual a position)
        actvPais.setOnItemClickListener { parent, _, position, _ ->
            val paisSeleccionado = parent.getItemAtPosition(position).toString()
            tvResultado.text = "País seleccionado: $paisSeleccionado"
        }
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  ❌ CÓDIGO INCORRECTO – Errores comunes de principiantes
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  ERROR 1: Usar Spinner clásico en lugar de MaterialAutoCompleteTextView
    //  ────────────────────────────────────────────────────────────────────────
    //  <!-- En XML -->
    //  <Spinner android:id="@+id/spinner" ... />
    //
    //  // En Kotlin
    //  val spinner = findViewById<Spinner>(R.id.spinner)
    //  val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, paises)
    //  adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
    //  spinner.adapter = adapter
    //
    //  Por qué es incorrecto para MD3: el Spinner no sigue Material Design 3.
    //  No tiene el hint flotante, no se integra con TextInputLayout, su aspecto
    //  visual es anticuado y no soporta dark mode de forma nativa.
    //
    //  ERROR 2: No bloquear la entrada de texto (inputType no vacío)
    //  ──────────────────────────────────────────────────────────────
    //  <!-- Si NO pones android:inputType="" en el XML -->
    //  <MaterialAutoCompleteTextView ... />
    //
    //  El usuario puede escribir cualquier cosa ("España123") que no está
    //  en la lista. Para un Spinner de selección pura, el campo NO debe
    //  aceptar texto libre. Siempre agrega android:inputType="".
    //
    //  ERROR 3: Leer actvPais.text en lugar de usar el listener
    //  ──────────────────────────────────────────────────────────
    //  btnConfirmar.setOnClickListener {
    //      val pais = actvPais.text.toString()  // ❌ puede ser cualquier string
    //      // El usuario pudo haber borrado el texto manualmente
    //      // o escribir algo que no está en la lista
    //  }
    //
    //  Mejor usar onItemClickListener que se dispara SOLO cuando el usuario
    //  selecciona un item válido de la lista.
    //
    //  ERROR 4: Olvidar el estilo ExposedDropdownMenu en TextInputLayout
    //  ──────────────────────────────────────────────────────────────────
    //  <TextInputLayout
    //      style="@style/Widget.Material3.TextInputLayout.OutlinedBox"  // ❌
    //      ...>
    //
    //  Sin el estilo ExposedDropdownMenu, el ícono de flecha (▼) no aparece
    //  y el campo se ve como un campo de texto normal, no como un selector.
    //  El estilo correcto es Widget.Material3.TextInputLayout.OutlinedBox.ExposedDropdownMenu


    // ═══════════════════════════════════════════════════════════════════════
    //  🧠 QUÉ MEJORAR
    // ═══════════════════════════════════════════════════════════════════════
    //
    //  1. DATOS DINÁMICOS DESDE API O BASE DE DATOS
    //     La lista `paises` está hardcodeada. En una app real, vendría de:
    //     - Una API REST (Retrofit + coroutines)
    //     - Room (base de datos local)
    //     - Un ViewModel que expone la lista como LiveData<List<String>>
    //
    //  2. OBJETOS COMPLEJOS EN EL DROPDOWN
    //     ArrayAdapter<String> solo muestra texto. Para mostrar objetos:
    //       data class Pais(val id: Int, val nombre: String, val codigo: String)
    //     Necesitarías un adapter personalizado que extienda BaseAdapter
    //     o usar un RecyclerView con BottomSheet.
    //
    //  3. VALIDACIÓN: ¿EL USUARIO SELECCIONÓ ALGO?
    //     Al tener inputType="", actvPais.text siempre es "" si no seleccionó.
    //     Agregar validación antes de continuar:
    //       if (actvPais.text.isNullOrEmpty()) {
    //           tilPais.error = "Selecciona un país"
    //           return
    //       }
    //
    //  4. BÚSQUEDA FILTRADA
    //     Si NO bloqueas el inputType, el AutoCompleteTextView filtra la lista
    //     mientras escribes. Útil para listas largas (países del mundo, ciudades).
    //     La búsqueda es automática con el adapter asignado.
    //
    //  5. ACCESIBILIDAD
    //     El hint en TextInputLayout ya provee label accesible.
    //     Asegúrate de que el dropdown sea accesible con TalkBack probando
    //     la navegación con gestos de accesibilidad.
}
