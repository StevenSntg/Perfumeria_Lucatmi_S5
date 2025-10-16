# 📱 SEMANA 2 - Arquitectura y Activities

**Proyecto:** Perfumería Lucatmi - E-commerce Android
**Tecnologías:** Kotlin + XML
**Fecha:** Octubre 2025
**Alumno:** [Tu Nombre]

---

## 📋 CONTENIDOS DE LA SEMANA 2

### Contenido Conceptual:
- Arquitectura para aplicaciones móviles

### Contenido Procedimental:
- Activity
- Ciclo de vida de un Activity
- Referencias en Android

---

## 🏗️ ARQUITECTURA DE LA APLICACIÓN

### Patrón Arquitectónico: MVVM (Model-View-ViewModel)

Para "Perfumería Lucatmi", implementamos el patrón **MVVM** recomendado por Google para aplicaciones Android modernas.

#### ¿Por qué MVVM?

**Ventajas principales:**
1. **Separación de responsabilidades** - Cada componente tiene una función específica
2. **Facilita el testing** - Podemos probar la lógica sin depender de la UI
3. **Mantenibilidad** - Código más organizado y fácil de mantener
4. **Lifecycle-aware** - Integración perfecta con el ciclo de vida de Android
5. **Escalabilidad** - Fácil agregar nuevas funcionalidades

---

### Componentes de MVVM

```
┌─────────────────────────────────────────────────────────────┐
│                         USUARIO                              │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Interacción
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    VIEW (Activity + XML)                     │
│  - Muestra datos al usuario                                  │
│  - Captura eventos (clicks, input)                           │
│  - Observa cambios en el ViewModel                           │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Comunica eventos
                         │ Observa LiveData
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                      VIEWMODEL                               │
│  - Lógica de presentación                                    │
│  - LiveData para datos observables                           │
│  - Sobrevive a cambios de configuración                      │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Solicita/actualiza datos
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    MODEL (Repository)                        │
│  - Lógica de negocio                                         │
│  - Gestiona fuentes de datos                                 │
│  - Valida datos                                              │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    DATA SOURCES                              │
│  - Base de datos local (Room)                                │
│  - SharedPreferences                                         │
│  - API remota (futuro)                                       │
└─────────────────────────────────────────────────────────────┘
```

---

## 📱 ACTIVITY EN ANDROID

### ¿Qué es un Activity?

Un **Activity** representa una pantalla única con una interfaz de usuario. Es uno de los componentes fundamentales de Android.

**Características:**
- Cada Activity es independiente
- Puede iniciar otras Activities
- Tiene su propio ciclo de vida
- Se declara en el AndroidManifest.xml
- Interactúa con el usuario a través de Views

### Activities en Perfumería Lucatmi

| Activity | Propósito | Archivo Kotlin | Archivo XML |
|----------|-----------|----------------|-------------|
| **MainActivity** | Pantalla splash/bienvenida | MainActivity.kt | activity_main.xml |
| **LoginActivity** | Inicio de sesión | LoginActivity.kt | activity_login.xml |
| **RegisterActivity** | Registro de usuario | RegisterActivity.kt | activity_register.xml |
| **CatalogActivity** | Catálogo de productos | CatalogActivity.kt | activity_catalog.xml |

---

## 🔄 CICLO DE VIDA DE UN ACTIVITY

### Estados del Activity Lifecycle

```
┌─────────────────────────────────────────────────────────────┐
│                      APP LAUNCHED                            │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
                   ┌──────────┐
                   │onCreate()│ ← Activity creado
                   └─────┬────┘
                         │
                         ▼
                   ┌──────────┐
                   │onStart() │ ← Activity visible
                   └─────┬────┘
                         │
                         ▼
                   ┌──────────┐
                   │onResume()│ ← Activity en primer plano
                   └─────┬────┘   (usuario puede interactuar)
                         │
        ┌────────────────┴────────────────┐
        │                                  │
        │ Usuario usa la app               │
        │                                  │
        └────────────────┬────────────────┘
                         │
         ┌───────────────┼───────────────┐
         │               │               │
         │ App          │ Otra app      │ Usuario
         │ en bg        │ cubre app     │ sale
         │               │               │
         ▼               ▼               ▼
   ┌──────────┐    ┌──────────┐   ┌──────────┐
   │onPause() │    │onPause() │   │onPause() │
   └─────┬────┘    └─────┬────┘   └─────┬────┘
         │               │               │
         │               ▼               ▼
         │         ┌──────────┐    ┌──────────┐
         │         │onStop()  │    │onStop()  │
         │         └─────┬────┘    └─────┬────┘
         │               │               │
         │               │               ▼
         │               │         ┌──────────┐
         │               │         │onDestroy()│
         │               │         └──────────┘
         │               │               │
         │               ▼               ▼
         │         ┌──────────┐    [TERMINADO]
         │         │onRestart()│
         │         └─────┬────┘
         │               │
         └───────────────┴───────────┐
                         │           │
                         ▼           │
                   ┌──────────┐      │
                   │onStart() │◄─────┘
                   └──────────┘
```

### Descripción de cada método

| Método | ¿Cuándo se llama? | Uso típico |
|--------|-------------------|------------|
| **onCreate()** | Activity se crea por primera vez | Inicializar variables, setContentView(), obtener referencias |
| **onStart()** | Activity se vuelve visible | Iniciar animaciones, registrar listeners |
| **onResume()** | Activity en primer plano, usuario puede interactuar | Reanudar animaciones, reproducir videos |
| **onPause()** | Sistema va a iniciar otro Activity | Pausar animaciones, guardar datos temporales |
| **onStop()** | Activity ya no es visible | Liberar recursos pesados |
| **onRestart()** | Activity se reinicia después de onStop() | Refrescar UI, recargar datos |
| **onDestroy()** | Activity se destruye | Liberar todos los recursos |

---

## 🔗 REFERENCIAS EN ANDROID

### ¿Qué son las referencias?

Las **referencias** son la forma de acceder a los elementos de la UI definidos en XML desde el código Kotlin.

### Métodos para obtener referencias

#### 1️⃣ **findViewById()** - Método tradicional

```kotlin
// Obtener referencia a un TextView
val textView: TextView = findViewById(R.id.textView)
textView.text = "Hola Mundo"
```

**Ventajas:**
- No requiere dependencias adicionales
- Funciona en todas las versiones de Android

**Desventajas:**
- Requiere casteo de tipos
- Propenso a errores (NullPointerException)
- Código más verboso

---

#### 2️⃣ **View Binding** - Método moderno (recomendado)

```kotlin
class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Acceso directo y seguro
        binding.buttonLogin.setOnClickListener {
            val email = binding.editTextEmail.text.toString()
            val password = binding.editTextPassword.text.toString()
            // ...
        }
    }
}
```

**Ventajas:**
- ✅ **Type-safe** - Tipado seguro, no requiere casting
- ✅ **Null-safe** - No genera NullPointerException
- ✅ **Más conciso** - Menos código
- ✅ **Autocompletado** - IDE sugiere nombres de vistas

**Desventajas:**
- Requiere habilitar View Binding en Gradle

---

### Comparación: findViewById vs View Binding

| Aspecto | findViewById | View Binding |
|---------|-------------|--------------|
| **Seguridad de tipos** | ❌ No | ✅ Sí |
| **Seguridad de nulls** | ❌ No | ✅ Sí |
| **Configuración** | ✅ Ninguna | ⚠️ Habilitar en Gradle |
| **Rendimiento** | ⚠️ Búsqueda en runtime | ✅ Compilación |
| **Código** | ❌ Verboso | ✅ Conciso |
| **Recomendación Google** | ❌ Legacy | ✅ Actual |

---

## 🎨 IMPLEMENTACIÓN EN PERFUMERÍA LUCATMI

### Actividades implementadas en Semana 2

#### 1. **MainActivity** (Splash Screen)
- Pantalla inicial con logo
- Transición automática a LoginActivity
- Implementación completa del ciclo de vida
- Uso de Handler para delay

#### 2. **LoginActivity**
- Formulario de inicio de sesión
- Validación de campos
- Referencias usando findViewById
- Navegación a RegisterActivity o CatalogActivity

#### 3. **RegisterActivity**
- Formulario de registro
- Validación completa de datos
- Manejo del ciclo de vida
- Guardado de datos en SharedPreferences

---

## 📊 FLUJO DE NAVEGACIÓN

```
┌─────────────────┐
│  MainActivity   │ (Splash - 2 segundos)
│   (Splash)      │
└────────┬────────┘
         │
         │ Automático
         │
         ▼
┌─────────────────┐
│ LoginActivity   │
│                 │
└────┬───────┬────┘
     │       │
     │       │ Nuevo usuario
     │       │
     │       ▼
     │  ┌─────────────────┐
     │  │RegisterActivity │
     │  │                 │
     │  └────────┬────────┘
     │           │
     │           │ Registro exitoso
     │           │
     │◄──────────┘
     │
     │ Login exitoso
     │
     ▼
┌─────────────────┐
│CatalogActivity  │
│   (Próxima      │
│    semana)      │
└─────────────────┘
```

---

## 📝 CONCEPTOS CLAVE APLICADOS

### 1. **Ciclo de vida observado en:**

```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    // Inicialización de la Activity
    Log.d("MainActivity", "onCreate llamado")
}

override fun onStart() {
    super.onStart()
    Log.d("MainActivity", "onStart llamado")
}

override fun onResume() {
    super.onResume()
    Log.d("MainActivity", "onResume llamado")
}

override fun onPause() {
    super.onPause()
    Log.d("MainActivity", "onPause llamado")
}
```

### 2. **Referencias con findViewById:**

```kotlin
val emailEditText: EditText = findViewById(R.id.editTextEmail)
val passwordEditText: EditText = findViewById(R.id.editTextPassword)
val loginButton: Button = findViewById(R.id.buttonLogin)
```

### 3. **Navegación entre Activities:**

```kotlin
// Intent explícito para navegar
val intent = Intent(this, LoginActivity::class.java)
startActivity(intent)
finish() // Opcional: cerrar la Activity actual
```

---

## ✅ CONCLUSIONES DE LA SEMANA 2

### Conceptos implementados:

1. ✅ **Arquitectura MVVM** - Patrón establecido para el proyecto
2. ✅ **Activity** - Implementación de 3 Activities funcionales
3. ✅ **Ciclo de vida** - Manejo completo con logs para observación
4. ✅ **Referencias** - Uso de findViewById para acceder a vistas
5. ✅ **Navegación** - Intents para moverse entre pantallas

### Aprendizajes clave:

- **onCreate()** es el lugar para inicializar la Activity
- **findViewById()** permite acceder a elementos del XML
- Los **Intents** permiten navegar entre Activities
- El **ciclo de vida** debe respetarse para evitar memory leaks
- Las **validaciones** mejoran la experiencia del usuario

---

## 🔜 PRÓXIMA SEMANA

**Semana 3:**
- RecyclerView para listas
- CardView para diseño de productos
- Implementación del catálogo
- Navegación con datos (Extras)

---

**Fin de la documentación - Semana 2**

*Proyecto desarrollado como parte del curso de Programación Móvil*
