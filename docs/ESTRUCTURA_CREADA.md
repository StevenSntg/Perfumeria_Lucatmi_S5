# 📂 Estructura del Proyecto - Perfumería Lucatmi

**Fecha de creación:** Octubre 2025
**Patrón de diseño:** MVVM (Model-View-ViewModel)

---

## ✅ Estructura Completa Creada

La siguiente estructura ha sido creada exitosamente en el proyecto siguiendo el patrón MVVM:

```
app/src/main/
│
├── java/pe/edu/untels/perfumeria_lucatmi/
│   │
│   ├── MainActivity.kt                          # Actividad principal (existente)
│   │
│   ├── ui/                                      # 📱 CAPA DE PRESENTACIÓN (VIEW)
│   │   ├── activities/                          # Actividades de la aplicación
│   │   │   ├── LoginActivity.kt                 ✅ Creado
│   │   │   ├── RegisterActivity.kt              ✅ Creado
│   │   │   ├── CatalogActivity.kt               ✅ Creado
│   │   │   ├── ProductDetailActivity.kt         ✅ Creado
│   │   │   ├── CartActivity.kt                  ✅ Creado
│   │   │   ├── CheckoutActivity.kt              ✅ Creado
│   │   │   └── ProfileActivity.kt               ✅ Creado
│   │   │
│   │   └── adapters/                            # Adaptadores para RecyclerView
│   │       ├── ProductAdapter.kt                ✅ Creado
│   │       ├── CartAdapter.kt                   ✅ Creado
│   │       └── OrderAdapter.kt                  ✅ Creado
│   │
│   ├── viewmodel/                               # 🔄 CAPA DE VIEWMODEL
│   │   ├── LoginViewModel.kt                    ✅ Creado
│   │   ├── RegisterViewModel.kt                 ✅ Creado
│   │   ├── CatalogViewModel.kt                  ✅ Creado
│   │   ├── ProductViewModel.kt                  ✅ Creado
│   │   ├── CartViewModel.kt                     ✅ Creado
│   │   └── ProfileViewModel.kt                  ✅ Creado
│   │
│   ├── model/                                   # 📊 CAPA DE MODELO (MODEL)
│   │   ├── entities/                            # Entidades de datos
│   │   │   ├── User.kt                          ✅ Creado
│   │   │   ├── Product.kt                       ✅ Creado
│   │   │   ├── Category.kt                      ✅ Creado
│   │   │   ├── CartItem.kt                      ✅ Creado
│   │   │   ├── Order.kt                         ✅ Creado
│   │   │   └── Address.kt                       ✅ Creado
│   │   │
│   │   └── repository/                          # Repositorios (patrón Repository)
│   │       ├── UserRepository.kt                ✅ Creado
│   │       ├── ProductRepository.kt             ✅ Creado
│   │       ├── CartRepository.kt                ✅ Creado
│   │       └── OrderRepository.kt               ✅ Creado
│   │
│   ├── data/                                    # 💾 CAPA DE DATOS
│   │   ├── local/                               # Base de datos local (Room)
│   │   │   ├── AppDatabase.kt                   ✅ Creado
│   │   │   └── dao/                             # Data Access Objects
│   │   │       ├── UserDao.kt                   ✅ Creado
│   │   │       ├── ProductDao.kt                ✅ Creado
│   │   │       └── CartDao.kt                   ✅ Creado
│   │   │
│   │   └── remote/                              # API remota (futuro)
│   │       └── ApiService.kt                    ✅ Creado
│   │
│   └── utils/                                   # 🛠️ UTILIDADES
│       ├── Constants.kt                         ✅ Creado
│       ├── Validators.kt                        ✅ Creado
│       ├── Extensions.kt                        ✅ Creado
│       └── SharedPreferencesHelper.kt           ✅ Creado
│
└── res/                                         # 🎨 RECURSOS
    ├── layout/                                  # Layouts XML
    │   ├── activity_main.xml                    (Ya existía)
    │   ├── activity_login.xml                   ✅ Creado
    │   ├── activity_register.xml                ✅ Creado
    │   ├── activity_catalog.xml                 ✅ Creado
    │   ├── activity_product_detail.xml          ✅ Creado
    │   ├── activity_cart.xml                    ✅ Creado
    │   ├── activity_checkout.xml                ✅ Creado
    │   ├── activity_profile.xml                 ✅ Creado
    │   ├── item_product.xml                     ✅ Creado
    │   ├── item_cart.xml                        ✅ Creado
    │   └── item_order.xml                       ✅ Creado
    │
    ├── drawable/                                # Recursos gráficos
    │   ├── ic_perfume.xml                       ✅ Creado (placeholder)
    │   ├── ic_cart.xml                          ✅ Creado (placeholder)
    │   ├── ic_user.xml                          ✅ Creado (placeholder)
    │   ├── ic_search.xml                        ✅ Creado (placeholder)
    │   ├── bg_button.xml                        ✅ Creado (placeholder)
    │   ├── bg_card.xml                          ✅ Creado (placeholder)
    │   └── splash_background.xml                ✅ Creado (placeholder)
    │
    ├── values/                                  # Ya existentes
    │   ├── colors.xml
    │   ├── strings.xml
    │   ├── themes.xml
    │   └── (dimens.xml - se creará después)
    │
    └── mipmap/                                  # Ya existentes
        └── ic_launcher.png
```

---

## 📊 Resumen de Archivos Creados

### Archivos Kotlin (`.kt`): **33 archivos**

| Categoría | Cantidad | Archivos |
|-----------|----------|----------|
| **Activities** | 7 | LoginActivity, RegisterActivity, CatalogActivity, ProductDetailActivity, CartActivity, CheckoutActivity, ProfileActivity |
| **Adapters** | 3 | ProductAdapter, CartAdapter, OrderAdapter |
| **ViewModels** | 6 | LoginViewModel, RegisterViewModel, CatalogViewModel, ProductViewModel, CartViewModel, ProfileViewModel |
| **Entities** | 6 | User, Product, Category, CartItem, Order, Address |
| **Repositories** | 4 | UserRepository, ProductRepository, CartRepository, OrderRepository |
| **Data (Local)** | 4 | AppDatabase, UserDao, ProductDao, CartDao |
| **Data (Remote)** | 1 | ApiService |
| **Utils** | 4 | Constants, Validators, Extensions, SharedPreferencesHelper |

### Archivos XML: **18 archivos**

| Categoría | Cantidad | Archivos |
|-----------|----------|----------|
| **Layouts Activities** | 7 | activity_login, activity_register, activity_catalog, activity_product_detail, activity_cart, activity_checkout, activity_profile |
| **Layouts Items** | 3 | item_product, item_cart, item_order |
| **Drawables** | 7 | ic_perfume, ic_cart, ic_user, ic_search, bg_button, bg_card, splash_background |

---

## 🎯 Estado Actual

### ✅ Completado:
- Estructura completa de carpetas según patrón MVVM
- Todos los archivos Kotlin creados con su package correspondiente
- Todos los archivos XML de layouts creados con estructura básica
- Todos los archivos XML de drawables creados como placeholders
- Comentarios descriptivos en cada archivo

### ⏳ Pendiente (próximas semanas):
- Implementación del código en cada archivo Kotlin
- Diseño completo de las interfaces en XML
- Personalización de iconos y recursos gráficos
- Configuración de dependencias en `build.gradle.kts`
- Declaración de actividades en `AndroidManifest.xml`

---

## 📋 Descripción de Capas

### 1. **UI (User Interface) - Vista**
Contiene todas las actividades y adaptadores que interactúan directamente con el usuario.

**Responsabilidades:**
- Mostrar datos al usuario
- Capturar eventos (clicks, inputs)
- Observar cambios en el ViewModel

### 2. **ViewModel**
Actúa como intermediario entre la Vista y el Modelo.

**Responsabilidades:**
- Contener lógica de presentación
- Exponer datos mediante LiveData
- Sobrevivir a cambios de configuración

### 3. **Model**
Contiene las entidades de datos y repositorios.

**Responsabilidades:**
- Definir estructura de datos (entities)
- Gestionar acceso a datos (repositories)
- Aplicar lógica de negocio

### 4. **Data**
Maneja las fuentes de datos locales y remotas.

**Responsabilidades:**
- Acceso a base de datos local (Room/DAOs)
- Consumo de API REST (futuro)
- Persistencia de datos

### 5. **Utils**
Contiene utilidades y helpers compartidos.

**Responsabilidades:**
- Constantes de la aplicación
- Funciones de validación
- Extensiones de Kotlin
- Helpers de SharedPreferences

---

## 🔄 Flujo de Datos MVVM

```
USER INTERACTION
       ↓
   VIEW (Activity)
       ↓
   VIEWMODEL (LiveData)
       ↓
   REPOSITORY (Data Logic)
       ↓
   DATA SOURCE (Room/API)
```

---

## 📝 Próximos Pasos

### Semana 2 (siguiente):
1. Diseñar las interfaces XML con componentes visuales
2. Implementar las clases de entidades (data classes)
3. Configurar dependencias de Gradle
4. Declarar actividades en AndroidManifest.xml

### Semanas futuras:
- Implementar ViewModels con LiveData
- Configurar base de datos Room
- Desarrollar lógica de repositorios
- Implementar adaptadores para RecyclerView
- Conectar Views con ViewModels

---

**Nota:** Todos los archivos han sido creados sin código de implementación, solo con la declaración del package y comentarios descriptivos. Esto permite tener la estructura completa lista para comenzar el desarrollo según el sílabo de la profesora.

---

*Estructura creada el: Octubre 2025*
*Patrón arquitectónico: MVVM (Model-View-ViewModel)*
*Proyecto: Perfumería Lucatmi - E-commerce Android*
