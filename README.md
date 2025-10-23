# Microservicio de Monitoreo

## Objetivo

Este microservicio tiene como objetivo principal monitorear el estado de los diferentes sistemas de la organización, registrando eventos, ejecutando procedimientos de monitoreo y notificando a los responsables a través de correo electrónico en caso de incidencias.

## Arquitectura

El microservicio está desarrollado siguiendo los principios de la **Arquitectura Hexagonal (Puertos y Adaptadores)**, lo que permite un diseño desacoplado y mantenible. La estructura del proyecto se divide en las siguientes capas:

*   **Application:** Contiene la lógica de negocio principal del microservicio, incluyendo los casos de uso y los servicios de aplicación.
*   **Domain:** Representa el corazón del microservicio, con las entidades, agregados y eventos de dominio.
*   **Infrastructure:** Se encarga de la implementación de los puertos de salida (adaptadores), como la comunicación con la base de datos, servicios externos y la mensajería.

## Tecnologías

*   **Lenguaje:** Java 21
*   **Framework:** Spring Boot 3.5.7
    *   Spring WebFlux para la programación reactiva.
    *   Spring Data JDBC para el acceso a datos.
    *   Spring Security para la autenticación y autorización.
    *   Spring Actuator para la monitorización y gestión del microservicio.
*   **Base de datos:** Oracle
*   **Seguridad:** JSON Web Tokens (JWT)
*   **Herramientas:**
    *   Lombok para reducir el código repetitivo.
    *   MapStruct para el mapeo de objetos.
    *   Maven como gestor de dependencias.

## Principios de Programación Aplicados

*   **SOLID:** Los principios de diseño SOLID se han aplicado para crear un código más limpio, mantenible y extensible.
*   **Inyección de Dependencias (DI):** Se utiliza Spring para gestionar las dependencias entre los componentes del microservicio.
*   **Programación Orientada a Objetos (POO):** El microservicio está diseñado siguiendo los principios de la POO.

## Funcionalidades Principales

*   **Registro de Monitores:** Permite registrar nuevos monitores en el sistema.
*   **Ejecución de Procedimientos de Monitoreo:** Ejecuta los procedimientos de monitoreo definidos para cada sistema.
*   **Generación de Informes:** Genera informes sobre el estado de los sistemas monitoreados.
*   **Notificaciones por Correo Electrónico:** Envía notificaciones por correo electrónico en caso de incidencias.

## Endpoints

(Aquí se pueden documentar los endpoints de la API REST del microservicio)

## Configuración

La configuración del microservicio se encuentra en el archivo `application.properties`.

## Despliegue

(Aquí se pueden incluir las instrucciones para desplegar el microservicio)
