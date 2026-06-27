 Documentación del Proyecto HOTELV6 
 .-Las otras versiones se encuentran publica en mi perfil de github en las cuales voy agregando funcionalidades requeridas (Versión 1 es Lost media, incompatibilidades en todos lo que pudiera ser incompatible);
 https://github.com/Silksky/Hotelv2.git
 https://github.com/Silksky/HOTELV3.git
 https://github.com/Silksky/HOTELV4.git
 https://github.com/Silksky/HOTELV5-.git

1. Descripción del contexto o dominio del proyecto

**HOTELV6** es un sistema de gestión hotelera desarrollado bajo una arquitectura de microservicios utilizando **Spring Boot** y **Spring Cloud**. El sistema permite administrar las principales operaciones de un hotel, incluyendo la gestión de huéspedes, habitaciones, reservas, check-in, check-out, servicios adicionales y administración general.

Cada funcionalidad se implementa como un microservicio independiente, lo que facilita la escalabilidad, el mantenimiento y el desarrollo modular. La comunicación entre los servicios se realiza mediante APIs REST y **OpenFeign**, mientras que **Eureka Server** proporciona el descubrimiento y registro automático de los microservicios. El acceso a los servicios se centraliza mediante un **API Gateway**.

La persistencia de datos se implementa utilizando **Spring Data JPA** con **MySQL**, y la documentación de las APIs se genera automáticamente mediante **Swagger/OpenAPI**. Además, el proyecto incorpora pruebas unitarias utilizando **JUnit 5** y **Mockito**.

---

2. Integrantes

Nombre Vicente Meneses Pacheco

---

# 3. Microservicios implementados

| Microservicio    | Descripción                                              |
| ---------------- | -------------------------------------------------------- |
| Eureka Server    | Registro y descubrimiento de microservicios.             |
| API Gateway      | Punto de acceso único para las solicitudes del sistema.  |
| msadmin          | Cuentas con privilegio general del sistema hotelero.     |
| mscheckin        | Gestión del proceso de check-in de huéspedes.            |
| mscheckout       | Gestión del proceso de check-out de huéspedes.           |
| mshabitacion     | Administración de habitaciones.                          |
| mshuesped        | Gestión de huéspedes.                                    |
| msreserva        | Administración de reservas.                              |
| msservicio       | Gestión de servicios adicionales ofrecidos por el hotel. |
| mstipohabitacion | Administración de tipos de habitaciones.                 |

---

# 4. Rutas principales del API Gateway

| Ruta                 | Microservicio    |
| -------------------- | ---------------- |
| `/admin/**`          | msadmin          |
| `/checkin/**`        | mscheckin        |
| `/checkout/**`       | mscheckout       |
| `/habitacion/**`     | mshabitacion     |
| `/huesped/**`        | mshuesped        |
| `/reserva/**`        | msreserva        |
| `/servicio/**`       | msservicio       |
| `/tipohabitacion/**` | mstipohabitacion |

---

# 5. Documentación Swagger

Cada microservicio expone su documentación mediante Swagger/OpenAPI.

| Microservicio    | URL Swagger                                     |
| ---------------- | ----------------------------------------------- |
| msadmin          | `http://localhost:8081/swagger-ui/index.html` |
| mscheckin        | `http://localhost:8082/swagger-ui/index.html` |
| mscheckout       | `http://localhost:8083/swagger-ui/index.html` |
| mshabitacion     | `http://localhost:8084/swagger-ui/index.html` |
| mshuesped        | `http://localhost:8085/swagger-ui/index.html` |
| msreserva        | `http://localhost:8086/swagger-ui/index.html` |
| msservicio       | `http://localhost:8087/swagger-ui/index.html` |
| mstipohabitacion | `http://localhost:8088/swagger-ui/index.html` |

---

6. Tecnologías utilizadas

Lenguaje y Framework

* Java 17
* Spring Boot 4.1.0
* Spring Cloud 2025.1.2

Arquitectura

* Arquitectura de Microservicios
* API Gateway
* Eureka Discovery Server

Persistencia

* Spring Data JPA
* Repository Pattern
* MySQL

Comunicación

* REST API
* OpenFeign

Documentación

* Swagger / OpenAPI (SpringDoc)

Validación

* Spring Validation

Pruebas

* JUnit 5
* Mockito
* Spring Boot Test

Herramientas

* Maven
* Git
* GitHub
* Visual Studio Code

---

7. Dependencias principales

Todos los microservicios (excepto API Gateway) utilizan una configuración base común que incluye:

* Spring Boot Starter Web.
* Spring Boot Starter Data JPA.
* Spring Boot Starter Validation.
* Spring Cloud Netflix Eureka Client.
* MySQL Connector/J.
* Lombok.
* SpringDoc OpenAPI (Swagger).
* Spring Cloud OpenFeign.
* Spring Boot Starter Test (JUnit 5 y Mockito).

---


# 9. Instrucciones básicas de ejecución local

## Requisitos

* Java 17
* Maven 3.9 o superior
* MySQL
* Git

## Pasos para ejecutar el proyecto

1. Primeramente se debe ejecutar Eureka y después Api-Gateway, después los microservicios en orden de cascada.Se crean las tablas en bases de datos preferiblemente hechas a mano en phpmyAdmin

2. Se crean las tablas en bases de datos preferiblemente hechas a mano en phpmyAdmin (XAMPP), al ejecutarse los ms por primera vez, se generará un DataLoader con instanciamientos básicos para probar los ms.

3. El checkin es principalmente el ms más importante junto con reserva, para crear un nuevo CHEKCIN, primero va a usar FeignClient para validar que el huesped exista, que la habitación exista y que el tipo de habitación exista; dentro de el checkin, no se creará automaticamente un checkout ya que El check-in registra el ingreso del huésped al hotel.

El check-out registra la salida efectiva del huésped y el cierre de la estadía.

Aunque en el check-in se conozca una fecha estimada de salida, esa fecha puede cambiar por:

Extensión de la estadía.
Salida anticipada.
Cambios en la reserva.
Cancelaciones o modificaciones.

Por ello, el checkout solo se debe registrar cuando el huésped abandona realmente el hotel.


4. Se pueden probar Checkin, Checkout y Reserva, todos comprueban si; 
"idHabitacion e idHuesped son ingresados en el body.",
"Valida si ya existe un checkout, checkin o reserva creados con el id de huesped o id habitacion, no deben estar registrados en otro checkin, checkout o reserva."
"Valida que el idhuesped, idhabitacion y idtipo de habitación existan, de lo contrario no permite crear el checkout, checkin o reserva."
 
5. Verificar desde Eureka que todos los servicios se encuentren registrados.
6. Acceder a la documentación Swagger de cada microservicio para probar sus endpoints.
7.Verificar el testing de los microservicios


