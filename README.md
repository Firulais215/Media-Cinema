# Gestión de Películas Favoritas (Spring Boot + MongoDB)

Aplicación web desarrollada con **Spring Boot**, **Thymeleaf**, **Bootstrap 5** y **MongoDB** que permite registrar/iniciar sesión de usuarios, buscar películas a través de la API externa de **OMDb** y guardar una colección personal vinculada a cada usuario.

## Tecnologías utilizadas

- **Backend:** Java 23, Spring Boot 3.4.4 (Spring Web, Spring Data MongoDB)
- **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5, Bootstrap Icons
- **Base de datos:** MongoDB (`peliculas`)
- **API externa:** [OMDb API](https://www.omdbapi.com/)

---

## Requisitos previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

1. **Java 23** (JDK) y **Maven** (o usar el wrapper `./mvnw` / `mvnw.cmd` incluido en el proyecto).
2. **MongoDB** instalado y en ejecución en local (por defecto en `mongodb://localhost:27017`).
3. Una **API Key de OMDb**.

---

## Configuración de la base de datos (MongoDB)

El proyecto utiliza una instancia local de MongoDB con la base de datos llamada **`peliculas`** y las colecciones **`usuarios`** y **`peliculas`**.

### 1. Verificar que MongoDB está activo
Asegúrate de que el servicio de MongoDB esté iniciado en tu equipo y escuchando en `localhost:27017`.

### 2. Crear la base de datos y las colecciones
En MongoDB, la base de datos y las colecciones se crean automáticamente al insertar el primer documento, aunque también puedes inicializarlas manualmente desde **`mongosh`**:

```javascript
use peliculas

db.createCollection("usuarios")
db.createCollection("peliculas")

```
---

## Flujo de rutas de la aplicación

1. **Entrada y autenticación:**
   - `GET /` → Redirige a `/start.html` (pantalla de bienvenida/selección).
   - `POST /crearUsuario` → Registra un nuevo usuario en MongoDB, guarda `id` y `user` en sesión y redirige a `/inicioUsuario` (o a `/errorLog.html` si falla).
   - `POST /accederUsuario` → Valida credenciales contra MongoDB, guarda `id` y `user` en sesión y redirige a `/inicioUsuario` (o a `/errorLog.html` si no coinciden).

2. **Inicio de usuario y búsqueda:**
   - `GET /inicioUsuario` → Comprueba la sesión activa, pasa el nombre de usuario a la vista y renderiza `inicioUsuario` (con buscador, búsquedas rápidas, acceso a favoritos y cierre de sesión).
   - `GET /buscarPelicula?pelicula=...` → Consulta la API de OMDb con el término indicado y renderiza `buscarPelicula` con las tarjetas de resultados.

3. **Colección personal y cierre de sesión:**
   - `POST /guardarPelicula` → Asocia la película seleccionada al `id` del usuario en sesión y la guarda en MongoDB (`peliculas`), redirigiendo a `/misPeliculas`.
   - `GET /misPeliculas` → Consulta en MongoDB las películas guardadas para el usuario actual y renderiza `misPeliculas`.
   - `GET /cerrarSesion` → Invalida la sesión actual (`session.invalidate()`) y redirige a `/start.html`.