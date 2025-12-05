Movimientos Cuenta Service – Microservicio bancario con Spring Boot y MySQL

Este proyecto consiste en un microservicio REST desarrollado con Spring Boot, Spring Data JPA y MySQL. Permite consultar los movimientos asociados a una cuenta bancaria identificada por su IBAN, aplicando filtros opcionales y devolviendo la información mediante DTOs.

El objetivo del proyecto es practicar diseño de APIs REST, organización por capas, uso de JPA/Hibernate y manejo adecuado de errores.

Características principales

Consulta de movimientos bancarios por IBAN.

Filtros opcionales por fecha, tipo de movimiento y categoría.

Respuesta ordenada cronológicamente.

Arquitectura en capas: controller, service y repository.

Manejo global de excepciones con respuestas normalizadas.

Acceso a datos mediante Spring Data JPA y MySQL.

Conversión de entidades a DTOs para exponer solo la información necesaria.

Código organizado, mantenible y orientado a buenas prácticas.

Tecnologías utilizadas
Tecnología	Descripción
Java 17	Lenguaje principal del proyecto
Spring Boot 3	Framework del microservicio
Spring Data JPA	Acceso a datos
MySQL 8	Base de datos
Hibernate ORM	Mapeo objeto-relacional
Maven	Gestión de dependencias
Lombok	Reducción de código repetitivo
Arquitectura del proyecto
src/main/java/com/bancadigital/movimientos
│
├── controller       → Controladores REST
├── dto              → Clases DTO utilizadas en las respuestas
├── entity           → Entidades JPA (Cliente, Cuenta, Movimiento)
├── exception        → Excepciones personalizadas y handler global
├── repository       → Repositorios JPA
├── servicio         → Interfaces de servicios
└── servicio/impl    → Implementaciones de los servicios

Modelo de datos

El servicio utiliza tres tablas principales:

clientes

cuentas

movimientos

Las entidades incluyen relaciones entre clientes, cuentas y movimientos.
La base de datos se puede generar a partir del script SQL proporcionado en la práctica.

Configuración de la base de datos

Archivo src/main/resources/application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/banco_demo?useSSL=false&serverTimezone=Europe/Madrid
spring.datasource.username=root
spring.datasource.password=****
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect

Endpoints principales
Obtener movimientos por IBAN

Método: GET
Ruta:

/api/cuentas/{iban}/movimientos

Parámetros opcionales
Parámetro	Tipo	Ejemplo	Descripción
fechaDesde	String (yyyy-MM-dd)	2025-11-01	Filtra movimientos desde una fecha
fechaHasta	String (yyyy-MM-dd)	2025-11-30	Filtra movimientos hasta una fecha
tipo	String	DEBITO / CREDITO	Filtrar por tipo de movimiento
categoria	String	NOMINA / RECIBO / COMPRA	Filtrar por categoría

Ejemplo de petición:

GET http://localhost:8080/api/cuentas/ES9820385778983000760236/movimientos


Ejemplo de respuesta:

[
  {
    "idMovimiento": 4,
    "iban": "ES9820385778983000760236",
    "fechaOperacion": "2025-12-01",
    "fechaValor": "2025-12-01",
    "tipo": "DEBITO",
    "categoria": "COMPRA",
    "descripcion": "Gasolina",
    "importe": 45.00
  }
]

Manejo de errores

El proyecto incorpora un manejador global de excepciones que devuelve errores claros y estructurados.

Ejemplo:

{
  "error": "Cuenta no encontrada",
  "codigo": "CUENTA_NO_ENCONTRADA",
  "detalle": "No existe ninguna cuenta con IBAN ES123..."
}

Datos de prueba incluidos

La práctica proporciona un script SQL con:

Clientes de ejemplo

Cuentas asociadas

Movimientos diversos (compras, nóminas, recibos, etc.)

Esto permite probar el microservicio sin añadir datos manualmente.

Cómo ejecutar el proyecto

Clonar el repositorio:

git clone https://github.com/imd3ivid/movimientos-cuenta-service.git


Crear la base de datos ejecutando el script SQL incluido.

Configurar usuario y contraseña de MySQL en application.properties.

Ejecutar la aplicación:

mvn spring-boot:run

Futuras mejoras

Autenticación mediante JWT.

Paginación en las respuestas.

Exportación de movimientos en formatos JSON o CSV.

Tests unitarios y de integración.

Dockerización del microservicio.

Autor

Proyecto desarrollado como práctica de backend para aprender arquitectura de microservicios, diseño de APIs REST y uso de Spring Boot. Contribuciones y sugerencias son bienvenidas.
