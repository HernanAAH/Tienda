Tienda - Microservicios con Spring Cloud

Proyecto backend de una tienda online desarrollado con Java y Spring Boot, utilizando una arquitectura de microservicios. La aplicación está dividida en servicios independientes que se comunican entre sí para gestionar productos, carritos de compra y ventas.

Arquitectura

El proyecto está compuesto por los siguientes servicios:

| Servicio | Puerto | Responsabilidad |
|---|---:|---|
| Eureka Server | 8761 | Registro y descubrimiento de microservicios. |
| API Gateway | 443 | Punto de entrada y enrutamiento de solicitudes. |
| Products | 8081 | Gestión y consulta de productos. |
| Carrito | 8080 | Creación y modificación de carritos de compra. |
| Ventas | 8082 | Registro y consulta de ventas. |

Comunicación entre servicios

- Eureka Server: permite que los microservicios se registren y descubran entre sí.
- API Gateway: utiliza el mecanismo de descubrimiento de servicios para generar rutas basadas en sus identificadores.
- Carrito → Products: utiliza OpenFeign para consultar la información de los productos.
- Ventas → Carrito: utiliza OpenFeign para obtener la información de un carrito.
- Resilience4j: incorpora Circuit Breaker en la operación de registro de ventas para contemplar la indisponibilidad del servicio de carritos.

Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Cloud
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Cloud OpenFeign
- Spring Cloud LoadBalancer
- Spring Data JPA
- Hibernate
- MySQL
- Resilience4j
- Maven
- Lombok

