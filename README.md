# Recetario 🍲

Aplicación móvil Android desarrollada en **Kotlin** con **Jetpack Compose**, pensada como un **recetario personal**: permite a cada usuario registrarse, iniciar sesión y gestionar (crear, ver, editar y eliminar) sus propias recetas de cocina, con sus ingredientes e instrucciones paso a paso.

## Características

- **Autenticación de usuarios**: registro, inicio de sesión y recuperación de contraseña.
- **Gestión de recetas (CRUD)**: creación, edición, visualización de detalle y eliminación de recetas.
- **Ingredientes e instrucciones**: cada receta puede tener múltiples ingredientes (con cantidad) y una lista de instrucciones numeradas por paso.
- **Datos de la receta**: nombre, descripción, tiempo de preparación, tiempo de cocción y número de porciones.
- **Persistencia local** con Room (base de datos SQLite embebida), por lo que las recetas quedan guardadas en el dispositivo.
- **Navegación** entre pantallas mediante Jetpack Navigation Compose.
- **Interfaz** construida completamente con Jetpack Compose y Material 3.

## Pantallas de la app

| Pantalla | Descripción |
|---|---|
| Login | Inicio de sesión con correo y contraseña |
| Registro | Alta de una nueva cuenta de usuario |
| Recuperar contraseña | Flujo para recuperar el acceso a la cuenta |
| Inicio (Home) | Listado de todas las recetas guardadas |
| Nueva/Editar receta | Formulario para crear o modificar una receta, sus ingredientes e instrucciones |
| Detalle de receta | Visualización completa de una receta (ingredientes, pasos, tiempos y porciones) |

## Tecnologías y arquitectura

- **Lenguaje**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Navegación**: Navigation Compose
- **Persistencia**: Room (Runtime, KTX y compilador con KAPT)
- **Serialización**: Gson
- **Testing**: JUnit, Mockito / Mockito-Kotlin, Espresso, Compose UI Test

### Estructura del proyecto

```
app/src/main/java/com/example/recetario/
├── auth/          # Autenticación (AuthRepository, LoginViewModel)
├── composable/     # Grafo de navegación (NavGraph / AppNav)
├── data/           # Base de datos Room, DAOs, Repository y clase Application
├── model/          # Entidades: Receta, Ingrediente, Instruccion, Persona, RecetaConDetalles
├── navigation/     # Definición de rutas (Routes)
├── screens/        # Pantallas de la app (Login, Registro, Home, Receta, Detalle, etc.)
├── ui/theme/       # Tema, colores y tipografía de Compose
├── utils/          # Utilidades (RegisterHelper)
└── MainActivity.kt # Actividad principal / punto de entrada
```

### Modelo de datos

La base de datos local (`recetario_database`) contiene las siguientes tablas, gestionadas con Room:

- **`recetas_table`**: información general de cada receta (nombre, descripción, tiempos, porciones).
- **`ingredientes_table`**: ingredientes asociados a una receta (relación 1:N mediante `recetaId`).
- **`instrucciones_table`**: pasos de preparación asociados a una receta (relación 1:N mediante `recetaId`).
- **`personas_table`**: datos de los usuarios registrados (nombre, correo, contraseña, país, preferencias).

## Requisitos

- Android Studio (versión reciente, compatible con Kotlin 2.0 y AGP 8.13)
- JDK 11
- SDK de Android:
  - `compileSdk` = 36
  - `minSdk` = 23
  - `targetSdk` = 36

## Instalación y ejecución

1. Clona o descarga este repositorio.
2. Abre el proyecto en **Android Studio**.
3. Deja que Gradle sincronice las dependencias automáticamente.
4. Selecciona un emulador o dispositivo físico (Android 6.0 / API 23 o superior).
5. Ejecuta la app con el botón **Run ▶** o mediante:
   ```bash
   ./gradlew installDebug
   ```

## Usuario de prueba

Al crear la base de datos por primera vez, la app precarga automáticamente un usuario de prueba para facilitar el inicio de sesión:

- **Correo**: `dan.sanjuan@duocuc.cl`
- **Contraseña**: `1234567`

## Ejecutar pruebas

El proyecto incluye pruebas unitarias (por ejemplo, sobre `LoginViewModel`). Para ejecutarlas:

```bash
./gradlew test
```

## Autores

Proyecto desarrollado como trabajo académico para la asignatura de Desarrollo de Aplicaciones Móviles.
