# Reservas de espacios API

API REST de reservas con Spring Boot, PostgreSQL y Spring Security.

## Requisitos

- JDK 27 para compilar (versión declarada en `pom.xml`).
- Docker Desktop abierto con el motor Linux y Docker Compose disponibles.
- Maven Wrapper incluido en el repositorio.

## Preparar el JAR

El Dockerfile sigue el taller: recibe el JAR ya compilado; no compila Java.

```powershell
.\mvnw.cmd test "-Dtest=*Test"
.\mvnw.cmd clean package -DskipTests
```

El resultado es `target/reservas-espacios-api-0.0.1-SNAPSHOT.jar`.
La imagen usa `eclipse-temurin:27-jre`, compatible con el bytecode Java 27 del proyecto.

## Ejecutar con Docker en tres pasos

1. Copiar la plantilla: `Copy-Item .env.example .env` (Linux: `cp .env.example .env`).
2. Editar `.env` y reemplazar `cambia-esto` por una contraseña propia en `DB_PASSWORD`.
3. Ejecutar `docker compose up --build` desde la raíz, con el JAR preparado.

La API queda en `http://localhost:8080`. PostgreSQL se publica en `localhost:5433`;
entre los contenedores, la API se conecta a `db:5432/reservas_espacios_bd`.
El servicio API espera a que el healthcheck de PostgreSQL sea correcto.

`.env` está excluido de Git y del contexto de construcción. Nunca se debe subir.
La clave no queda escrita en `application.properties`; se exige `DB_PASSWORD`.
Compose conserva los datos en el volumen `datos`.

## Comprobar seguridad

```powershell
curl.exe -i http://localhost:8080/api/reservas
curl.exe -i -X DELETE http://localhost:8080/api/restricciones/1
curl.exe -i -u estudiante:estudiante123 -X DELETE http://localhost:8080/api/restricciones/1
```

Los códigos esperados son 200, 401 y 403. El DELETE usado pertenece a restricciones,
porque el proyecto no expone DELETE de reservas. Las dos peticiones rechazadas no
eliminan datos. Los usuarios `estudiante` (USUARIO) y `admin` (ADMIN) son de demostración.

## Administrar los contenedores

```powershell
docker compose ps
docker compose logs -f api
docker compose down
docker compose up -d
```

`down` conserva el volumen. `down -v` elimina también los datos: no usarlo para
reiniciar normalmente. Si cambias el código, vuelve a empaquetar el JAR antes de
`docker compose up --build`.

Si el puerto 8080 está ocupado, detén la API local o cambia solo el puerto externo
por `8081:8080` en Compose y usa `localhost:8081` en las peticiones.

## Ejecutar fuera de Docker

Con PostgreSQL local disponible, configura `DB_PASSWORD` con la clave de esa base
en tu terminal y ejecuta:

```powershell
java -jar target/reservas-espacios-api-0.0.1-SNAPSHOT.jar
```

`DB_URL` y `DB_USERNAME` permiten cambiar la conexión local. Spring no carga `.env`
automáticamente al ejecutar el JAR; Docker Compose sí lo utiliza para interpolar
sus variables. La contraseña del PostgreSQL local puede diferir de la de Compose.

## Flujo de Git

La rama de integración es `develop`; los cambios del taller Docker se preparan en
`feature/docker`. El taller pide abrir un PR hacia `develop` y dejarlo sin merge.
