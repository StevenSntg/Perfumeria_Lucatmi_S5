# ✅ IMPLEMENTACIÓN SEMANA 2 - Resumen

**Proyecto:** Perfumería Lucatmi
**Temas aplicados:** Activity, Ciclo de vida, Referencias (findViewById)
**Fecha:** Octubre 2025

---

## 📱 ACTIVITIES IMPLEMENTADAS

### 1. MainActivity (Splash Screen)
**Ubicación:** [MainActivity.kt](../app/src/main/java/pe/edu/untels/perfumeria_lucatmi/MainActivity.kt)

**Funcionalidades:**
- ✅ Pantalla splash con logo y título
- ✅ Ciclo de vida completo implementado (onCreate, onStart, onResume, onPause, onStop, onDestroy, onRestart)
- ✅ Referencias con findViewById para ImageView y TextViews
- ✅ Navegación automática a LoginActivity después de 3 segundos
- ✅ Uso de Handler y Looper para delay
- ✅ Logs en cada método del ciclo de vida

**Layout:** [activity_main.xml](../app/src/main/res/layout/activity_main.xml)
- Fondo púrpura elegante
- Logo centrado
- Título y subtítulo

---

### 2. LoginActivity
**Ubicación:** [LoginActivity.kt](../app/src/main/java/pe/edu/untels/perfumeria_lucatmi/ui/activities/LoginActivity.kt)

**Funcionalidades:**
- ✅ Ciclo de vida completo con logs
- ✅ Referencias con findViewById para:
  - EditText de email
  - EditText de password
  - Button de login
  - TextView para registro
  - TextView para olvidaste tu contraseña
- ✅ Validaciones de campos:
  - Email vacío
  - Formato de email válido
  - Password vacío
  - Longitud mínima de password (6 caracteres)
- ✅ Navegación a RegisterActivity con Intent
- ✅ Mensajes Toast para feedback al usuario
- ✅ Logs detallados de cada operación

**Layout:** [activity_login.xml](../app/src/main/res/layout/activity_login.xml)
- Diseño profesional con ScrollView
- Logo pequeño en la parte superior
- Campos de entrada con etiquetas
- Botón principal estilizado
- Texto clickeable para registro

---

### 3. RegisterActivity
**Ubicación:** [RegisterActivity.kt](../app/src/main/java/pe/edu/untels/perfumeria_lucatmi/ui/activities/RegisterActivity.kt)

**Funcionalidades:**
- ✅ Ciclo de vida completo con logs
- ✅ Referencias con findViewById para:
  - EditText de nombre
  - EditText de email
  - EditText de teléfono
  - EditText de password
  - EditText de confirmar password
  - Button de registro
  - TextView para volver al login
- ✅ Validaciones completas:
  - Nombre vacío
  - Email vacío y formato válido
  - Password vacío y longitud mínima
  - Confirmación de password (que coincidan)
- ✅ Uso de finish() para volver a LoginActivity
- ✅ Toast para confirmación de registro
- ✅ Logs detallados

**Layout:** [activity_register.xml](../app/src/main/res/layout/activity_register.xml)
- Formulario completo de registro
- 5 campos de entrada
- Diseño scrolleable para pantallas pequeñas
- Botón principal prominente

---

## 🎨 RECURSOS CREADOS

### Colors.xml
**Ubicación:** [colors.xml](../app/src/main/res/values/colors.xml)

Paleta de colores profesional para perfumería:
- **Primary:** Púrpura elegante (#8B5CF6)
- **Secondary:** Rosa vibrante (#EC4899)
- **Accent:** Dorado/Ámbar (#F59E0B)
- **Background:** Gris muy claro (#F9FAFB)
- **Text colors:** Gris oscuro para legibilidad
- **Status colors:** Success, Error, Warning, Info

### Strings.xml
**Ubicación:** [strings.xml](../app/src/main/res/values/strings.xml)

Todos los textos de la aplicación:
- Textos de splash screen
- Textos de login
- Textos de registro
- Mensajes de validación
- Mensajes de éxito/error
- Hints para campos de entrada

### Dimens.xml
**Ubicación:** [dimens.xml](../app/src/main/res/values/dimens.xml)

Dimensiones consistentes:
- Margins y paddings (xs, small, medium, large, xl, xxl)
- Tamaños de texto (xs, small, body, medium, large, title, heading, display)
- Dimensiones de botones e inputs
- Tamaños de iconos
- Elevaciones

---

## 🔧 CONCEPTOS APLICADOS

### 1. ACTIVITY
Cada pantalla es un Activity independiente:
- MainActivity (Splash)
- LoginActivity
- RegisterActivity

Todas declaradas en **AndroidManifest.xml**

### 2. CICLO DE VIDA
Implementado en las 3 Activities:

```kotlin
override fun onCreate(savedInstanceState: Bundle?)
override fun onStart()
override fun onResume()
override fun onPause()
override fun onStop()
override fun onDestroy()
override fun onRestart()
```

Cada método incluye:
- Llamada a super
- Log.d() para observar el ciclo

### 3. REFERENCIAS (findViewById)
Obtención de vistas desde XML:

```kotlin
// Declaración
private lateinit var editTextEmail: EditText

// Inicialización en onCreate()
editTextEmail = findViewById(R.id.editTextEmail)

// Uso
val email = editTextEmail.text.toString()
```

---

## 🚀 NAVEGACIÓN IMPLEMENTADA

```
MainActivity (Splash)
    │
    │ (Automático - 3 segundos)
    │
    ▼
LoginActivity
    │
    ├──> RegisterActivity (click en "Regístrate aquí")
    │         │
    │         └──> Volver a LoginActivity (click en "Inicia sesión aquí")
    │
    └──> (Próxima semana: CatalogActivity)
```

---

## 📊 VALIDACIONES IMPLEMENTADAS

### LoginActivity:
1. Email no vacío
2. Formato de email válido
3. Password no vacío
4. Password mínimo 6 caracteres

### RegisterActivity:
1. Nombre no vacío
2. Email no vacío
3. Formato de email válido
4. Password no vacío
5. Password mínimo 6 caracteres
6. Passwords coinciden

---

## 🎯 CARACTERÍSTICAS PROFESIONALES

✅ **Diseño Moderno:**
- Paleta de colores elegante
- Tipografía profesional
- Espaciado consistente
- Diseño responsive

✅ **UX Optimizada:**
- Feedback inmediato con Toast
- Mensajes de error en campos
- Foco automático en campo con error
- ScrollView para pantallas pequeñas

✅ **Código Limpio:**
- Logs en todo el ciclo de vida
- Validaciones centralizadas
- Constantes bien definidas
- Comentarios descriptivos
- Nombres de variables claros

✅ **Navegación Fluida:**
- Intent para navegación
- finish() para control del back stack
- Transiciones suaves

---

## 📱 CÓMO PROBAR LA APP

1. **Ejecutar la app**
   - Inicia en MainActivity (Splash)
   - Espera 3 segundos automáticamente

2. **LoginActivity**
   - Intenta login sin datos → Ver validaciones
   - Intenta con email inválido → Ver validación de formato
   - Intenta con password corto → Ver validación de longitud
   - Ingresa datos válidos → Ver mensaje de éxito
   - Click en "Regístrate aquí" → Navegar a Register

3. **RegisterActivity**
   - Deja campos vacíos → Ver validaciones
   - Ingresa passwords diferentes → Ver validación
   - Completa correctamente → Ver mensaje de éxito y volver a Login
   - Click en "Inicia sesión aquí" → Volver a Login

4. **Observar Logs (Logcat)**
   - Filtra por "MainActivity", "LoginActivity" o "RegisterActivity"
   - Observa el ciclo de vida completo
   - Ve los logs de validaciones

---

## ✅ CHECKLIST SEMANA 2

- [x] Activity: 3 Activities implementadas
- [x] Ciclo de vida: onCreate, onStart, onResume, onPause, onStop, onDestroy, onRestart
- [x] Referencias: findViewById usado en todas las vistas
- [x] Navegación: Intent entre Activities
- [x] Layouts XML: 3 layouts profesionales diseñados
- [x] Recursos: colors, strings, dimens creados
- [x] AndroidManifest: Activities declaradas correctamente
- [x] Validaciones: Completas en login y registro
- [x] Logs: En cada método del ciclo de vida
- [x] Código profesional: Limpio, comentado y organizado

---

## 🔜 PRÓXIMA SEMANA (Semana 3)

Nuevos temas a implementar:
- RecyclerView para listas de productos
- CardView para diseño de items
- ViewHolder pattern
- Adaptadores personalizados
- Click listeners en items

---

**Fin del resumen - Semana 2**

*Todo el código implementado usa únicamente Activity, Ciclo de vida y Referencias con findViewById*
