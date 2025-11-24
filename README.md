# TP-Backend

Proyecto backend (conjunto de microservicios Spring Boot) usado en el TPI.

Descripción
-----------
Este repositorio contiene varios microservicios basados en Spring Boot:

- `api-gateway`
- `servicio-flota`
- `servicio-logistica`
- `servicio-solicitudes`
- `servicio-tarifas`

Mapa de puertos (configuración por defecto)
----------------------------------------
Estas son las configuraciones actuales encontradas en `src/main/resources` de cada servicio.

- API Gateway: 8080
- servicio-flota: 8081
- servicio-logistica: 8082
- servicio-solicitudes: 8083
- servicio-tarifas: 8084

Uso de perfiles y configuración
-------------------------------
Cada servicio incluye archivos de configuración para distintos perfiles:

- `application-local.yml` : configuración pensada para desarrollo local.
- `application-docker.yml` : configuración pensada para ejecución en contenedores (Docker).

Para ejecutar con un perfil concreto puedes pasar el perfil de Spring Boot al arrancar:

Ejemplo con Maven (perfil `local`):

```bash
mvn spring-boot:run "-Dspring-boot.run.profiles=local"
```

Bases de datos
--------------

- Para desarrollo local usaremos H2 (base en memoria) para facilitar el arranque sin necesidad de dependencias externas.

- Para entornos con Docker usaremos PostgreSQL dentro de un contenedor.

Coleccion Requests Postman
-----------------
Se incluye una colección de Postman en el archivo tp-backend.json





API Gateway
-----------
El proyecto incluye un `api-gateway` que actúa como punto de entrada unificado para los demás microservicios. Su función
principal es enrutar las peticiones a los servicios:

- `servicio-flota` (base URL interna: `http://servicio-flota:8081`)
- `servicio-logistica` (base URL interna: `http://servicio-logistica:8082`)
- `servicio-solicitudes` (base URL interna: `http://servicio-solicitudes:8083`)
- `servicio-tarifas` (base URL interna: `http://servicio-tarifas:8084`)

Variables de entorno usadas por el gateway (definidas en `docker-compose.yml`):

- `FLOTA_BASE_URL`, `LOGISTICA_BASE_URL`, `SOLICITUDES_BASE_URL`, `TARIFA_BASE_URL`

Ejecución local del API Gateway (desarrollo)
-------------------------------------------
Para arrancar el `api-gateway` localmente (con Maven) puedes usar el perfil `local`:

```bash
cd api-gateway
./mvnw spring-boot:run "-Dspring-boot.run.profiles=local"
```

(En Windows con `cmd.exe` ejecuta `mvnw.cmd` en lugar de `./mvnw`):

```cmd
cd api-gateway
mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

Docker y docker-compose
-----------------------
Se provee un `docker-compose.yml` en la raíz que construye y arranca todos los microservicios y las bases de datos
PostgreSQL necesarias. El compose expone por defecto los siguientes puertos en el host (útil para desarrollo):

- gateway: 8080
- servicio-flota: 8081
- servicio-logistica: 8082
- servicio-solicitudes: 8083
- servicio-tarifas: 8084
- Postgres (bd-flota): 5432 en el host (otros DB usan puertos 5433, 5434, 5435 en el host según el `docker-compose.yml`)

Para construir y arrancar todo en background desde la raíz del repositorio:

```cmd
set DISTANCE_MATRIX_API_KEY=TU_API_KEY
docker compose up --build -d
```

Notas importantes:

- `DISTANCE_MATRIX_API_KEY` debe estar definido en el entorno antes de levantar los contenedores (el servicio
  `servicio-logistica` lo utiliza).
- Los servicios exponen healthchecks; el `gateway` depende de que los microservicios estén `healthy` antes de considerar
  operativo el enrutamiento.
- En producción es recomendable eliminar el mapeo de puertos directos de los microservicios (los comentarios
  `# TODO: BORRAR ESTE PUERTO EN PRODUCCION` en `docker-compose.yml`). El gateway es el único que normalmente debe
  exponer un puerto hacia el exterior.

Cómo detener y limpiar (incluye volúmenes de base de datos):

```cmd
docker compose down -v
```

Despliegue / construcción manual de una imagen
--------------------------------------------
Si prefieres construir manualmente la imagen de un servicio (por ejemplo el `api-gateway`):

```cmd
cd api-gateway
mvnw.cmd -DskipTests package
cd ..
docker build -t tp-backend-gateway:local api-gateway
```

Comprobaciones rápidas
----------------------

- Una vez levantado el stack, el gateway debería responder en `http://localhost:8080` y reenviar peticiones a los
  microservicios internos.
- Puedes comprobar el estado de los servicios con sus endpoints de actuator, por ejemplo
  `http://localhost:8081/actuator/health`.

Consejos y siguientes pasos
--------------------------

- Revisa `application-docker.yml` en cada módulo: esas configuraciones están pensadas para ejecución dentro de
  contenedores.
- Para desarrollo local rápido usa los perfiles `local` y H2; para pruebas integradas con datos persistentes usa
  `docker-compose` con las bases PostgreSQL.

Swagger / OpenAPI
------------------
Este proyecto usa `springdoc` en los microservicios para exponer documentación OpenAPI y una interfaz Swagger UI.
Encontré dependencias de `springdoc-openapi-starter-webmvc-ui` en los módulos:

- `servicio-flota`
- `servicio-logistica`
- `servicio-solicitudes`
- `servicio-tarifas`

URLs típicas (cuando se ejecuta cada servicio en el host con los puertos del `docker-compose.yml`):

- Swagger UI (navegador):
    - `http://localhost:8081/swagger-ui/index.html`  (servicio-flota)
    - `http://localhost:8082/swagger-ui/index.html`  (servicio-logistica)
    - `http://localhost:8083/swagger-ui/index.html`  (servicio-solicitudes)
    - `http://localhost:8084/swagger-ui/index.html`  (servicio-tarifas)

- OpenAPI JSON (para integraciones o agregadores):
    - `http://localhost:8081/v3/api-docs`  (servicio-flota)
    - `http://localhost:8082/v3/api-docs`  (servicio-logistica)
    - `http://localhost:8083/v3/api-docs`  (servicio-solicitudes)
    - `http://localhost:8084/v3/api-docs`  (servicio-tarifas)

Notas sobre el `api-gateway`:

- El `api-gateway` ahora incluye Swagger UI en su configuración y expone una interfaz consolidada en
  `http://localhost:8080/swagger-ui/index.html` cuando el gateway está levantado.
- Para desarrollo podés usar la UI consolidada del gateway o acceder directamente a la Swagger UI de cada servicio para
  ver documentación y ejemplos específicos de cada microservicio.
- No se agregaron proxies adicionales en la documentación ni en la configuración del README (según lo solicitado).

Consejos rápidos

- Si un servicio está protegido o cambia el contexto, revisá `application-*.yml` para confirmar la ruta base y si
  `springdoc` está configurado para exponer `/v3/api-docs` y `/swagger-ui`.
- Para automatizar una vista consolidada desde el gateway, el proyecto ya tiene `springdoc` en el módulo del gateway; en
  caso de necesitar ajustes (por ejemplo agrupar APIs o renombrar context-paths) revisá la clase de configuración de
  `springdoc` en `api-gateway`.

Keycloak (Autenticación y usuarios)
-----------------------------------
Este proyecto incluye un archivo de configuración para Keycloak (`realm-tp-backend.json`) pensado para importar un realm
con roles, usuarios y un cliente de prueba. A continuación se describen los elementos principales y cómo usarlo en
desarrollo.

Qué incluye el realm

- Realm: `tp-backend`.
- Cliente: `tp-backend-client` (openid-connect, cliente público, permite el grant de password/direct access).
- Roles (realm y client roles) principales:
    - `ADMINISTRADOR` — Acceso total a la plataforma y gestión de usuarios.
    - `CLIENTE` — Registro y seguimiento de solicitudes de transporte.
    - `TRANSPORTISTA` — Registro de inicio y fin de tramos asignados.

Usuarios incluidos (credenciales por defecto para desarrollo):

- admin1 / admin1 — rol: `ADMINISTRADOR`
- cliente1 / cliente1 — rol: `CLIENTE`
- transportista1 / transportista1 — rol: `TRANSPORTISTA`

Nota: el `realm-tp-backend.json` es la fuente de verdad de estos usuarios; si lo modificás, actualizalo antes de
importar.

Por qué veías 401s en Docker y qué se corrigió
---------------------------------------------
Síntoma: al levantar el stack con `docker compose up --build -d` las aplicaciones devolvían 401 en llamadas
autenticadas.

Causa común: mismatch entre el claim `iss` del JWT emitido por Keycloak y la propiedad `issuer-uri` que usan las
aplicaciones
para validar tokens. En entornos Docker los servicios validan el `issuer` contra la URL interna del realm (por ejemplo
`http://keycloak:8080/realms/tp-backend`) mientras que Keycloak por defecto puede generar tokens con un `iss` apuntando
a
la URL externa/host (por ejemplo `http://localhost:8085/...`). Cuando `iss` y `issuer-uri` no coinciden, Spring Security
rechaza el token y devuelve 401.

Qué cambié y por qué

- Añadí `KEYCLOAK_FRONTEND_URL=http://keycloak:8080` al servicio `keycloak` en `docker-compose.yml`. Esto fuerza a
  Keycloak
  a generar tokens cuyo `iss` coincida con la URL interna que usan los contenedores (
  `http://keycloak:8080/realms/tp-backend`) y
  resuelve el mismatch.

- Verificá que en `docker-compose.yml` cada servicio tenga la variable de entorno
  `SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI=http://keycloak:8080/realms/tp-backend` (ya está configurada en
  este repositorio). Esa es la URL con la que Spring Security valida el `iss` del token dentro del network de Docker.

Cómo obtener un token para probar (desde el host)
-------------------------------------------------
Una vez levantado Keycloak con el `docker-compose` del repo, la consola estará disponible en el host en
`http://localhost:8085`.
Para pedir un token (grant password) desde el host usá el endpoint del host (puerto 8085):

```cmd
curl -X POST "http://localhost:8085/realms/tp-backend/protocol/openid-connect/token" -H "Content-Type: application/x-www-form-urlencoded" -d "grant_type=password&client_id=tp-backend-client&username=cliente1&password=cliente1"
```

La respuesta contiene `access_token`; usalo así en las llamadas a las APIs:

```cmd
curl -H "Authorization: Bearer <ACCESS_TOKEN>" http://localhost:8083/api/some-endpoint
```

Notas sobre uso en Docker (peticiones entre contenedores)
------------------------------------------------------

- Dentro del network de Docker los servicios resuelven Keycloak como `http://keycloak:8080`. Por eso la variable
  `SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI` en los contenedores apunta a
  `http://keycloak:8080/realms/tp-backend`.
- Cuando generás tokens desde el host (puerto 8085), el token tendrá los mismos claims y seguirá siendo válido porque
  forzamos `KEYCLOAK_FRONTEND_URL` para que el `iss` sea `http://keycloak:8080/realms/tp-backend`.

Dónde están los roles dentro del JWT
-----------------------------------
Dependiendo de cómo se configuró cada servicio, los roles pueden verse en dos sitios del JWT:

- `realm_access.roles` — roles del realm (por ejemplo `ADMINISTRADOR`).
- `resource_access["tp-backend-client"].roles` — roles específicos del cliente `tp-backend-client`.

Los microservicios del proyecto extraen ambos conjuntos de roles en su configuración de seguridad (ver
`SecurityConfig.java`
de cada módulo) y los mapean a autoridades `ROLE_<NOMBRE>`.

Swagger / OpenAPI (resumen)
---------------------------

- Cada microservicio expone su propia Swagger UI y OpenAPI JSON en las URLs estándar cuando corre en los puertos del
  `docker-compose` (ej. `http://localhost:8083/swagger-ui/index.html` y `http://localhost:8083/v3/api-docs`).
- El `api-gateway` también incluye Swagger UI consolidada y la podés ver en
  `http://localhost:8080/swagger-ui/index.html`.

Pruebas rápidas después del cambio
----------------------------------

1) Levantá el stack:

```cmd
set DISTANCE_MATRIX_API_KEY=TU_API_KEY
docker compose up --build -d
```

2) Confirmá que Keycloak está saludable (la consola en `http://localhost:8085`).
3) Pedí un token con `cliente1` (curl mostrado arriba) y probá una llamada autenticada a un endpoint protegido.

Si seguís viendo 401s: comprobá el campo `iss` del token (podés decodificar el JWT en jwt.io o con `jq`/`base64`) y
verificá que coincide con `http://keycloak:8080/realms/tp-backend`.

Buenas prácticas y advertencias
------------------------------

- No despliegues el realm con las contraseñas por defecto en entornos de producción.
- En producción normalmente no exponés los puertos de las bases de datos ni los de los microservicios; dejá sólo el
  gateway expuesto.
