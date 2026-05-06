# AppWidgets – Clase Práctica: Material Design 3 en Android

> Proyecto educativo progresivo para aprender los componentes de Material Design 3 en Android con Kotlin y XML.

---

## 🧠 Descripción del proyecto

**AppWidgets** es un repositorio de aprendizaje diseñado para estudiantes de desarrollo Android en nivel inicial-intermedio. A través de **7 ejercicios independientes y progresivos**, el alumno aprende a usar los componentes de la interfaz de usuario de Material Design 3, entendiendo no solo cómo funcionan, sino **por qué** se usan de esa manera.

Cada ejercicio construye sobre el anterior, culminando en un formulario de registro completo que integra todos los componentes vistos.

### ¿A quién está dirigido?

- Estudiantes que conocen Kotlin básico y quieren comenzar con UI en Android.
- Desarrolladores que vienen de Compose y quieren aprender XML.
- Docentes que buscan material estructurado para sus clases prácticas.

### ¿Qué aprenderás?

- Conectar vistas con `findViewById`
- Manejar eventos con `setOnClickListener`
- Usar correctamente los componentes de Material Design 3
- Validar entradas del usuario con `TextInputLayout.setError()`
- Leer estado de `CheckBox` y `RadioButton`
- Implementar un dropdown moderno con `MaterialAutoCompleteTextView`
- Identificar y corregir errores comunes en código Android

---

## 🚀 Tecnologías utilizadas

| Tecnología | Versión |
|---|---|
| Kotlin | 2.x |
| Android SDK (minSdk) | 24 |
| Android SDK (targetSdk) | 36 |
| Material Design 3 | 1.13.0 |
| AndroidX AppCompat | 1.7.1 |
| ConstraintLayout | 2.2.1 |

> El proyecto usa **XML para layouts** y **Kotlin para lógica**, sin Compose ni ViewBinding — decisión pedagógica para enfocar al estudiante en los conceptos base.

---

## 📱 Estructura del proyecto

El proyecto está dividido en **7 ejercicios progresivos**, cada uno en su propia Activity:

```
app/src/main/
├── java/com/android/appwidgets/
│   ├── MainActivity.kt          ← Pantalla índice con los 7 ejercicios
│   ├── Ejercicio1Activity.kt    ← Mostrar nombre
│   ├── Ejercicio2Activity.kt    ← Contador
│   ├── Ejercicio3Activity.kt    ← Validación básica
│   ├── Ejercicio4Activity.kt    ← CheckBox
│   ├── Ejercicio5Activity.kt    ← RadioButton
│   ├── Ejercicio6Activity.kt    ← Dropdown moderno
│   └── Ejercicio7Activity.kt    ← Formulario completo (integrador)
└── res/layout/
    ├── activity_main.xml
    ├── activity_ejercicio1.xml
    ├── ...
    └── activity_ejercicio7.xml
```

### Resumen de ejercicios

| # | Título | Componentes | Concepto clave |
|---|---|---|---|
| 1 | Mostrar nombre | `TextInputEditText`, `MaterialButton`, `TextView` | `setOnClickListener`, leer texto |
| 2 | Contador | 2× `MaterialButton`, `TextView` | Estado en variables, actualizar UI |
| 3 | Validación básica | `TextInputLayout` ×2, `MaterialButton` | `setError()`, retorno temprano |
| 4 | CheckBox | 3× `MaterialCheckBox`, `MaterialButton` | `isChecked`, selección múltiple |
| 5 | RadioButton | `RadioGroup` + 3× `MaterialRadioButton` | `checkedRadioButtonId`, exclusividad |
| 6 | Dropdown moderno | `MaterialAutoCompleteTextView` | `ArrayAdapter`, reemplaza a `Spinner` |
| 7 | Formulario completo | Todos los anteriores | Validaciones cruzadas, integración |

---

## 🎓 Enfoque pedagógico

Cada ejercicio sigue una estructura didáctica consistente:

### 1. 📘 Explicación breve
Contexto del componente, para qué sirve y cuándo usarlo.

### 2. 🧱 XML anotado
El layout del ejercicio con comentarios que explican cada atributo importante:
```xml
<!-- TextInputLayout: contenedor que provee el hint flotante y los mensajes de error -->
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/tilNombre"
    android:hint="Escribe tu nombre"
    style="@style/Widget.Material3.TextInputLayout.OutlinedBox">
    ...
</com.google.android.material.textfield.TextInputLayout>
```

### 3. 💻 Kotlin funcional y limpio
Código real, comentado, sin atajos:
```kotlin
btnSaludar.setOnClickListener {
    val nombre = etNombre.text.toString().trim()
    if (nombre.isEmpty()) {
        tilNombre.error = "Por favor escribe tu nombre"
        return@setOnClickListener
    }
    tvResultado.text = "Hola, $nombre"
}
```

### 4. ❌ Código incorrecto con explicación
Se muestra el antipatrón y se explica por qué es un error:
```kotlin
// ❌ ERROR: leer el estado desde la UI en lugar de la variable
val valorActual = tvContador.text.toString().toInt()
// La UI es una VISTA, no una fuente de verdad. Si el texto no es
// un número válido, lanza NumberFormatException.
```

### 5. ✅ Código corregido
La solución correcta, explicando el razonamiento detrás del cambio.

### 6. 🧠 Qué mejorar
Reflexión sobre UX, accesibilidad, rotación de pantalla y cómo el código
evoluciona hacia arquitecturas más robustas (ViewBinding → MVVM → Clean Architecture).

---

## 🧪 Cómo ejecutar el proyecto

### Requisitos previos
- Android Studio Meerkat (2024.3) o superior
- JDK 11 o superior
- Emulador Android o dispositivo físico con Android 7.0+ (API 24+)

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/tu-usuario/AppWidgets.git

# 2. Abrir en Android Studio
# File → Open → seleccionar la carpeta AppWidgets

# 3. Sincronizar Gradle
# Android Studio lo hará automáticamente al abrir

# 4. Ejecutar
# Run → Run 'app' (Shift+F10)
```

Al iniciar la app verás la pantalla índice con los 7 ejercicios. Toca cualquiera para abrirlo.

---

## ⚠️ Buenas prácticas enseñadas

### Validación de entradas
Siempre validar antes de procesar. El error va en el `TextInputLayout`, no en el `EditText`:
```kotlin
if (nombre.isEmpty()) {
    tilNombre.error = "El nombre no puede estar vacío" // ✅ en el Layout
    return
}
```

### Separación de lógica
La lógica de negocio va en funciones propias, no dentro del `setOnClickListener`:
```kotlin
btnRegistrar.setOnClickListener { registrar() } // ✅ el listener delega
private fun registrar() { /* aquí va la lógica */ }
```

### Estado en variables, no en la UI
```kotlin
private var contador: Int = 0       // ✅ fuente de verdad
// NO: val valor = tvContador.text.toString().toInt() ❌
```

### Uso correcto de Material Components
- `TextInputLayout` + `TextInputEditText` (no solo `EditText`)
- `MaterialAutoCompleteTextView` con estilo `ExposedDropdownMenu` (no `Spinner`)
- `MaterialCheckBox` y `MaterialRadioButton` (no los views clásicos)

### Retorno temprano (early return)
```kotlin
if (nombre.isEmpty()) { tilNombre.error = "..."; return } // ✅
if (edad <= 0) { tilEdad.error = "..."; return }          // ✅
// lógica real aquí, sin anidación
```

---

## ❌ Errores comunes que se abordan

| Error | Por qué ocurre | Solución |
|---|---|---|
| Castear a `EditText` en lugar de `TextInputEditText` | Desconocer la jerarquía de MD3 | Usar siempre `TextInputEditText` dentro de `TextInputLayout` |
| `etCampo.error` en lugar de `tilCampo.error` | Confundir el contenedor con el campo | El error visual va en `TextInputLayout` |
| Usar `String` para el contador | No pensar en el tipo de dato | Usar `Int`; convertir solo al mostrar con `.toString()` |
| Leer estado desde `tvContador.text` | La UI como fuente de verdad | Mantener variables de estado en la Activity |
| `RadioButton` sin `RadioGroup` | Desconocer que la exclusividad la da el grupo | Siempre envolver en `RadioGroup` |
| No verificar `checkedRadioButtonId == -1` | Asumir que siempre hay selección | Validar el caso vacío antes de acceder al View |
| `Spinner` clásico | No conocer la alternativa MD3 | Usar `TextInputLayout` (ExposedDropdown) + `MaterialAutoCompleteTextView` |
| `if/else` anidados en validaciones | Estilo imperativo sin retorno temprano | Early return para código plano y legible |

---

## 🚀 Próximos pasos

Este proyecto usa las herramientas más básicas a propósito. Una vez dominados estos conceptos, el camino natural de evolución es:

### 1. ViewBinding
Elimina todos los `findViewById` con acceso seguro a vistas:
```kotlin
// Antes (este proyecto)
val btnSaludar = findViewById<MaterialButton>(R.id.btnSaludar)

// Con ViewBinding
binding.btnSaludar.setOnClickListener { ... }
```

### 2. MVVM + LiveData
Separar la lógica de la UI usando ViewModel y LiveData:
```kotlin
class Ejercicio1ViewModel : ViewModel() {
    val saludo = MutableLiveData<String>()
    fun saludar(nombre: String) { saludo.value = "Hola, $nombre" }
}
```

### 3. Clean Architecture + UseCases
Encapsular reglas de negocio en casos de uso reutilizables y testeables:
```kotlin
class ValidarNombreUseCase {
    operator fun invoke(nombre: String): Result<String> =
        if (nombre.isBlank()) Result.failure(Exception("Nombre vacío"))
        else Result.success(nombre.trim())
}
```

### 4. Testing
Con la lógica en ViewModels/UseCases, escribir tests unitarios sin Android:
```kotlin
@Test fun `nombre vacío devuelve error`() {
    val useCase = ValidarNombreUseCase()
    assertThat(useCase("")).isFailure()
}
```

### 5. Mejoras de UX con Material Design
- `CircularProgressIndicator` durante operaciones asíncronas
- `Snackbar` para feedback no intrusivo
- Animaciones con `MotionLayout`
- Soporte completo de dark mode con tokens de color

---

## 👨‍🏫 Uso educativo

### Clases guiadas
Cada ejercicio puede usarse como una unidad de 45-60 minutos:
1. El docente explica el componente y su propósito (10 min)
2. Se analiza el XML y el Kotlin juntos (15 min)
3. Se identifica y corrige el código incorrecto incluido (10 min)
4. Los estudiantes implementan una variación propia (20 min)

### Ejercicios prácticos sugeridos
- Modificar el Ejercicio 2 para que el contador tenga un límite (0 a 10)
- Agregar un campo de email al Ejercicio 3 con validación de formato
- Crear un cuarto CheckBox dinámicamente en el Ejercicio 4
- Combinar los Ejercicios 5 y 6 en una sola pantalla

### Evaluaciones técnicas
Los bloques `❌ CÓDIGO INCORRECTO` incluidos en cada Activity pueden usarse
como base para exámenes prácticos: entregar el código con errores y pedir
al estudiante que los identifique, explique y corrija.

---

## 🤝 Contribuciones

¡Las contribuciones son bienvenidas! Si quieres agregar un ejercicio, mejorar
las explicaciones o corregir algún error:

1. Haz un fork del repositorio
2. Crea una rama: `git checkout -b mejora/nombre-ejercicio`
3. Realiza tus cambios siguiendo el estilo pedagógico del proyecto
4. Abre un Pull Request describiendo qué mejora y por qué

---

## 📄 Licencia

MIT — libre para uso educativo, personal y comercial.

---

*Proyecto desarrollado como material de clase para la enseñanza de Android con Material Design 3.*
