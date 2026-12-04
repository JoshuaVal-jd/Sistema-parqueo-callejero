# Manual de uso — Parqueos callejeros

## 1. Primer inicio

Abra el programa siguiendo el README. En el menú principal se muestran Administrador, Usuario, Inspector y Exit. La primera vez debe entrar a Administrador y crear una cuenta. Para los siguientes ingresos se solicita el ID y el PIN. No se incluyen cuentas ya creadas.

## 2. Administrador

- Agregar administrador o inspector: complete nombre (2 a 20 caracteres), apellidos (1 a 40), teléfono de 8 dígitos, correo, dirección (5 a 60), ID único (2 a 25) y PIN de 4 caracteres. En el caso del inspector, complete también el código. Use información ficticia.
- Modificar, Info y Eliminar: busque por el nombre, revise los datos y confirme la acción correspondiente.
- Configuración: indique el nombre del parqueo, hora inicial y final en formato `HH:mm`, precio por hora (entero positivo y par), tiempo mínimo en minutos y costo de multa (entero positivo y par). Presione Actualizar. Ejemplo de prueba: 08:00–18:00, 600 por hora, 15 minutos, multa 2000.
- Agregar Espacio: escriba el primer y último número del rango y presione Insertar Espacios. Ejemplo: 1 a 10.
- Eliminar Espacio: indique el rango de espacios que quiere eliminar. No elimine espacios en uso.
- Reportes: seleccione el tipo de reporte y los filtros de fecha o espacio que se solicitan. Se pueden consultar ingresos de parqueo, multas, disponibilidad, historial y estadísticas. Guardar reporte genera un PDF local.

## 3. Usuario

Registre un usuario desde el apartado correspondiente. Use un nombre, teléfono, correo y dirección de prueba. Los campos de tarjeta son exclusivamente simulados: **1111111111111111**, vencimiento **12/30**, código **123**. No ingrese una tarjeta real. Cree un ID y PIN de cuatro caracteres ficticios.

Para agregar un carro, ingrese las credenciales del usuario, la placa, marca y modelo. Puede eliminarlo o consultar la información con las opciones correspondientes. No repita una placa que ya está registrada.

Para parquear, indique el código de espacio y revise que esté libre. Ingrese la placa registrada y un tiempo igual o mayor al mínimo. Presione Parquear. Para extender una reserva vigente, indique el espacio y el tiempo que quiere agregar. Para desaparcar, revise el espacio e ingrese el ID y PIN del propietario del vehículo; presione Pagar. El cobro es únicamente simulado y se registra localmente. Consulte los reportes de usos y multas desde el menú de usuario.

## 4. Inspector

Registre primero un inspector desde Administrador. Ingrese con sus credenciales. En Revisar Parqueo, indique el código de espacio, ID y PIN. El sistema permite registrar una multa si el tiempo pagado ya se venció; no registra otra multa por la misma ocupación. Consulte los espacios disponibles y el historial de multas desde Reportes.

## 5. Recuperar PIN

La recuperación usa Gmail SMTP (JavaMail), de manera opcional. Configure las variables de entorno `PARKING_SMTP_USER` y `PARKING_SMTP_PASSWORD` antes de arrancar el programa si desea probarla con una cuenta de prueba y permiso para enviar correo. Si no están configuradas o el envío falla, el PIN no cambia. Nunca guarde estas variables en GitHub. No se realizó una prueba de correo real.

## 6. Datos y cierre

Los archivos Configuracion.txt, Administradores.txt, Usuarios.txt e Inspectores.txt se crean al guardar. Aunque tienen extensión TXT, contienen objetos Java serializados. Los archivos de datos y los reportes PDF se excluyen de Git. No comparta datos reales ni archivos de procedencia desconocida.

## 7. Comprobación antes de publicar

Ejecute con una cuenta de demostración: creación de administrador, configuración, alta de espacios, alta de usuario y carro, parqueo, extensión, salida, inspector y generación de PDF. Cierre y vuelva a abrir para revisar persistencia. Si hay una falla, no publique una versión como probada hasta corregirla.

La revisión conserva las pantallas Swing y las funciones originales. El modelo de almacenamiento es local, los PIN no están cifrados y no hay pasarela de pagos real. Se conserva ese alcance académico.

### Resultado de la revisión de esta copia

Se ejecutaron correctamente las pruebas básicas de tarifas, duplicados, ocupación, placas y serialización con JDK 21. El menú inicial se mantuvo abierto durante una prueba de arranque de siete segundos sin errores de consola. Para compilar las clases modificadas se usó como referencia la clase Reportes compilada que venía en el archivo original. No se incluyó ese binario en este repositorio. No se pudo ejecutar Maven ni comprobar iText 8, los reportes PDF, el envío de correo ni todas las operaciones de interfaz.

## Ejemplo de comprobación

Configurar 10 espacios, tarifa 600 por hora y mínimo de 15 minutos; registrar un vehículo ficticio y comprobar disponibilidad y cobro.

Para requisitos y comandos de ejecución consulte el [README](../README.md). Para conocer los límites de las pruebas consulte [Pruebas](PRUEBAS.md).
