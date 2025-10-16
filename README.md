# 🌸 Perfumería Lucatmi - E-commerce Android

Aplicación móvil de comercio electrónico para perfumería, desarrollada en Android con Kotlin + XML.

## 📱 Descripción del Proyecto

**Perfumería Lucatmi** es una aplicación de e-commerce que permite a los clientes:
- Registrarse e iniciar sesión
- Navegar por el catálogo de productos
- Agregar productos al carrito
- Realizar compras
- Gestionar su perfil

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Kotlin
- **UI:** XML (sin Jetpack Compose)
- **Arquitectura:** MVVM (Model-View-ViewModel)
- **IDE:** Android Studio
- **Min SDK:** API 24 (Android 7.0)
- **Target SDK:** API 34 (Android 14)

## 📊 Arquitectura

El proyecto sigue el patrón **MVVM** recomendado por Google:

```
├── ui/                  # Activities y Adapters (View)
├── viewmodel/           # ViewModels
├── model/              # Entities y Repositories (Model)
├── data/               # Data Sources (Local y Remote)
└── utils/              # Utilidades y Helpers
```

## 🎯 Progreso por Semanas

### ✅ Semana 1 - Estructura del Proyecto
- Creación de la estructura MVVM
- Definición de paquetes y archivos
- Documentación de arquitectura

### ✅ Semana 2 - Activities y Ciclo de Vida
**Temas aplicados:**
- Activity
- Ciclo de vida de Activity
- Referencias con findViewById

**Implementado:**
- ✅ MainActivity (Splash Screen)
- ✅ LoginActivity
- ✅ RegisterActivity
- ✅ Navegación entre Activities
- ✅ Validaciones de formularios
- ✅ Recursos (colors, strings, dimens)

[Ver documentación completa →](docs/IMPLEMENTACION_SEMANA_02.md)

### 🔜 Próximas Semanas
- Semana 3: RecyclerView y CardView
- Semana 4: Base de datos local (Room)
- Semana 5: ViewModels y LiveData
- Semana 6: Integración completa

## 🎨 Paleta de Colores

```
Primary:    #8B5CF6 (Púrpura elegante)
Secondary:  #EC4899 (Rosa vibrante)
Accent:     #F59E0B (Dorado/Ámbar)
Background: #F9FAFB (Gris muy claro)
```

## 📸 Capturas de Pantalla

*(Se agregarán en futuras actualizaciones)*

## 🚀 Instalación y Ejecución

1. **Clonar el repositorio**
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   ```

2. **Abrir en Android Studio**
   - Android Studio Hedgehog o superior
   - Sincronizar Gradle

3. **Ejecutar**
   - Conectar dispositivo Android o iniciar emulador
   - Run 'app'

## 📝 Características Implementadas

- [x] Splash Screen con navegación automática
- [x] Sistema de Login con validaciones
- [x] Sistema de Registro completo
- [x] Navegación entre pantallas
- [x] Validación de formularios
- [x] Feedback visual al usuario (Toast)
- [x] Logs del ciclo de vida
- [ ] Catálogo de productos
- [ ] Carrito de compras
- [ ] Proceso de checkout
- [ ] Perfil de usuario

## 📚 Documentación

- [Semana 1 - Arquitectura](docs/SEMANA_01.md)
- [Semana 2 - Activities](docs/SEMANA_02.md)
- [Implementación Semana 2](docs/IMPLEMENTACION_SEMANA_02.md)
- [Estructura Creada](docs/ESTRUCTURA_CREADA.md)

## 👨‍💻 Autor

Proyecto desarrollado como parte del curso de Programación Móvil.

## 📄 Licencia

Este proyecto es para fines educativos.

---

**Perfumería Lucatmi** - Tu fragancia perfecta 🌸
