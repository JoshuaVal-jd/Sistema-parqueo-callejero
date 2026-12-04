# Parqueos callejeros

> Java · Swing · Maven

**Propósito:** Gestión de estacionamientos públicos mediante tres perfiles de usuario.

## Funcionamiento general

Configurar el parqueo → registrar espacios y personas → registrar una ocupación → extender o finalizar → consultar reportes.

## Conocimientos aplicados

Separación entre entidades y pantallas, POO, serialización, validación de entradas y reportes.

## Ejemplo de uso

Configurar 10 espacios, tarifa 600 por hora y mínimo de 15 minutos; registrar un vehículo ficticio y comprobar disponibilidad y cobro.

## Descripción y alcance del proyecto

Este es un programa que desarrollé como proyecto universitario de Programación Orientada a Objetos. La idea fue crear un sistema para manejar los espacios de parqueo en la calle, en el cual se pueda configurar el parqueo, registrar a las personas que lo utilizan y llevar un control del tiempo y los cobros.

El programa se divide en tres apartados: administrador, usuario e inspector. Cada uno cuenta con su propia interfaz y opciones. Los administradores pueden configurar los espacios y consultar reportes, los usuarios pueden registrar sus carros, parquear, agregar tiempo y desaparcar, y los inspectores pueden revisar los espacios y registrar multas.

## Tecnologías

Java, Swing (formularios NetBeans), Maven, serialización de objetos, JavaMail e iText.

## Cómo ejecutarlo

Se ocupa tener Java JDK 21 y Maven instalados. Desde la carpeta del proyecto:

```bash
mvn clean compile
mvn exec:java
```

También se puede abrir el `pom.xml` en NetBeans. El punto de entrada es `com.mycompany.proyecto1.Proyecto1`.

La primera vez se entra al apartado de Administrador para registrar la cuenta inicial y configurar el parqueo. Después se agregan los espacios, los usuarios y los inspectores. Los datos se guardan localmente en la carpeta desde donde se ejecuta el programa; no vienen datos personales incluidos.

[Manual de uso](docs/MANUAL.md)

## Alcance

Es una aplicación académica de escritorio, no un servicio comercial. Los pagos son simulados; no se conecta a un banco. Para registrar usuarios se deben usar exclusivamente los valores ficticios del manual. El correo es opcional y no funciona hasta configurar las variables de entorno. Los PIN y los datos locales siguen siendo parte de una implementación académica y no se deben usar con información real. No se deben abrir archivos de datos de terceros.

La copia se depuró para el portafolio: se retiraron archivos generados y datos, se corrigieron fallos de serialización, cálculo, duplicados y recuperación de PIN. Se compilaron las clases fuente principales salvo Reportes.java (se utilizó su clase compilada original como referencia) con JDK 21 y JavaMail disponible localmente, se ejecutaron las pruebas básicas y se abrió el menú principal en un entorno gráfico de prueba. La compilación completa con Maven, los reportes PDF y el recorrido completo de las ventanas no se pudieron verificar porque no estaban disponibles Maven ni las dependencias iText 8 y no había conexión para descargarlas. Consulte el manual para las pruebas pendientes. Antes de publicar, confirme los derechos sobre el código y las condiciones de uso de iText (AGPL o licencia comercial).

## Pruebas básicas

Para ejecutar las comprobaciones incluidas tras instalar las dependencias:

```bash
mvn test-compile exec:java -Dexec.mainClass=com.mycompany.proyecto1.PruebasBasicas -Dexec.classpathScope=test
```

Estas comprobaciones cubren el cálculo de tarifas, espacios duplicados, estado de ocupación, placas duplicadas y serialización de usuarios, inspectores y configuración. No sustituyen las pruebas de interfaz ni de reportes.

## Documentación complementaria

- [Manual de usuario](docs/MANUAL.md)
- [Documentación técnica](docs/DOCUMENTACION_TECNICA.md)
- [Pruebas y limitaciones](docs/PRUEBAS.md)

**Estado de verificación:** Compilación parcial y pruebas básicas realizadas. Maven, PDF, correo y recorrido completo pendientes.
