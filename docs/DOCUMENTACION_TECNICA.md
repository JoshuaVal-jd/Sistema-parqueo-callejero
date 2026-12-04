# Documentación técnica — Parqueos callejeros

## Propósito y alcance

Gestión de estacionamientos públicos mediante tres perfiles de usuario.

## Arquitectura y organización

Parqueo y Espacios representan la configuración y disponibilidad; Tarifas reúne cálculos de cobro; Usuario, Carro, Administrador e Inspector representan entidades. Las clases Frame y Ventana gestionan la interacción Swing. Reportes utiliza iText; RecuperarPin utiliza JavaMail.

## Flujo de ejecución

Configurar el parqueo → registrar espacios y personas → registrar una ocupación → extender o finalizar → consultar reportes.

## Conceptos aplicados

Separación entre entidades y pantallas, POO, serialización, validación de entradas y reportes.

## Ejemplo para revisar el comportamiento

Configurar 10 espacios, tarifa 600 por hora y mínimo de 15 minutos; registrar un vehículo ficticio y comprobar disponibilidad y cobro.

## Límites y verificación

Compilación parcial y pruebas básicas realizadas. Maven, PDF, correo y recorrido completo pendientes.

Para ejecutar el proyecto consulte el [manual](MANUAL.md) y el [README](../README.md).
