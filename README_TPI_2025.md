# 🏗️ Trabajo Práctico Integrador – Backend de Aplicaciones 2025

## 📘 Descripción general
El sistema a desarrollar corresponde al backend de una **empresa transportista de contenedores** utilizados para la construcción de viviendas.  
El objetivo es implementar una solución **basada en microservicios**, con buenas prácticas de arquitectura, seguridad y diseño.

El sistema debe permitir **gestionar solicitudes de traslado de contenedores**, los **camiones** que los transportan, los **depósitos** intermedios, las **rutas y tramos** del recorrido, y los **costos estimados y reales**.

---

## 🎯 Alcance funcional
El sistema debe permitir:

- Registrar solicitudes de traslado de contenedores (por parte del cliente).
- Calcular **rutas tentativas** entre origen y destino, pasando por depósitos intermedios.
- Estimar **tiempo y costo de entrega** usando distancias obtenidas de la **API de Google Maps**.
- Asignar rutas y tramos a solicitudes confirmadas.
- Asignar **camiones** a los tramos según su disponibilidad y capacidad.
- Registrar **inicio y fin de tramos** (por el transportista).
- Calcular costos **estimados y reales** de cada tramo y del traslado completo.
- Consultar **estado y ubicación** actual de un contenedor.
- Gestionar datos de **camiones, depósitos, tarifas y clientes**.

---

## 👥 Roles principales
| Rol | Descripción |
|------|--------------|
| **Cliente** | Registra una solicitud y consulta el estado de su contenedor. |
| **Operador / Administrador** | Carga datos maestros, consulta rutas tentativas, asigna rutas, camiones y modifica tarifas. |
| **Transportista** | Ve sus tramos asignados y registra inicio / fin de viaje. |

---

## 🧩 Modelo de datos sugerido
Entidades principales:

- **Depósito**: id, nombre, dirección, coordenadas, costo de estadía diario.  
- **Contenedor**: id, peso, volumen, estado, cliente asociado.  
- **Cliente**: datos personales y de contacto.  
- **Solicitud**: número, contenedor, cliente, costoEstimado, tiempoEstimado, costoFinal, tiempoReal, estado.  
- **Ruta**: solicitud, cantidadTramos, cantidadDepósitos.  
- **Tramo**: origen, destino, tipo, estado, distanciaKm, costoEstimado, costoReal, fechas, camión asignado.  
- **Camión**: dominio, transportista, capacidad peso/volumen, costo/km, consumo/km, disponibilidad.  
- **Tarifa**: parámetros globales (precio del litro, cargo fijo por tramo, etc).

---

## 💰 Cálculo de costos

### Costo **estimado** de un tramo
Usar promedios de camiones aptos (por peso y volumen del contenedor):

```
costoEstimadoTramo =
    cargoGestionPorTramo
  + (costoKmPromedio * distanciaKm)
  + (consumoPromedio * distanciaKm * precioLitro)
  + costoEstadiaEstimado
```

- `costoKmPromedio`: promedio de costo/km de camiones aptos  
- `consumoPromedio`: promedio de consumo/km de camiones aptos  
- `precioLitro`: valor configurado globalmente  
- `costoEstadiaEstimado`: tarifa depósito * días estimados (si aplica)

### Costo **real** de un tramo
Usa los datos del camión asignado y tiempos reales:

```
costoRealTramo =
    cargoGestionPorTramo
  + (costoKmCamion * distanciaKmReal)
  + (consumoCamion * distanciaKmReal * precioLitro)
  + (tarifaDeposito * diasRealesEstadia)
```

---

## 🧱 Arquitectura esperada
- Backend Java con **Spring Boot**.  
- Al menos **dos microservicios** (por ejemplo, `solicitudes` y `rutas/costos`) más un **API Gateway**.  
- **Keycloak** como proveedor de identidad y autorización con tokens JWT.  
- Documentación de la API con **Swagger / OpenAPI**.  
- Logs de operaciones importantes.  
- Despliegue con **Docker Compose**, incluyendo todos los microservicios y Keycloak.

---

## 🌐 API externa
Debe integrarse la **API de Google Maps Directions** (o similar) para obtener la distancia entre coordenadas de:
- Origen → Depósito
- Depósito → Depósito
- Depósito → Destino
- Origen → Destino

---

## 🔐 Seguridad
- Keycloak gestiona usuarios y roles (`cliente`, `operador`, `transportista`).
- Los endpoints deben validar JWT y restringirse según rol.

---

## ✅ Entregables y evaluación

### Entrega inicial
- DER completo con decisiones de base de datos (una o varias).  
- Diseño de microservicios y endpoints (roles y ejemplos de request/response).  
- Diagrama de arquitectura (contenedores y relaciones).  

### Entrega final
- Sistema desplegado con `docker compose`.  
- Colección de pruebas (Postman, Bruno o Thunder Client).  
- Documentación Swagger funcional.  
- Registro de decisiones y desafíos técnicos.  
- Logs verificables.

### Se evaluará:
- Correcta implementación del modelo.  
- Cumplimiento de reglas de negocio.  
- Uso de microservicios, gateway y Keycloak.  
- Consumo real de API externa.  
- Buenas prácticas de diseño y separación de responsabilidades.  
- Validación de datos, manejo de errores y documentación completa.  

---

## 📆 Versión
Versión preliminar del enunciado: **26 de septiembre de 2025**
