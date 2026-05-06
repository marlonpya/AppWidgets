# AppWidgets – Hands-On Class: Material Design 3 in Android

> A progressive educational project for learning Material Design 3 UI components in Android with Kotlin and XML.

---

## 🧠 Project Overview

**AppWidgets** is a learning repository designed for beginner-to-intermediate Android developers. Through **7 independent and progressive exercises**, students learn how to use Material Design 3 UI components — understanding not just how they work, but **why** they work that way.

Each exercise builds on the previous one, culminating in a complete registration form that integrates all the components covered.

### Who is this for?

- Students with basic Kotlin knowledge who want to start building Android UIs.
- Developers coming from Compose who want to learn XML-based layouts.
- Instructors looking for structured, ready-to-teach material for practical sessions.

### What you will learn

- Connecting views with `findViewById`
- Handling events with `setOnClickListener`
- Using Material Design 3 components correctly
- Validating user input with `TextInputLayout.setError()`
- Reading state from `CheckBox` and `RadioButton`
- Implementing a modern dropdown with `MaterialAutoCompleteTextView`
- Identifying and fixing common Android coding mistakes

---

## 🚀 Technologies Used

| Technology | Version |
|---|---|
| Kotlin | 2.x |
| Android SDK (minSdk) | 24 |
| Android SDK (targetSdk) | 36 |
| Material Design 3 | 1.13.0 |
| AndroidX AppCompat | 1.7.1 |
| ConstraintLayout | 2.2.1 |

> The project uses **XML for layouts** and **Kotlin for logic**, with no Compose or ViewBinding — a deliberate pedagogical choice to keep the focus on foundational concepts.

---

## 📱 Project Structure

The project is divided into **7 progressive exercises**, each in its own Activity:

```
app/src/main/
├── java/com/android/appwidgets/
│   ├── MainActivity.kt          ← Index screen listing all 7 exercises
│   ├── Ejercicio1Activity.kt    ← Display Name
│   ├── Ejercicio2Activity.kt    ← Counter
│   ├── Ejercicio3Activity.kt    ← Basic Validation
│   ├── Ejercicio4Activity.kt    ← CheckBox
│   ├── Ejercicio5Activity.kt    ← RadioButton
│   ├── Ejercicio6Activity.kt    ← Modern Dropdown
│   └── Ejercicio7Activity.kt    ← Complete Form (integrator)
└── res/layout/
    ├── activity_main.xml
    ├── activity_ejercicio1.xml
    ├── ...
    └── activity_ejercicio7.xml
```

### Exercise Summary

| # | Title | Components | Key Concept |
|---|---|---|---|
| 1 | Display Name | `TextInputEditText`, `MaterialButton`, `TextView` | `setOnClickListener`, reading text |
| 2 | Counter | 2× `MaterialButton`, `TextView` | State variables, updating UI |
| 3 | Basic Validation | `TextInputLayout` ×2, `MaterialButton` | `setError()`, early return |
| 4 | CheckBox | 3× `MaterialCheckBox`, `MaterialButton` | `isChecked`, multiple selection |
| 5 | RadioButton | `RadioGroup` + 3× `MaterialRadioButton` | `checkedRadioButtonId`, exclusivity |
| 6 | Modern Dropdown | `MaterialAutoCompleteTextView` | `ArrayAdapter`, replaces `Spinner` |
| 7 | Complete Form | All of the above | Cross-field validation, integration |

---

## 🎓 Teaching Approach

Every exercise follows a consistent instructional structure:

### 1. 📘 Brief Explanation
Context for the component: what it is, when to use it, and what problem it solves.

### 2. 🧱 Annotated XML
The exercise layout with comments explaining key attributes:
```xml
<!-- TextInputLayout: wrapper that provides the floating hint and error messages -->
<com.google.android.material.textfield.TextInputLayout
    android:id="@+id/tilNombre"
    android:hint="Enter your name"
    style="@style/Widget.Material3.TextInputLayout.OutlinedBox">
    ...
</com.google.android.material.textfield.TextInputLayout>
```

### 3. 💻 Clean, Functional Kotlin
Real working code with explanatory comments:
```kotlin
btnGreet.setOnClickListener {
    val name = etName.text.toString().trim()
    if (name.isEmpty()) {
        tilName.error = "Please enter your name"
        return@setOnClickListener
    }
    tvResult.text = "Hello, $name"
}
```

### 4. ❌ Incorrect Code with Explanation
The anti-pattern is shown and explained:
```kotlin
// ❌ ERROR: reading state FROM the UI instead of from a variable
val currentValue = tvCounter.text.toString().toInt()
// The UI is a VIEW, not a source of truth. If the text isn't
// a valid number, this throws NumberFormatException.
```

### 5. ✅ Corrected Code
The right solution, with reasoning behind the fix.

### 6. 🧠 What to Improve Next
Reflection on UX, accessibility, screen rotation, and how the code
evolves toward better architectures (ViewBinding → MVVM → Clean Architecture).

---

## 🧪 How to Run the Project

### Prerequisites
- Android Studio Meerkat (2024.3) or higher
- JDK 11 or higher
- Android Emulator or physical device running Android 7.0+ (API 24+)

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/your-username/AppWidgets.git

# 2. Open in Android Studio
# File → Open → select the AppWidgets folder

# 3. Sync Gradle
# Android Studio does this automatically on open

# 4. Run the app
# Run → Run 'app'  (Shift+F10)
```

Once launched, the index screen lists all 7 exercises. Tap any one to open it.

---

## ⚠️ Best Practices Taught

### Input Validation
Always validate before processing. The error message belongs on the `TextInputLayout`, not the `EditText`:
```kotlin
if (name.isEmpty()) {
    tilName.error = "Name cannot be empty" // ✅ set on the Layout
    return
}
```

### Separating Logic from UI
Business logic lives in its own function, not crammed into `setOnClickListener`:
```kotlin
btnRegister.setOnClickListener { register() } // ✅ the listener delegates
private fun register() { /* logic lives here */ }
```

### State Lives in Variables, Not the UI
```kotlin
private var counter: Int = 0           // ✅ single source of truth
// NOT: val value = tvCounter.text.toString().toInt() ❌
```

### Using the Right Material Components
- `TextInputLayout` + `TextInputEditText` (not a plain `EditText`)
- `MaterialAutoCompleteTextView` with `ExposedDropdownMenu` style (not `Spinner`)
- `MaterialCheckBox` and `MaterialRadioButton` (not the legacy widgets)

### Early Return Pattern
```kotlin
if (name.isEmpty())  { tilName.error = "..."; return }  // ✅
if (age <= 0)        { tilAge.error = "..."; return }   // ✅
// actual logic here — no nesting
```

---

## ❌ Common Mistakes Addressed

| Mistake | Why It Happens | Fix |
|---|---|---|
| Casting to `EditText` instead of `TextInputEditText` | Unfamiliarity with MD3 hierarchy | Always use `TextInputEditText` inside `TextInputLayout` |
| `etField.error` instead of `tilField.error` | Confusing the wrapper with the field | The visual error belongs on `TextInputLayout` |
| Using `String` for a counter | Not thinking about data types | Use `Int`; convert only for display with `.toString()` |
| Reading state from `tvCounter.text` | Treating the UI as the source of truth | Keep state variables in the Activity |
| `RadioButton` without a `RadioGroup` | Not knowing that exclusivity requires the group | Always wrap `RadioButton`s inside a `RadioGroup` |
| Not checking `checkedRadioButtonId == -1` | Assuming there is always a selection | Validate the empty case before accessing the View |
| Using the legacy `Spinner` | Not knowing the MD3 alternative | Use `TextInputLayout` (ExposedDropdown) + `MaterialAutoCompleteTextView` |
| Deeply nested `if/else` in validations | Imperative style without early return | Use early return for flat, readable code |

---

## 🚀 Next Steps

This project intentionally uses the most basic tools. Once these concepts are solid, the natural path forward is:

### 1. ViewBinding
Eliminates all `findViewById` calls with type-safe view access:
```kotlin
// Before (this project)
val btnGreet = findViewById<MaterialButton>(R.id.btnGreet)

// With ViewBinding
binding.btnGreet.setOnClickListener { ... }
```

### 2. MVVM + LiveData
Separates logic from UI using ViewModel and LiveData:
```kotlin
class Exercise1ViewModel : ViewModel() {
    val greeting = MutableLiveData<String>()
    fun greet(name: String) { greeting.value = "Hello, $name" }
}
```

### 3. Clean Architecture + Use Cases
Encapsulates business rules in reusable, testable use cases:
```kotlin
class ValidateNameUseCase {
    operator fun invoke(name: String): Result<String> =
        if (name.isBlank()) Result.failure(Exception("Name is empty"))
        else Result.success(name.trim())
}
```

### 4. Unit Testing
With logic in ViewModels/UseCases, writing unit tests without Android becomes straightforward:
```kotlin
@Test fun `blank name returns failure`() {
    val useCase = ValidateNameUseCase()
    assertThat(useCase("")).isFailure()
}
```

### 5. UX Enhancements with Material Design
- `CircularProgressIndicator` during async operations
- `Snackbar` for non-intrusive feedback
- Animations with `MotionLayout`
- Full dark mode support using color tokens

---

## 👨‍🏫 Educational Use

### Instructor-Led Sessions
Each exercise works well as a 45–60 minute unit:
1. Introduce the component and explain its purpose (10 min)
2. Walk through the XML and Kotlin together (15 min)
3. Identify and fix the included incorrect code example (10 min)
4. Students implement their own variation (20 min)

### Suggested Practice Exercises
- Modify Exercise 2 so the counter has bounds (0 to 10)
- Add an email field to Exercise 3 with format validation
- Add a fourth `CheckBox` to Exercise 4
- Combine Exercises 5 and 6 into a single screen

### Technical Assessments
The `❌ INCORRECT CODE` blocks included in each Activity can serve as
the basis for exams: give students the code with errors and ask them
to identify, explain, and fix each one.

---

## 🤝 Contributing

Contributions are welcome! To add an exercise, improve explanations, or fix a bug:

1. Fork the repository
2. Create a branch: `git checkout -b improvement/exercise-name`
3. Make your changes, following the project's pedagogical style
4. Open a Pull Request describing what you changed and why

---

## 📄 License

MIT — free for educational, personal, and commercial use.

---

*Developed as classroom material for teaching Android development with Material Design 3.*
