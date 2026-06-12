# 📚 PracticaDelSDKSupaBaseListView

Una aplicación Android nativa desarrollada en **Kotlin** que integra el SDK de **Supabase** para gestionar y mostrar datos de estudiantes y materias en listas dinámicas.

## 🎯 Descripción General

Este proyecto es una práctica que demuestra la integración de Supabase con Android nativo, permitiendo:
- Consultar datos desde una base de datos PostgreSQL alojada en Supabase
- Filtrar materias por nivel de estudio
- Mostrar listados de alumnos con información detallada
- Aplicar patrones de arquitectura Android moderno

## 🏗️ Estructura del Proyecto

```
PracticaDelSDKSupaBaseListView/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/practicadelsdksupabaselistview/
│   │   │   ├── Adapters/          # Adaptadores para ListView
│   │   │   ├── Models/            # Modelos de datos (Alumno, Materia)
│   │   │   ├── Services/          # Servicios (SupabaseManager)
│   │   │   ├── Utils/             # Utilidades
│   │   │   └── mainContenedores.kt # Activity principal
│   │   └── res/                   # Recursos (layouts, strings, etc.)
│   ├── build.gradle.kts           # Dependencias de la app
│   └── AndroidManifest.xml        # Configuración del manifiesto
├── build.gradle.kts               # Gradle principal
├── settings.gradle.kts            # Configuración de módulos
├── alumnos_rows.sql               # Script SQL de datos de alumnos
└── materias_rows.sql              # Script SQL de datos de materias
```

## 🛠️ Tecnologías Utilizadas

- **Lenguaje**: Kotlin
- **Framework**: Android SDK
- **Backend**: Supabase (PostgreSQL)
- **ORM**: PostgREST-kt (Cliente REST para Supabase)
- **HTTP Client**: Ktor Client
- **Serialización**: Kotlinx Serialization
- **UI**: Material Components, ConstraintLayout
- **Carga de imágenes**: Glide
- **Concurrencia**: Coroutines

## 📦 Dependencias Principales

```kotlin
// Supabase & PostgREST
postgrest-kt
ktor-client-android
kotlinx-serialization-json

// Android
androidx-activity-ktx
androidx-appcompat
androidx-constraintlayout
androidx-core-ktx
material

// Carga de imágenes
glide

// Testing
junit
androidx-espresso-core
androidx-junit
```

## 🚀 Características Principales

### 1. **Gestión de Niveles**
   - Selector de niveles de estudio
   - Filtrado dinámico de materias por nivel

### 2. **Listado de Materias**
   - Autocomplete con búsqueda
   - Ordenamiento alfabético
   - Integración con datos en tiempo real desde Supabase

### 3. **Listado de Alumnos**
   - Adaptador personalizado (AlumnoAdapter)
   - Visualización de información detallada
   - Ordenamiento por nombres

### 4. **Manejo de Errores**
   - Gestor de errores personalizado (SupabaseErrorHandler)
   - Manejo de excepciones REST
   - Mensajes de feedback al usuario

## 📱 Componentes Principales

### Activity
- **mainContenedores.kt**: Activity principal que gestiona la interfaz de usuario

### Modelos
- **Alumno.kt**: Modelo de datos para estudiantes
- **Materia.kt**: Modelo de datos para materias

### Adapters
- **AlumnoAdapter.kt**: Adaptador personalizado para mostrar alumnos en ListView

### Servicios
- **SupabaseManager.kt**: Gestor centralizado para la conexión a Supabase

## 🔐 Configuración de Supabase

La aplicación utiliza credenciales de Supabase definidas en `local.properties`:

```properties
SUPABASE_URL=tu_url_supabase
SUPABASE_KEY=tu_clave_publica
```

Estos valores se incluyen en `BuildConfig` durante la compilación:

```kotlin
buildConfigField("String", "SUPABASE_URL", "\"${localProperties.getProperty("SUPABASE_URL")}\"")
buildConfigField("String", "SUPABASE_KEY", "\"${localProperties.getProperty("SUPABASE_KEY")}\"")
```

## 💾 Base de Datos

### Tablas

#### `alumnos`
Contiene información de estudiantes con campos como:
- ID
- Nombres
- Apellidos
- Correo electrónico
- Número de teléfono

#### `materias`
Contiene información de materias con campos como:
- ID
- Nombre
- Nivel
- Descripción

### Scripts SQL
- **alumnos_rows.sql**: Inserciones de datos de ejemplo para alumnos
- **materias_rows.sql**: Inserciones de datos de ejemplo para materias

## 🎨 Interfaz de Usuario

La aplicación utiliza:
- **MaterialAutoCompleteTextView** para selecciones de nivel y materia
- **ListView** para mostrar el listado de alumnos
- **Edge-to-Edge Design** para una experiencia moderna
- **Material 3 Theme** para el diseño visual

## ⚙️ Requisitos del Sistema

- **Android SDK**: 34+ (minSdk)
- **Target SDK**: 36
- **Java**: 11
- **Gradle**: 8.0+

## 🛠️ Instalación y Configuración

### 1. Clonar el Repositorio
```bash
git clone https://github.com/KennyVera/PracticaDelSDKSupaBaseListView.git
cd PracticaDelSDKSupaBaseListView
```

### 2. Configurar Supabase
1. Crear una cuenta en [Supabase](https://supabase.com)
2. Crear un proyecto nuevo
3. Obtener la URL y la clave pública (anon key)
4. Crear un archivo `local.properties` en la raíz del proyecto:
```properties
SUPABASE_URL=https://tu-proyecto.supabase.co
SUPABASE_KEY=tu_clave_publica
```

### 3. Crear las Tablas
Ejecutar los scripts SQL (`alumnos_rows.sql` y `materias_rows.sql`) en la consola SQL de Supabase

### 4. Compilar y Ejecutar
```bash
# Compilar
./gradlew assembleDebug

# Instalar en emulador/dispositivo
./gradlew installDebug

# Ejecutar tests
./gradlew test
```

## 📝 Uso de la Aplicación

1. **Seleccionar Nivel**: Toca el campo de niveles y selecciona un nivel
2. **Filtrar Materias**: Las materias se actualizan automáticamente según el nivel seleccionado
3. **Seleccionar Materia**: Elige una materia del listado (opcional)
4. **Ver Alumnos**: El listado de alumnos se actualiza y muestra todos los estudiantes disponibles

## 🔄 Flujo de Datos

```
Usuario selecciona nivel
         ↓
cargarMaterias() → Query a Supabase
         ↓
ArrayAdapter actualiza la vista
         ↓
Usuario selecciona materia
         ↓
cargarAlumnos() → Query a Supabase
         ↓
AlumnoAdapter actualiza ListView
```

## 🐛 Manejo de Errores

La aplicación incluye:
- **SupabaseErrorHandler**: Gestor centralizado de errores
- **Captura de RestException**: Para errores de API
- **Try-Catch blocks**: Para excepciones generales
- **Mensajes Toast**: Feedback visual al usuario

## 📊 Coroutines

Todas las operaciones de red se ejecutan en hilos de fondo usando:
- **lifecycleScope.launch**: Para vincular a el ciclo de vida de la Activity
- **Dispatchers.IO**: Para operaciones de I/O
- **withContext**: Para cambiar de contexto de ejecución

## 🎓 Conceptos Aprendidos

Este proyecto demuestra:
- ✅ Integración de APIs REST con Supabase
- ✅ Uso de Coroutines para operaciones asincrónicas
- ✅ Adaptadores personalizados en Android
- ✅ Inyección de dependencias manual
- ✅ Manejo de ciclo de vida de Android
- ✅ Serialización/Deserialización JSON
- ✅ Patrones de arquitectura Android

## 📄 Licencia

Este proyecto es una práctica educativa y está disponible bajo la licencia MIT.

## 👨‍💻 Autor

**KennyVera** - [GitHub Profile](https://github.com/KennyVera)

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para cambios significativos, por favor abre un issue primero para discutir qué te gustaría cambiar.

## 📞 Soporte

Si encuentras problemas o tienes preguntas, abre un issue en el repositorio.

---

**Última actualización**: Junio 2026
