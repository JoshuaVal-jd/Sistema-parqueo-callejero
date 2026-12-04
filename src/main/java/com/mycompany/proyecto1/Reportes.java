
package com.mycompany.proyecto1;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 *
 * @author jxdga
 */
public class Reportes {
    
    /**
     *
     * @param fechaInicio
     * @param fechaFin
     */
    public static void guardarIngresosDelParqueoEnPDF(LocalDate fechaInicio, LocalDate fechaFin) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    ArrayList<String> ingresosPago = Proyecto1.getParqueo().getIngresosPago();

    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Ingresos de Dinero.pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Escribir encabezado del reporte en el PDF
        document.add(new Paragraph("Reporte de Ingresos de Parqueo"));
        document.add(new Paragraph("Periodo: " + fechaInicio + " a " + fechaFin));
        document.add(new Paragraph("----------------------------------------"));

        double totalGeneral = 0;
        boolean registroEncontrado = false;

        // Recorrer el arreglo de ingresosPago
        for (String ingreso : ingresosPago) {
            String[] partes = ingreso.split(",");
            String fechaParte = partes[0].split("Dia: ")[1].trim(); // Extraer la fecha
            
            // Parsear la fecha del ingreso
            LocalDate fechaIngreso = LocalDate.parse(fechaParte, formatter);

            // Verificar si la fecha está dentro del rango solicitado
            if ((fechaIngreso.isEqual(fechaInicio) || fechaIngreso.isAfter(fechaInicio)) &&
                (fechaIngreso.isEqual(fechaFin) || fechaIngreso.isBefore(fechaFin))) {

                // Escribir el ingreso en el PDF
                document.add(new Paragraph(ingreso));

                // Extraer el pago y sumarlo al total general
                String pagoParte = partes[2].split("se pago: ")[1].trim();
                totalGeneral += Double.parseDouble(pagoParte);

                registroEncontrado = true;
            }
        }

        // Verificar si no se encontró ningún ingreso
        if (!registroEncontrado) {
            document.add(new Paragraph("No se encontraron ingresos en el periodo especificado."));
        }

        // Escribir el total general al final del reporte
        document.add(new Paragraph("----------------------------------------"));
        document.add(new Paragraph("Total General de Ingresos: $" + totalGeneral));

        // Cerrar el documento
        document.close();
        System.out.println("Ingresos guardados exitosamente en el archivo PDF: Ingresos de Dinero.pdf");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    /**
     *
     * @param fechaInicio
     * @param fechaFin
     */
    public static void guardarMultasEnPDF(LocalDate fechaInicio, LocalDate fechaFin) {
        ArrayList<String> historialMultas=Proyecto1.getParqueo().getHistorialMultas();
        try {
            // Crear el PdfWriter
            PdfWriter writer = new PdfWriter("Ingresos De Multas.pdf");
            
            // Crear el PdfDocument
            PdfDocument pdf = new PdfDocument(writer);
            
            // Crear el Document de iText para escribir en el PDF
            Document document = new Document(pdf);
            
            // Formato de fecha que usas en las multas
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            
            double totalGeneral = 0;
            boolean registroEncontrado = false;
            
            // Escribir encabezado del reporte en el PDF
            document.add(new Paragraph("Reporte de Ingresos por Multas"));
            document.add(new Paragraph("Periodo: " + fechaInicio + " a " + fechaFin));
            document.add(new Paragraph("----------------------------------------"));
            
            // Recorrer la lista de multas
            for (String multa : historialMultas) {
                // Ejemplo de formato de multa: "Multa: 2024-10-01 - Monto: 50.0"
                String[] partes = multa.split(" - Monto: ");
                LocalDate fechaMulta = LocalDate.parse(partes[0].substring(7), formatter); // Obtener fecha de la multa
                double montoMulta = Double.parseDouble(partes[1]); // Obtener el monto de la multa
                
                // Verificar si la fecha está dentro del rango solicitado
                if ((fechaMulta.isEqual(fechaInicio) || fechaMulta.isAfter(fechaInicio)) && 
                    (fechaMulta.isEqual(fechaFin) || fechaMulta.isBefore(fechaFin))) {
                    
                    // Escribir la multa en el PDF
                    document.add(new Paragraph("Fecha: " + fechaMulta + " - Ingresos: " + montoMulta));
                    
                    // Sumar el monto al total general
                    totalGeneral += montoMulta;
                    registroEncontrado = true;
                }
            }

            if (!registroEncontrado) {
                document.add(new Paragraph("No se encontraron multas en el periodo especificado."));
            }

            // Escribir el total general al final
            document.add(new Paragraph("----------------------------------------"));
            document.add(new Paragraph("Total General: " + totalGeneral));
            
            // Cerrar el documento
            document.close();
            
            System.out.println("Reporte de multas generado en PDF: Ingresos de Dinero.pdf");
            
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    /**
     *
     * @param estado
     */
    public static void guardarEspaciosEnPDF(String estado) {
    ArrayList<Espacios> espacios = Proyecto1.getParqueo().getEspacios(); // Cargar la lista de espacios

    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Espacios de Parqueo.pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Reporte de Espacios de Parqueo"));

        int totalEspacios = espacios.size();
        int espaciosOcupados = 0;
        int espaciosLibres = 0;
        boolean registroEncontrado = false; // Indicador para saber si se encontró algún registro

        // Recorrer la lista de espacios
        for (Espacios espacio : espacios) {
            boolean disponible = espacio.getDisponible();
            String infoEspacio = "ID de espacio: " + espacio.getIdEspacio();

            if (estado.equals("todos")) {
                infoEspacio += ", Disponible: " + disponible;
                if (!disponible) {
                    infoEspacio += ", Placa: " + espacio.getPlaca() +
                                   ", Costo: " + espacio.getPago() +
                                   ", Tiempo reservado: " + espacio.getTiempo() +
                                   " minutos, Hora de parqueo: " + espacio.getHora();
                    espaciosOcupados++;
                } else {
                    espaciosLibres++;
                }
                document.add(new Paragraph(infoEspacio));
                registroEncontrado = true; // Se encontró al menos un registro
            } else if (estado.equals("ocupados") && !disponible) {
                infoEspacio += ", Placa: " + espacio.getPlaca() +
                               ", Costo: " + espacio.getPago() +
                               ", Tiempo reservado: " + espacio.getTiempo() +
                               " minutos, Hora de parqueo: " + espacio.getHora();
                document.add(new Paragraph(infoEspacio));
                espaciosOcupados++;
                registroEncontrado = true;
            } else if (estado.equals("vacios") && disponible) {
                infoEspacio += " - Disponible";
                document.add(new Paragraph(infoEspacio));
                espaciosLibres++;
                registroEncontrado = true;
            }
        }

        // Si no se encontró ningún registro, mostrar mensaje
        if (!registroEncontrado) {
            document.add(new Paragraph("No se encontraron espacios en el estado solicitado."));
        }

        // Agregar total de espacios
        document.add(new Paragraph("\nTotal de espacios: " + totalEspacios));
        document.add(new Paragraph("Espacios ocupados: " + espaciosOcupados));
        document.add(new Paragraph("Espacios libres: " + (totalEspacios - espaciosOcupados)));

        // Cerrar el documento
        document.close();
        System.out.println("Reporte guardado exitosamente en el archivo PDF.");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    /**
     *
     * @param fechaInicio
     * @param fechaFin
     */
    public static void guardarHistorialEspaciosEnPDF(LocalDate fechaInicio, LocalDate fechaFin) {
    ArrayList<Espacios> espacios = Proyecto1.getParqueo().getEspacios(); // Cargar la lista de espacios

    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Historial de Espacios Usados.pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Historial de Espacios Usados"));
        document.add(new Paragraph("Periodo: " + fechaInicio + " a " + fechaFin));
        document.add(new Paragraph("----------------------------------------"));

        // Formateador de fechas
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        double totalCosto = 0;
        boolean registroEncontrado = false;

        // Ordenar los espacios usados por fecha (descendente)
        ArrayList<String> historialUsos = new ArrayList<>();

        // Recorrer la lista de espacios
        for (Espacios espacio : espacios) {
            ArrayList<String> listaUso = espacio.listaUso; // Suponiendo que listaUso almacena los datos de uso

            for (String uso : listaUso) {
                String[] partes = uso.split(","); // Suponiendo que el formato es conocido
                LocalDate fechaUso = LocalDate.parse(partes[0], formatter);
                int costo = Integer.parseInt(partes[1].split(": ")[1].trim());
                int tiempo = Integer.parseInt(partes[2].split(": ")[1].trim());

                if ((fechaUso.isEqual(fechaInicio) || fechaUso.isAfter(fechaInicio)) &&
                    (fechaUso.isEqual(fechaFin) || fechaUso.isBefore(fechaFin))) {

                    String infoUso = "Fecha: " + fechaUso +
                                     ", Espacio ID: " + espacio.getIdEspacio() +
                                     ", Costo: " + costo +
                                     ", Tiempo reservado: " + tiempo + " minutos";

                    historialUsos.add(infoUso);
                    totalCosto += costo;
                    registroEncontrado = true;
                }
            }
        }

        if (!registroEncontrado) {
            document.add(new Paragraph("No se encontraron registros de espacios usados en el periodo especificado."));
        } else {
            // Ordenar el historial por fecha en orden descendente
            historialUsos.sort((uso1, uso2) -> {
                LocalDate fecha1 = LocalDate.parse(uso1.split(",")[0].split(": ")[1].trim(), formatter);
                LocalDate fecha2 = LocalDate.parse(uso2.split(",")[0].split(": ")[1].trim(), formatter);
                return fecha2.compareTo(fecha1); // Orden descendente
            });

            // Agregar el historial al documento PDF
            for (String uso : historialUsos) {
                document.add(new Paragraph(uso));
            }

            // Agregar total de costo
            document.add(new Paragraph("----------------------------------------"));
            document.add(new Paragraph("Total de Costo: " + totalCosto));
        }

        // Cerrar el documento
        document.close();
        System.out.println("Historial guardado exitosamente en el archivo PDF.");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    /**
     *
     * @param fechaInicio
     * @param fechaFin
     */
    public static void guardarHistorialMultasEnPDF(LocalDate fechaInicio, LocalDate fechaFin) {
    ArrayList<String> multas = Proyecto1.getParqueo().getHistorialMultas();
    
    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Historial de Multas.pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Historial de Multas"));
        
        // Formateador de fechas
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        ArrayList<String> historialMultasFiltrado = new ArrayList<>();
        
        // Recorrer la lista de multas
        for (String multa : multas) {
            // Suponiendo que el formato de la multa es "Multa: fecha - Monto: cantidad"
            String[] partes = multa.split(" - ");
            String fechaHoraStr = partes[0].split(": ")[1].trim(); // Extraer la fecha
            LocalDate fechaMulta = LocalDate.parse(fechaHoraStr.split(" ")[0], formatter); // Asumimos que la fecha es la primera parte de la cadena

            if ((fechaMulta.isEqual(fechaInicio) || fechaMulta.isAfter(fechaInicio)) &&
                (fechaMulta.isEqual(fechaFin) || fechaMulta.isBefore(fechaFin))) {
                // Agregar las multas dentro del período al historial
                historialMultasFiltrado.add(multa);
            }
        }

        // Si no se encontraron multas en el período
        if (historialMultasFiltrado.isEmpty()) {
            document.add(new Paragraph("No se encontraron multas en el periodo especificado."));
        } else {
            // Ordenar el historial por fecha en orden descendente
            historialMultasFiltrado.sort((multa1, multa2) -> {
                LocalDate fecha1 = LocalDate.parse(multa1.split(" - ")[0].split(": ")[1].trim().split(" ")[0], formatter);
                LocalDate fecha2 = LocalDate.parse(multa2.split(" - ")[0].split(": ")[1].trim().split(" ")[0], formatter);
                return fecha2.compareTo(fecha1); // Orden descendente
            });

            // Agregar el historial al documento PDF
            for (String multa : historialMultasFiltrado) {
                document.add(new Paragraph(multa));
            }
        }

        // Cerrar el documento
        document.close();
        System.out.println("Historial de multas guardado exitosamente en el archivo PDF.");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    /**
     *
     * @param idEspacio
     * @param fechaInicio
     * @param fechaFin
     */
    public static void generarEstadisticasEspacio(int idEspacio, LocalDate fechaInicio, LocalDate fechaFin) {
    ArrayList<Espacios> espacios = Proyecto1.getParqueo().getEspacios();
    
    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Estadisticas_Espacio_" + idEspacio + ".pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Estadísticas de Uso para el Espacio #" + idEspacio));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Espacios espacio : espacios) {
            if (espacio.getIdEspacio() == idEspacio) {
                document.add(new Paragraph("Espacio ID: " + idEspacio));

                for (LocalDate fecha = fechaInicio; !fecha.isAfter(fechaFin); fecha = fecha.plusDays(1)) {
                    // Calcular estadísticas para cada día
                    calcularEstadisticasPorDia(document, espacio, fecha);
                }
            }
        }

        document.close();
        System.out.println("Estadísticas guardadas exitosamente en el archivo PDF.");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    /**
     *
     * @param idEspacioInicio
     * @param idEspacioFin
     * @param fechaInicio
     * @param fechaFin
     */
    public static void generarEstadisticasRangoEspacios(int idEspacioInicio, int idEspacioFin, LocalDate fechaInicio, LocalDate fechaFin) {
    ArrayList<Espacios> espacios = Proyecto1.getParqueo().getEspacios();

    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Estadisticas_Rango_Espacios_" + idEspacioInicio + "_a_" + idEspacioFin + ".pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Estadísticas de Uso para el Rango de Espacios #" + idEspacioInicio + " a #" + idEspacioFin));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Espacios espacio : espacios) {
            if (espacio.getIdEspacio() >= idEspacioInicio && espacio.getIdEspacio() <= idEspacioFin) {
                document.add(new Paragraph("Espacio ID: " + espacio.getIdEspacio()));

                for (LocalDate fecha = fechaInicio; !fecha.isAfter(fechaFin); fecha = fecha.plusDays(1)) {
                    // Calcular estadísticas para cada día
                    calcularEstadisticasPorDia(document, espacio, fecha);
                }
            }
        }

        document.close();
        System.out.println("Estadísticas guardadas exitosamente en el archivo PDF.");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    /**
     *
     * @param fechaInicio
     * @param fechaFin
     */
    public static void generarEstadisticasTodosLosEspacios(LocalDate fechaInicio, LocalDate fechaFin) {
    ArrayList<Espacios> espacios = Proyecto1.getParqueo().getEspacios();

    try {
        // Crear un escritor de PDF
        PdfWriter writer = new PdfWriter("Estadisticas_Todos_Los_Espacios.pdf");
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Estadísticas de Uso para Todos los Espacios"));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Espacios espacio : espacios) {
            document.add(new Paragraph("Espacio ID: " + espacio.getIdEspacio()));

            for (LocalDate fecha = fechaInicio; !fecha.isAfter(fechaFin); fecha = fecha.plusDays(1)) {
                // Calcular estadísticas para cada día
                calcularEstadisticasPorDia(document, espacio, fecha);
            }
        }

        document.close();
        System.out.println("Estadísticas guardadas exitosamente en el archivo PDF.");

    } catch (FileNotFoundException e) {
        System.out.println("Error al crear el archivo PDF: " + e.getMessage());
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    private static void calcularEstadisticasPorDia(Document document, Espacios espacio, LocalDate fecha) {
    // Considerar 24 horas como el período total
    int totalHoras = 24;

    // Determinar las horas ocupadas y vacías
    long horasOcupadas = espacio.tiempoParqueado(espacio.getHora()) / 60; // Asumimos que 'tiempoParqueado' retorna el tiempo en minutos
    long horasVacias = totalHoras - horasOcupadas;

    // Calcular porcentajes
    double porcentajeOcupado = ((double) horasOcupadas / totalHoras) * 100;
    double porcentajeVacio = ((double) horasVacias / totalHoras) * 100;

    // Verificar si hay datos de uso
    if (horasOcupadas > 0) {
        // Añadir la información de ese día al documento PDF
        document.add(new Paragraph("Fecha: " + fecha));
        document.add(new Paragraph("Horas Ocupadas: " + horasOcupadas + " (" + String.format("%.2f", porcentajeOcupado) + "%)"));
        document.add(new Paragraph("Horas Vacías: " + horasVacias + " (" + String.format("%.2f", porcentajeVacio) + "%)"));
        document.add(new Paragraph("----------------------"));
    } else {
        // Si no hay datos, guardar en un PDF que indique que no hay información
        guardarNoDatosEstadisticas(espacio.getIdEspacio(), fecha);
    }
    }

// Método para guardar un PDF cuando no hay datos disponibles
    private static void guardarNoDatosEstadisticas(int idEspacio, LocalDate fecha) {
    try {
        // Crear el PdfWriter
        PdfWriter writer = new PdfWriter("Estadisticas_No_Datos_Espacio_" + idEspacio + ".pdf");
        
        // Crear el PdfDocument
        PdfDocument pdf = new PdfDocument(writer);
        
        // Crear el Document de iText para escribir en el PDF
        Document document = new Document(pdf);
        
        // Escribir encabezado del reporte en el PDF
        document.add(new Paragraph("Reporte de Estadísticas"));
        document.add(new Paragraph("Espacio #: " + idEspacio));
        document.add(new Paragraph("Fecha: " + fecha));
        document.add(new Paragraph("----------------------------------------"));
        document.add(new Paragraph("No se encontraron datos de uso para este espacio en la fecha indicada."));
        
        // Cerrar el documento
        document.close();
        
        System.out.println("Reporte de estadísticas generado en PDF: Estadisticas_No_Datos_Espacio_" + idEspacio + ".pdf");
        
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }
    }

    /**
     *
     */
    public static void guardarParqueosDisponiblesEnPDF() {
    // Obtener la lista de espacios desde la clase Proyecto1
    ArrayList<Espacios> listaEspacios = Proyecto1.getParqueo().getEspacios();
    
    try {
        // Crear el PdfWriter
        PdfWriter writer = new PdfWriter("Parqueos_Disponibles.pdf");
        
        // Crear el PdfDocument
        PdfDocument pdf = new PdfDocument(writer);
        
        // Crear el Document de iText para escribir en el PDF
        Document document = new Document(pdf);
        
        // Añadir el título al documento
        document.add(new Paragraph("Reporte de Parqueos Disponibles"));
        document.add(new Paragraph("----------------------------------------"));
        
        boolean hayDisponibles = false;
        
        // Recorrer la lista de espacios y buscar los disponibles
        for (Espacios espacio : listaEspacios) {
            if (espacio.getDisponible()) { // Asumiendo que existe el método isDisponible()
                // Añadir los datos del espacio disponible al PDF
                document.add(new Paragraph("ID del Espacio: " + espacio.getIdEspacio()));
                document.add(new Paragraph("Placa de Carro: " + (espacio.getPlaca().isEmpty() ? "N/A" : espacio.getPlaca())));
                document.add(new Paragraph("Tiempo de uso: " + espacio.getTiempo()));
                document.add(new Paragraph("----------------------------------------"));
                hayDisponibles = true;
            }
        }
        
        // Verificar si no se encontró ningún espacio disponible
        if (!hayDisponibles) {
            document.add(new Paragraph("No hay espacios disponibles en este momento."));
        }

        // Cerrar el documento
        document.close();
        
        System.out.println("Reporte de parqueos disponibles generado en PDF: Parqueos_Disponibles.pdf");
        
    } catch (FileNotFoundException e) {
        e.printStackTrace();
        
    }
    }
    
    /**
     *
     * @param usuario
     */
    public static void guardarHistorialUsuarioEnPDF(Usuario usuario) {
    // Obtener el historial de pagos del usuario
    ArrayList<String> historialPagos = usuario.getHistorial();
    
    try {
        // Crear el PdfWriter
        PdfWriter writer = new PdfWriter("Historial_Espacios_Usados.pdf");
        
        // Crear el PdfDocument
        PdfDocument pdf = new PdfDocument(writer);
        
        // Crear el Document de iText para escribir en el PDF
        Document document = new Document(pdf);
        
        // Añadir el título al documento
        document.add(new Paragraph("Historial de Espacios Usados por el Usuario"));
        document.add(new Paragraph("Usuario: " + usuario.getNombre() + " " + usuario.getApellido()));
        document.add(new Paragraph("ID Usuario: " + usuario.getId()));
        document.add(new Paragraph("----------------------------------------"));
        
        // Verificar si el usuario tiene historial
        if (historialPagos.isEmpty()) {
            document.add(new Paragraph("No se encontraron registros de espacios usados para este usuario."));
        } else {
            // Ordenar los pagos en orden descendente por fecha
            historialPagos.sort((pago1, pago2) -> {
                // Extraer las fechas de los pagos (Asumimos que el formato es "Dia: yyyy-mm-dd")
                String fecha1 = pago1.split(",")[0].substring(5); // Obtener la parte "yyyy-mm-dd" de la primera cadena
                String fecha2 = pago2.split(",")[0].substring(5); // Obtener la parte "yyyy-mm-dd" de la segunda cadena
                LocalDate fechaPago1 = LocalDate.parse(fecha1);
                LocalDate fechaPago2 = LocalDate.parse(fecha2);
                return fechaPago2.compareTo(fechaPago1); // Ordenar en forma descendente
            });
            
            // Recorrer el historial del usuario y añadir cada registro al PDF
            for (String registro : historialPagos) {
                document.add(new Paragraph(registro));
                document.add(new Paragraph("----------------------------------------"));
            }
        }

        // Cerrar el documento
        document.close();
        
        System.out.println("Historial de espacios usados generado en PDF: Historial_Espacios_Usados.pdf");
        
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }
    }

    /**
     *
     * @param usuario
     */
    public static void guardarHistorialMultasUsuarioEnPDF(Usuario usuario) {
    // Obtener el historial de multas del usuario
    ArrayList<String> historialMultas = usuario.getMultas();
    
    try {
        // Crear el PdfWriter
        PdfWriter writer = new PdfWriter("Historial_Multas_Usuario.pdf");
        
        // Crear el PdfDocument
        PdfDocument pdf = new PdfDocument(writer);
        
        // Crear el Document de iText para escribir en el PDF
        Document document = new Document(pdf);
        
        // Añadir el título al documento
        document.add(new Paragraph("Historial de Multas del Usuario"));
        document.add(new Paragraph("Usuario: " + usuario.getNombre() + " " + usuario.getApellido()));
        document.add(new Paragraph("ID Usuario: " + usuario.getId()));
        document.add(new Paragraph("----------------------------------------"));
        
        // Verificar si el usuario tiene historial de multas
        if (historialMultas.isEmpty()) {
            document.add(new Paragraph("No se encontraron multas para este usuario."));
        } else {
            // Ordenar las multas en orden descendente por fecha
            historialMultas.sort((multa1, multa2) -> {
                // Extraer las fechas de las multas (Asumimos que el formato es "Multa: yyyy-mm-dd hh:mm:ss - Monto: X")
                String fecha1 = multa1.split(" - Monto: ")[0].substring(7); // Obtener la parte de la fecha y hora "yyyy-mm-dd hh:mm:ss"
                String fecha2 = multa2.split(" - Monto: ")[0].substring(7);
                LocalDateTime fechaMulta1 = LocalDateTime.parse(fecha1, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                LocalDateTime fechaMulta2 = LocalDateTime.parse(fecha2, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                return fechaMulta2.compareTo(fechaMulta1); // Ordenar en forma descendente
            });
            
            // Recorrer el historial de multas del usuario y añadir cada registro al PDF
            for (String multa : historialMultas) {
                document.add(new Paragraph(multa));
                document.add(new Paragraph("----------------------------------------"));
            }
        }

        // Cerrar el documento
        document.close();
        
        System.out.println("Historial de multas generado en PDF: Historial_Multas_Usuario.pdf");
        
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }
    }
    
    /**
     *
     * @param inspector
     * @param fechaInicio
     * @param fechaFin
     */
    public static void guardarHistorialMultasInspectorEnPDF(Inspector inspector, LocalDate fechaInicio, LocalDate fechaFin) {
    // Obtener el historial de multas del inspector
    ArrayList<String> historialMultas = inspector.getMultas();

    try {
        // Crear el PdfWriter
        PdfWriter writer = new PdfWriter("Historial_Multas_Inspector.pdf");

        // Crear el PdfDocument
        PdfDocument pdf = new PdfDocument(writer);

        // Crear el Document de iText para escribir en el PDF
        Document document = new Document(pdf);

        // Añadir el título al documento
        document.add(new Paragraph("Historial de Multas del Inspector"));
        document.add(new Paragraph("Inspector: " + inspector.getNombre() + " " + inspector.getApellido()));
        document.add(new Paragraph("ID Inspector: " + inspector.getId()));
        document.add(new Paragraph("Período: " + fechaInicio.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " a " +
                                   fechaFin.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))));
        document.add(new Paragraph("----------------------------------------"));

        // Filtrar y ordenar las multas en el período especificado
        ArrayList<String> multasFiltradas = new ArrayList<>();

        for (String multa : historialMultas) {
            // Extraer la fecha de la multa
            String fechaStr = multa.split(" - Monto: ")[0].substring(7); // Asumiendo formato "Multa: yyyy-mm-dd"
            LocalDate fechaMulta = LocalDate.parse(fechaStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            // Comprobar si la multa está dentro del rango de fechas
            if (!fechaMulta.isBefore(fechaInicio) && !fechaMulta.isAfter(fechaFin)) {
                multasFiltradas.add(multa);
            }
        }

        // Verificar si se encontraron multas en el período
        if (multasFiltradas.isEmpty()) {
            document.add(new Paragraph("No se encontraron multas para este inspector en el período indicado."));
        } else {
            // Ordenar las multas en orden descendente por fecha
            multasFiltradas.sort((multa1, multa2) -> {
                String fecha1 = multa1.split(" - Monto: ")[0].substring(7);
                String fecha2 = multa2.split(" - Monto: ")[0].substring(7);
                LocalDate fechaMulta1 = LocalDate.parse(fecha1, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                LocalDate fechaMulta2 = LocalDate.parse(fecha2, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                return fechaMulta2.compareTo(fechaMulta1);
            });

            // Recorrer el historial de multas filtradas y añadir cada registro al PDF
            for (String multa : multasFiltradas) {
                document.add(new Paragraph(multa));
                document.add(new Paragraph("----------------------------------------"));
            }
        }

        // Cerrar el documento
        document.close();

        System.out.println("Historial de multas generado en PDF: Historial_Multas_Inspector.pdf");

    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }
    }

}
