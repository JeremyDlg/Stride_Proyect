# Stride

> Idea de app móvil para crear, mantener y visualizar hábitos diarios, con rachas, calendario mensual y mapa de lugares.

**Constancia, un día a la vez.**

## Descripción de la idea

Stride ayuda a los usuarios a construir constancia. Permite registrar hábitos personalizados como beber agua, hacer ejercicio, leer, etc., marcarlos como cumplidos cada día y seguir su progreso con la racha y un calendario mensual de cada hábito. Cada hábito puede tener un ícono o usar un emoji y un color a elección del usuario, y puede asociarse a un lugar elegido en el mapa.

El objetivo es ofrecer una herramienta sencilla y fácil de usar que fomente la constancia mediante retroalimentación visual.

## Estado del proyecto

**Completado:**

-  Mockups de las 9 pantallas y layouts de todas las activities
-  Navegación entre pantallas con `Util.openActivity`
-  CRUD de hábitos en una sola pantalla (crear, buscar, actualizar, eliminar)
-  Diálogos de confirmación (Sí / No) al actualizar y eliminar
-  Búsqueda por nombre en modo edición
-  Base de datos Room (tabla `habits`) con datos que se conservan al cerrar la app
-  Textos en español e inglés (`strings.xml`)
-  Lista de hábitos en Inicio conectada a la base de datos

**Pendiente:**

-  Marcar hábitos como cumplidos cada día (tabla de registros)
-  Rachas, calendario mensual y porcentaje de cumplimiento en el detalle
-  Guardar el lugar del hábito desde el mapa y mostrar el mapa real
-  Foto de perfil con cámara o galería
-  Guardar los datos del perfil / login en la base de datos
-  Cambio de idioma desde el perfil

## Integrantes

| Nombre | Usuario de GitHub |
|---|---|
| Jeremy Delgado | JeremyDlg |

Proyecto individual.

## Funcionalidades requeridas

| Requisito | Cómo se cumple en Stride |
|---|---|
| CRUD | Crear, buscar, actualizar y eliminar hábitos desde el formulario, con los datos guardados en Room. |
| Lista con filtros personalizados | Inicio muestra los hábitos guardados y permite buscarlos y filtrarlos por todos, pendientes, hechos, diarios y semanales. Los filtros pendientes/hechos todavía no distinguen registros diarios. |
| Acceso a cámara o galería | Pendiente: el selector de foto existe, pero tomar o elegir una foto aún no guarda la imagen. |
| Dialog | Confirmación Sí / No al actualizar y al eliminar un hábito. El selector de color personalizado sigue pendiente. |
| Mapa | Pendiente: la pantalla de ubicación existe, pero todavía no devuelve ni guarda el lugar del hábito. |

## Modelo de base de datos

Tabla `habits`:

| Columna | Tipo | Descripción |
|---|---|---|
| `id` | INTEGER | Clave primaria autogenerada |
| `name` | TEXT | Nombre del hábito |
| `icon` | TEXT | Ícono elegido (`drop`, `activity`, `book`, `sun`, `leaf`) |
| `color` | TEXT | Color del hábito en formato hexadecimal |
| `frequency` | TEXT | Frecuencia (`DAILY` o `WEEKLY`) |
| `createdAt` | TEXT | Fecha de creación (`LocalDate`) |
| `placeName` | TEXT | Nombre del lugar (opcional) |
| `latitude` | REAL | Latitud del lugar (opcional) |
| `longitude` | REAL | Longitud del lugar (opcional) |

La tabla `HabitLog` para los registros diarios queda pendiente.

## Tecnologías

- Kotlin y Android SDK con Activities y layouts XML.
- Room (SQLite) con KSP para la base de datos local.
- ViewModel, `StateFlow`, `Flow` y corrutinas (`viewModelScope` y `lifecycleScope`).
- RecyclerView para la lista de hábitos de Inicio.
- `java.time.LocalDate` con `TypeConverter` de Room.
- Textos en inglés (`values/strings.xml`) y español (`values-es/strings.xml`).

## Mockups ilustrativos

### 1. Login 
![Login](docs/mockups/login.png)

Pantalla de bienvenida con el logo, una tarjeta con el progreso de la semana, con campos: nombre y correo. Se usan para personalizar el perfil. El botón Continuar lleva al inicio.

### 2. Inicio / Hábitos de hoy
![Inicio](docs/mockups/inicio.png)

Muestra la fecha y un anillo con los hábitos completados del día. Una fila de chips permite filtrar la lista. Cada hábito es una tarjeta con ícono, color, racha y un check para marcarlo como cumplido. Al tocar la tarjeta se abre el detalle. El botón + crea un hábito nuevo.

### 3. Crear / Editar hábito
![Crear hábito](docs/mockups/crear.png)

Formulario con nombre, ícono o cualquier emoji, color personalizado, frecuencia sea diaria o semanal y lugar opcional, que abre el mapa para elegir la ubicación.

### 4. Detalle del hábito
![Detalle](docs/mockups/detalle.png)

Muestra la racha actual, el récord, el porcentaje de cumplimiento del mes y el lugar del hábito. Incluye un calendario, los anillos verde significa completado, gris: no cumplido, anillo azul: hoy. Tiene botones para editar y eliminar.

### 5. Mapa de hábitos
![Mapa](docs/mockups/mapa.png)

Mapa con un pin por cada lugar donde se cumplen hábitos. Al tocar un pin se muestra una tarjeta con el lugar y las veces que se cumplió el habito en ese lugar.

### 6. Elegir ubicación
![Elegir ubicación](docs/mockups/elegir-ubicacion.png)

Mapa con un pin ajustable y un buscador. Muestra el nombre y las coordenadas del punto elegido.

### 7. Diálogo de confirmación
![Diálogo](docs/mockups/dialogo.png)

Diálogo que pregunta ¿Eliminar este hábito? y advierte que se borrará su historial. Ofrece Cancelar o Eliminar.

### 8. Perfil / Configuración
![Perfil](docs/mockups/perfil.png)

Foto, nombre y correo del usuario. La foto se cambia tocándola, lo que abre el selector de foto. Incluye edición de nombre y correo, modo oscuro, idioma y cierre de sesión.

### 9. Selector de foto de perfil
![Selector de foto](docs/mockups/selector-foto.png)

Panel inferior con las opciones Tomar foto, Elegir de la galería y Quitar foto.

## Video de demostración

[Ver el video de la demostración](docs/proyecto_video.mp4)