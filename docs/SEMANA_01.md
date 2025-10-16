# 📱 SEMANA 1 - Introducción a las Aplicaciones Móviles

**Proyecto:** Perfumería Lucatmi - E-commerce Android
**Tecnologías:** Kotlin + XML
**Fecha:** Octubre 2025

---

## 📋 TABLA DE CONTENIDOS

1. [Contenido Conceptual](#contenido-conceptual)
2. [Contenido Procedimental](#contenido-procedimental)
3. [Estructura del Proyecto](#estructura-del-proyecto)
4. [Patrón de Diseño](#patrón-de-diseño)
5. [Conclusiones](#conclusiones)

---

## 📚 CONTENIDO CONCEPTUAL

### 1. Introducción a las aplicaciones móviles

#### ¿Qué es una aplicación móvil?

Las aplicaciones móviles son software diseñado específicamente para ejecutarse en dispositivos móviles como smartphones y tablets. Estas aplicaciones aprovechan las capacidades únicas de los dispositivos móviles como la pantalla táctil, GPS, cámara, acelerómetro, entre otros.

#### Tipos de aplicaciones móviles:

| Tipo | Descripción | Ventajas | Desventajas |
|------|-------------|----------|-------------|
| **Nativas** | Desarrolladas específicamente para una plataforma (Android/iOS) | Mayor rendimiento, acceso completo a características del dispositivo | Mayor costo de desarrollo para múltiples plataformas |
| **Híbridas** | Desarrolladas con tecnologías web (HTML, CSS, JS) | Desarrollo multiplataforma, menor costo | Menor rendimiento, limitaciones en funcionalidades nativas |
| **Web Apps** | Aplicaciones web optimizadas para móviles | No requieren instalación, fácil actualización | Requieren conexión a internet, funcionalidad limitada |

#### Nuestra aplicación: Perfumería Lucatmi

**Tipo:** Aplicación nativa Android
**Categoría:** E-commerce / Comercio electrónico
**Objetivo:** Permitir a los usuarios navegar, seleccionar y comprar productos de perfumería de manera sencilla y segura.

**Funcionalidades principales:**
- ✅ **Registro y autenticación de usuarios:** Los clientes podrán crear una cuenta y acceder a ella
- ✅ **Catálogo de productos:** Visualización de perfumes disponibles con imágenes, descripciones y precios
- ✅ **Búsqueda y filtrado:** Facilitar la búsqueda de productos específicos
- ✅ **Carrito de compras:** Agregar, modificar y eliminar productos antes de comprar
- ✅ **Proceso de compra:** Completar pedidos con información de envío y pago
- ✅ **Gestión de perfil:** Ver y editar información personal y historial de pedidos

---

### 2. Instalación de Android Studio

#### Requisitos mínimos del sistema

| Componente | Requisito Mínimo | Recomendado |
|------------|------------------|-------------|
| **Sistema Operativo** | Windows 10 (64-bit), macOS 10.14+, Linux | Windows 11, macOS 12+ |
| **RAM** | 8 GB | 16 GB o más |
| **Espacio en disco** | 8 GB disponibles | 20 GB SSD |
| **Resolución de pantalla** | 1280 x 800 | 1920 x 1080 o superior |
| **Procesador** | Intel i5 o equivalente | Intel i7/i9 o AMD Ryzen 7/9 |

#### Componentes de Android Studio

**Software requerido:**
- ✅ Android Studio (versión Hedgehog o superior)
- ✅ JDK (Java Development Kit) - incluido en Android Studio
- ✅ Android SDK (Software Development Kit)
- ✅ Android SDK Platform-Tools
- ✅ Android Emulator (opcional, para pruebas sin dispositivo físico)

**Configuración del SDK:**
- **Minimum SDK:** API 24 (Android 7.0 Nougat) - Cobertura del 94% de dispositivos
- **Target SDK:** API 34 (Android 14) - Última versión estable
- **Compile SDK:** API 34

---

### 3. Estructura de proyecto Android

#### Elementos fundamentales de un proyecto Android

Un proyecto Android está compuesto por varios archivos y carpetas que organizan el código, recursos y configuraciones:

**Archivos Kotlin (.kt):**
- Contienen la lógica de la aplicación
- Definen el comportamiento de las actividades, fragmentos y clases
- Manejan eventos del usuario y procesamiento de datos

**Archivos XML:**
- **Layouts:** Definen la interfaz visual de las pantallas
- **Drawables:** Recursos gráficos (iconos, formas, gradientes)
- **Values:** Configuraciones de colores, textos, estilos y dimensiones

**AndroidManifest.xml:**
- Archivo de configuración principal
- Declara todas las actividades de la aplicación
- Define permisos necesarios (internet, cámara, ubicación, etc.)
- Establece el punto de entrada de la aplicación

**build.gradle.kts:**
- Gestiona las dependencias del proyecto
- Define versiones de SDK y herramientas
- Configura el proceso de compilación y empaquetado

---

## 🔧 CONTENIDO PROCEDIMENTAL

### 1. Identificación de diferentes tipos de dispositivos de comunicación

Para el desarrollo de "Perfumería Lucatmi", hemos identificado los siguientes dispositivos objetivo:

#### Dispositivos soportados:

| Tipo de Dispositivo | Rango de Pantalla | Características | Prioridad |
|---------------------|-------------------|-----------------|-----------|
| **Smartphones Android** | 5.0" - 6.7" | Pantalla táctil, conexión 4G/5G/WiFi, cámara | 🔴 Alta |
| **Tablets Android** | 7" - 12" | Mayor área de visualización, ideal para catálogos | 🟡 Media |
| **Phablets** | 6.5" - 7" | Híbrido entre smartphone y tablet | 🟡 Media |

#### Orientaciones soportadas:

- **Portrait (Vertical):** Orientación principal, optimizada para navegación de una mano
- **Landscape (Horizontal):** Soportada, ideal para visualización de imágenes de productos

#### Resoluciones de pantalla:

- **HDPI:** 240 dpi (dots per inch)
- **XHDPI:** 320 dpi
- **XXHDPI:** 480 dpi ✅ Objetivo principal
- **XXXHDPI:** 640 dpi

---

### 2. Características determinadas para la instalación de Android Studio

#### Componentes instalados en nuestro entorno:

**SDK Components:**
- ✅ Android SDK Platform 34
- ✅ Android SDK Build-Tools
- ✅ Android Emulator
- ✅ Android SDK Platform-Tools
- ✅ Android SDK Tools
- ✅ Google Play Services (para funcionalidades futuras)

**Plugins y herramientas:**
- ✅ Kotlin Plugin (incluido por defecto)
- ✅ Android Gradle Plugin
- ✅ Layout Inspector (para depuración de interfaces)
- ✅ Logcat (para visualización de logs)

**Configuración del emulador:**
- **Dispositivo virtual:** Pixel 6 Pro
- **API Level:** 34 (Android 14)
- **RAM:** 4 GB
- **Almacenamiento:** 2 GB

#### Configuración inicial del proyecto:

```
Nombre del proyecto: Perfumeria_Lucatmi
Package name: com.lucatmi.perfumeria
Lenguaje: Kotlin
Minimum SDK: API 24 (Android 7.0)
Template: Empty Views Activity
Build configuration: Gradle Kotlin DSL
```

---

### 3. Descripción de los elementos del proyecto Android

#### Jerarquía de carpetas y archivos:

**app/src/main/java/** - Contiene todo el código Kotlin
- Actividades (Activities)
- Modelos de datos (Models)
- Adaptadores (Adapters)
- Utilidades (Utils)

**app/src/main/res/** - Contiene todos los recursos
- **layout/**: Archivos XML de interfaces
- **drawable/**: Imágenes e iconos
- **values/**: Colores, textos, estilos
- **mipmap/**: Iconos de la aplicación

**app/src/main/AndroidManifest.xml** - Manifiesto de la aplicación

**Gradle Scripts** - Configuración de construcción del proyecto

---

## 🏗️ ESTRUCTURA DEL PROYECTO

### Organización de archivos y carpetas

```
Perfumeria_Lucatmi/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/lucatmi/perfumeria/
│   │   │   │   │
│   │   │   │   ├── ui/                          # Capa de Presentación (View)
│   │   │   │   │   ├── activities/              # Actividades
│   │   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   │   ├── LoginActivity.kt
│   │   │   │   │   │   ├── RegisterActivity.kt
│   │   │   │   │   │   ├── CatalogActivity.kt
│   │   │   │   │   │   ├── ProductDetailActivity.kt
│   │   │   │   │   │   ├── CartActivity.kt
│   │   │   │   │   │   ├── CheckoutActivity.kt
│   │   │   │   │   │   └── ProfileActivity.kt
│   │   │   │   │   │
│   │   │   │   │   └── adapters/                # Adaptadores RecyclerView
│   │   │   │   │       ├── ProductAdapter.kt
│   │   │   │   │       ├── CartAdapter.kt
│   │   │   │   │       └── OrderAdapter.kt
│   │   │   │   │
│   │   │   │   ├── viewmodel/                   # Capa de ViewModel
│   │   │   │   │   ├── LoginViewModel.kt
│   │   │   │   │   ├── CatalogViewModel.kt
│   │   │   │   │   ├── ProductViewModel.kt
│   │   │   │   │   ├── CartViewModel.kt
│   │   │   │   │   └── ProfileViewModel.kt
│   │   │   │   │
│   │   │   │   ├── model/                       # Capa de Modelo (Model)
│   │   │   │   │   ├── entities/                # Entidades de datos
│   │   │   │   │   │   ├── User.kt
│   │   │   │   │   │   ├── Product.kt
│   │   │   │   │   │   ├── Category.kt
│   │   │   │   │   │   ├── CartItem.kt
│   │   │   │   │   │   ├── Order.kt
│   │   │   │   │   │   └── Address.kt
│   │   │   │   │   │
│   │   │   │   │   └── repository/              # Repositorios (acceso a datos)
│   │   │   │   │       ├── UserRepository.kt
│   │   │   │   │       ├── ProductRepository.kt
│   │   │   │   │       ├── CartRepository.kt
│   │   │   │   │       └── OrderRepository.kt
│   │   │   │   │
│   │   │   │   ├── data/                        # Capa de Datos
│   │   │   │   │   ├── local/                   # Base de datos local
│   │   │   │   │   │   ├── AppDatabase.kt
│   │   │   │   │   │   └── dao/
│   │   │   │   │   │       ├── UserDao.kt
│   │   │   │   │   │       ├── ProductDao.kt
│   │   │   │   │   │       └── CartDao.kt
│   │   │   │   │   │
│   │   │   │   │   └── remote/                  # API (futuro)
│   │   │   │   │       └── ApiService.kt
│   │   │   │   │
│   │   │   │   └── utils/                       # Utilidades
│   │   │   │       ├── Constants.kt
│   │   │   │       ├── Validators.kt
│   │   │   │       ├── Extensions.kt
│   │   │   │       └── SharedPreferencesHelper.kt
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── layout/                      # Interfaces XML
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_login.xml
│   │   │   │   │   ├── activity_register.xml
│   │   │   │   │   ├── activity_catalog.xml
│   │   │   │   │   ├── activity_product_detail.xml
│   │   │   │   │   ├── activity_cart.xml
│   │   │   │   │   ├── activity_checkout.xml
│   │   │   │   │   ├── activity_profile.xml
│   │   │   │   │   │
│   │   │   │   │   ├── item_product.xml         # Items de lista
│   │   │   │   │   ├── item_cart.xml
│   │   │   │   │   └── item_order.xml
│   │   │   │   │
│   │   │   │   ├── drawable/                    # Recursos gráficos
│   │   │   │   │   ├── ic_perfume.xml
│   │   │   │   │   ├── ic_cart.xml
│   │   │   │   │   ├── ic_user.xml
│   │   │   │   │   ├── ic_search.xml
│   │   │   │   │   ├── bg_button.xml
│   │   │   │   │   ├── bg_card.xml
│   │   │   │   │   └── splash_background.xml
│   │   │   │   │
│   │   │   │   ├── values/                      # Valores y estilos
│   │   │   │   │   ├── colors.xml               # Paleta de colores
│   │   │   │   │   ├── strings.xml              # Textos de la app
│   │   │   │   │   ├── themes.xml               # Tema de la aplicación
│   │   │   │   │   └── dimens.xml               # Dimensiones
│   │   │   │   │
│   │   │   │   └── mipmap/                      # Iconos launcher
│   │   │   │       ├── ic_launcher.png
│   │   │   │       └── ic_launcher_round.png
│   │   │   │
│   │   │   └── AndroidManifest.xml              # Manifiesto
│   │   │
│   │   ├── test/                                # Tests unitarios
│   │   └── androidTest/                         # Tests de instrumentación
│   │
│   ├── build.gradle.kts                         # Config Gradle (módulo)
│   └── proguard-rules.pro                       # Reglas de ofuscación
│
├── gradle/                                      # Wrapper de Gradle
├── build.gradle.kts                             # Config Gradle (proyecto)
├── settings.gradle.kts                          # Configuración de módulos
├── gradle.properties                            # Propiedades del proyecto
├── local.properties                             # Configuración local
│
└── docs/                                        # Documentación del proyecto
    └── SEMANA_01.md                             # Este documento
```

---

## 🎯 PATRÓN DE DISEÑO

### Arquitectura: MVVM (Model-View-ViewModel)

Para el desarrollo de "Perfumería Lucatmi", utilizaremos el patrón arquitectónico **MVVM (Model-View-ViewModel)**, que es el patrón recomendado por Google para aplicaciones Android modernas.

#### ¿Por qué MVVM?

**Ventajas:**
- ✅ **Separación de responsabilidades:** Cada componente tiene una función específica
- ✅ **Facilita el testing:** Podemos probar la lógica sin depender de la UI
- ✅ **Mantenibilidad:** Código más organizado y fácil de mantener
- ✅ **Reutilización:** Los ViewModels pueden ser reutilizados
- ✅ **Lifecycle-aware:** Se integra perfectamente con el ciclo de vida de Android

---

### Componentes de MVVM en nuestro proyecto

#### 1️⃣ **Model (Modelo)**

Representa los datos y la lógica de negocio de la aplicación.

**Componentes:**
- **Entities:** Clases de datos (User, Product, CartItem, Order)
- **Repository:** Gestiona las fuentes de datos (local y remota)
- **Data Sources:** Base de datos local, API, SharedPreferences

**Ejemplo:**
```kotlin
// model/entities/Product.kt
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    val stock: Int
)

// model/repository/ProductRepository.kt
class ProductRepository {
    fun getAllProducts(): List<Product> { ... }
    fun getProductById(id: String): Product? { ... }
    fun getProductsByCategory(category: String): List<Product> { ... }
}
```

---

#### 2️⃣ **View (Vista)**

Representa la interfaz de usuario. Muestra los datos y captura las interacciones del usuario.

**Componentes:**
- **Activities:** Pantallas de la aplicación
- **XML Layouts:** Diseño visual de las pantallas
- **Adapters:** Conexión entre datos y listas (RecyclerView)

**Responsabilidades:**
- Mostrar datos al usuario
- Capturar eventos (clicks, texto ingresado)
- Observar cambios en el ViewModel
- NO contiene lógica de negocio

**Ejemplo:**
```kotlin
// ui/activities/CatalogActivity.kt
class CatalogActivity : AppCompatActivity() {
    private lateinit var viewModel: CatalogViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        viewModel = ViewModelProvider(this)[CatalogViewModel::class.java]

        // Observar cambios en los productos
        viewModel.products.observe(this) { products ->
            // Actualizar la interfaz con los productos
            adapter.updateProducts(products)
        }

        // Cargar productos
        viewModel.loadProducts()
    }
}
```

---

#### 3️⃣ **ViewModel**

Actúa como intermediario entre la Vista y el Modelo. Contiene la lógica de presentación.

**Componentes:**
- **ViewModels:** Clases que exponen datos a la Vista mediante LiveData/StateFlow

**Responsabilidades:**
- Obtener datos del Repository
- Procesar datos para la Vista
- Mantener el estado de la UI
- Sobrevivir a cambios de configuración (rotación de pantalla)

**Ejemplo:**
```kotlin
// viewmodel/CatalogViewModel.kt
class CatalogViewModel : ViewModel() {
    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadProducts() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.getAllProducts()
            _products.value = result
            _isLoading.value = false
        }
    }

    fun searchProducts(query: String) {
        val filtered = repository.searchProducts(query)
        _products.value = filtered
    }
}
```

---

### Flujo de datos en MVVM

```
┌─────────────────────────────────────────────────────────────┐
│                         USUARIO                              │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Interacción (Click, Input)
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    VIEW (Activity/Fragment)                  │
│  - activity_catalog.xml                                      │
│  - CatalogActivity.kt                                        │
│  - Muestra datos                                             │
│  - Captura eventos                                           │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Llama métodos
                         │ Observa LiveData
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                      VIEWMODEL                               │
│  - CatalogViewModel.kt                                       │
│  - Lógica de presentación                                    │
│  - LiveData / StateFlow                                      │
│  - Transforma datos para la UI                               │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Solicita datos
                         │ Actualiza datos
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    MODEL (Repository)                        │
│  - ProductRepository.kt                                      │
│  - Gestiona fuentes de datos                                 │
│  - Lógica de negocio                                         │
└────────────────────────┬────────────────────────────────────┘
                         │
                         │ Accede a datos
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                    DATA SOURCES                              │
│  - Base de datos local (Room)                                │
│  - API remota (Retrofit) - futuro                            │
│  - SharedPreferences                                         │
└─────────────────────────────────────────────────────────────┘
```

---

### Patrones complementarios utilizados

#### 1. **Repository Pattern**

Abstrae las fuentes de datos. El ViewModel no sabe si los datos vienen de una BD local o de internet.

```kotlin
class ProductRepository {
    private val localDataSource = ProductDao()
    private val remoteDataSource = ApiService() // futuro

    fun getProducts(): List<Product> {
        // Primero intenta obtener de cache local
        val localProducts = localDataSource.getAllProducts()
        if (localProducts.isNotEmpty()) {
            return localProducts
        }

        // Si no hay datos locales, obtiene de API (futuro)
        // val remoteProducts = remoteDataSource.fetchProducts()
        // localDataSource.insertAll(remoteProducts)
        // return remoteProducts

        return localProducts
    }
}
```

---

#### 2. **Observer Pattern**

Mediante LiveData, la Vista observa cambios en los datos del ViewModel.

```kotlin
// ViewModel expone LiveData
val products: LiveData<List<Product>> = _products

// Activity observa cambios
viewModel.products.observe(this) { products ->
    // Se ejecuta automáticamente cuando cambian los datos
    updateUI(products)
}
```

---

#### 3. **Singleton Pattern**

Para repositorios y base de datos, garantizando una única instancia.

```kotlin
object ProductRepository {
    // Instancia única
    fun getProducts(): List<Product> { ... }
}
```

---

### Diagrama de capas del proyecto

```
┌───────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                     │
│  ┌─────────────────┐              ┌──────────────────┐   │
│  │   Activities    │              │    Adapters      │   │
│  │   Fragments     │              │   (RecyclerView) │   │
│  │   XML Layouts   │              │                  │   │
│  └─────────────────┘              └──────────────────┘   │
└─────────────────────────┬─────────────────────────────────┘
                          │
                          │ observes
                          ▼
┌───────────────────────────────────────────────────────────┐
│                   VIEWMODEL LAYER                         │
│  ┌─────────────────────────────────────────────────────┐ │
│  │  LoginViewModel, CatalogViewModel, CartViewModel    │ │
│  │  - LiveData / StateFlow                             │ │
│  │  - UI Logic                                         │ │
│  └─────────────────────────────────────────────────────┘ │
└─────────────────────────┬─────────────────────────────────┘
                          │
                          │ uses
                          ▼
┌───────────────────────────────────────────────────────────┐
│                    DOMAIN LAYER                           │
│  ┌─────────────────────────────────────────────────────┐ │
│  │  Repositories                                        │ │
│  │  - UserRepository                                    │ │
│  │  - ProductRepository                                 │ │
│  │  - CartRepository                                    │ │
│  └─────────────────────────────────────────────────────┘ │
└─────────────────────────┬─────────────────────────────────┘
                          │
                          │ accesses
                          ▼
┌───────────────────────────────────────────────────────────┐
│                      DATA LAYER                           │
│  ┌────────────────────┐         ┌────────────────────┐   │
│  │  Local Database    │         │   Remote API       │   │
│  │  (Room)            │         │   (futuro)         │   │
│  │  - DAOs            │         │   - Retrofit       │   │
│  └────────────────────┘         └────────────────────┘   │
└───────────────────────────────────────────────────────────┘
```

---

### Ventajas de esta arquitectura para el proyecto

| Aspecto | Beneficio |
|---------|-----------|
| **Escalabilidad** | Fácil agregar nuevas funcionalidades sin afectar código existente |
| **Testabilidad** | Podemos testear ViewModels sin necesidad de Activities |
| **Mantenibilidad** | Código organizado y fácil de entender |
| **Trabajo en equipo** | Diferentes desarrolladores pueden trabajar en capas distintas |
| **Rotación de pantalla** | ViewModel sobrevive a cambios de configuración |
| **Separación de concerns** | Cada capa tiene responsabilidades claras |

---

## 📊 FLUJO DE LA APLICACIÓN

### User Flow Principal

```
┌─────────────────────┐
│   Splash Screen     │
│  (MainActivity)     │
└──────────┬──────────┘
           │
           ▼
    ┌──────────────┐
    │ ¿Usuario     │
    │ autenticado? │
    └──┬────────┬──┘
       │        │
    NO │        │ SÍ
       │        │
       ▼        ▼
┌──────────┐  ┌─────────────────┐
│  Login   │  │ Catálogo de     │
│          │  │ Productos       │
└────┬─────┘  │ (Home)          │
     │        └────────┬────────┘
     │                 │
     │ Nuevo          │
     │ usuario        │ Ver detalle
     │                 │
     ▼                 ▼
┌──────────┐  ┌─────────────────┐
│ Registro │  │ Detalle de      │
│          │  │ Producto        │
└────┬─────┘  └────────┬────────┘
     │                 │
     └────────┬────────┘
              │
              │ Agregar al carrito
              │
              ▼
       ┌─────────────────┐
       │ Carrito de      │
       │ Compras         │
       └────────┬────────┘
                │
                │ Proceder al pago
                │
                ▼
       ┌─────────────────┐
       │ Checkout        │
       │ (Datos de envío)│
       └────────┬────────┘
                │
                │ Confirmar
                │
                ▼
       ┌─────────────────┐
       │ Confirmación    │
       │ de Pedido       │
       └─────────────────┘
                │
                │
         ┌──────┴──────┐
         │             │
         ▼             ▼
  ┌───────────┐  ┌──────────┐
  │  Perfil   │  │ Historial│
  │  Usuario  │  │ Pedidos  │
  └───────────┘  └──────────┘
```

---

### Pantallas principales

| # | Pantalla | Descripción | Actividad |
|---|----------|-------------|-----------|
| 1 | **Splash / Inicio** | Pantalla de carga inicial | MainActivity.kt |
| 2 | **Login** | Inicio de sesión de usuarios registrados | LoginActivity.kt |
| 3 | **Registro** | Creación de nueva cuenta | RegisterActivity.kt |
| 4 | **Catálogo** | Lista de productos disponibles | CatalogActivity.kt |
| 5 | **Detalle Producto** | Información completa del producto | ProductDetailActivity.kt |
| 6 | **Carrito** | Productos agregados para compra | CartActivity.kt |
| 7 | **Checkout** | Proceso de finalización de compra | CheckoutActivity.kt |
| 8 | **Perfil** | Información del usuario | ProfileActivity.kt |

---

## ✅ CONCLUSIONES

### Logros de la Semana 1

1. ✅ **Identificación de dispositivos móviles objetivo:**
   - Smartphones Android (5"-6.7") como dispositivo principal
   - Soporte para tablets Android (7"-12")
   - Orientaciones portrait y landscape

2. ✅ **Determinación de requisitos de instalación:**
   - Android Studio Hedgehog o superior
   - Minimum SDK: API 24 (Android 7.0)
   - Target SDK: API 34 (Android 14)
   - Kotlin + XML (sin Jetpack Compose)

3. ✅ **Definición de estructura del proyecto:**
   - Organización clara de paquetes por responsabilidad
   - Separación de capas: UI, ViewModel, Model, Data
   - Estructura escalable y mantenible

4. ✅ **Selección de patrón arquitectónico:**
   - **MVVM (Model-View-ViewModel)** como arquitectura principal
   - **Repository Pattern** para abstracción de datos
   - **Observer Pattern** mediante LiveData
   - **Singleton Pattern** para componentes únicos

5. ✅ **Planificación de funcionalidades:**
   - Sistema de autenticación (Login/Registro)
   - Catálogo de productos con búsqueda y filtrado
   - Carrito de compras
   - Proceso de checkout y confirmación
   - Gestión de perfil de usuario

---

### Próximos pasos

En las siguientes semanas del sílabo, procederemos a:

- **Semana 2:** Implementación de interfaces de usuario con XML
- **Semana 3:** Programación de Activities y navegación
- **Semana 4:** Implementación de base de datos local (Room)
- **Semana 5:** Desarrollo de lógica de negocio y ViewModels
- **Semana 6:** Integración de componentes y testing

---

### Justificación técnica

La aplicación "Perfumería Lucatmi" seguirá las mejores prácticas recomendadas por Google para desarrollo Android:

- ✅ Arquitectura MVVM para separación de responsabilidades
- ✅ Kotlin como lenguaje moderno y seguro
- ✅ XML para diseño de interfaces (según requerimiento)
- ✅ Componentes de Android Jetpack (ViewModel, LiveData, Room)
- ✅ Material Design para UI/UX consistente

Esta base sólida nos permitirá desarrollar una aplicación robusta, escalable y fácil de mantener.

---

**Fin de la documentación - Semana 1**

---

*Proyecto desarrollado como parte del curso de Programación Móvil*
*Tecnológico/Universidad: UNTELS*
*Profesor(a): Maruja Emelita*
