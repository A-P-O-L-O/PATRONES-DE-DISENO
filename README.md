# Sistema de Administración de Alquiler de Vestuario – Los Atuendos

Proyecto desarrollado en **Spring Boot** que permite gestionar el alquiler de prendas para el negocio **Los Atuendos**, incluyendo registro de clientes, empleados, prendas, servicios de alquiler y gestión de lavandería.

El proyecto implementa diversos **patrones de diseño** solicitados en la actividad académica.

---

# Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL 8
- Docker
- Docker Compose
- Maven

---

# Patrones de diseño implementados

## Patrones estructurales

- Adapter
- Bridge
- Composite
- Decorator
- Facade

## Patrones de creación

- Factory
- Builder

---

# Arquitectura del proyecto

```
controller
service
repository
entity
factory
adapter
decorator
bridge
composite
builder
facade
```

---

# Requisitos

Antes de ejecutar el proyecto se debe tener instalado:

- Docker
- Docker Compose

Verificar instalación:

```bash
docker --version
docker compose version
```

---

# Ejecutar el proyecto con Docker

Ubicarse en la raíz del proyecto:

```
los-atuendos/
```

Ejecutar:

```bash
docker compose up --build
```

Esto iniciará:

- Contenedor de **MySQL**
- Contenedor de **Spring Boot**

---

# Servicios disponibles

Aplicación:

```
http://localhost:8080
```

Base de datos:

```
localhost:3306
```

Credenciales MySQL:

```
usuario: root
password: root
database: atuendos
```

---

# Ejemplos de endpoints

Registrar cliente

```
POST /clientes
```

Registrar empleado

```
POST /empleados
```

Registrar prenda

```
POST /prendas
```

Consultar prendas por talla

```
GET /prendas/talla/{talla}
```

Registrar servicio de alquiler

```
POST /alquiler
```

Consultar alquiler por número

```
GET /consultas/alquiler/{numero}
```

Consultar alquiler por fecha

```
GET /consultas/fecha/{fecha}
```

---

# Levantar servicios en segundo plano

```bash
docker compose up -d
```

---

# Detener servicios

```bash
docker compose down
```

---