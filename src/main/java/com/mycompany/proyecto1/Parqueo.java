
package com.mycompany.proyecto1;
import java.util.ArrayList;
import java.io.Serializable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 *
 * @author jxdga
 */
public class Parqueo implements Serializable{
    private static final long serialVersionUID = 1L;
    String nombre;
    String tiempoEspaciosI;
    String tiempoEspaciosF;
    int precio;
    int tiempoMinimo;
    int multa;
    ArrayList<Espacios> espacios;
    ArrayList<String> ingresosPago;
    ArrayList<String> historialEspaciosUsados;
    ArrayList<String> historialMultas;
    
    /**
     *
     * @param nombre
     * @param tiempoEspaciosI
     * @param tiempoEspaciosF
     * @param precio
     * @param tiempoMinimo
     * @param multa
     */
    public Parqueo(String nombre, String tiempoEspaciosI, String tiempoEspaciosF, int precio, int tiempoMinimo, int multa){
        this.nombre=nombre;
        this.tiempoEspaciosI=tiempoEspaciosI;
        this.tiempoEspaciosF=tiempoEspaciosF;
        this.precio=precio;
        this.tiempoMinimo=tiempoMinimo;
        this.multa=multa;//cuanto se cobra por multa
        espacios = new ArrayList<Espacios>();
        ingresosPago = new ArrayList<String>();
        historialEspaciosUsados = new ArrayList<String>();
        historialMultas = new ArrayList<String>();
    }
    
    // Getters

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @return
     */
    public String getTiempoEspaciosI() {
        return tiempoEspaciosI;
    }

    /**
     *
     * @return
     */
    public String getTiempoEspaciosF() {
        return tiempoEspaciosF;
    }

    /**
     *
     * @return
     */
    public int getPrecio() {
        return precio;
    }

    /**
     *
     * @return
     */
    public int getTiempoMinimo() {
        return tiempoMinimo;
    }

    /**
     *
     * @return
     */
    public int getMulta() {
        return multa;
    }

    /**
     *
     * @return
     */
    public ArrayList<Espacios> getEspacios() {
        return espacios;
    }

    /**
     *
     * @return
     */
    public ArrayList<String> getIngresosPago() {
        return ingresosPago;
    }

    /**
     *
     * @return
     */
    public ArrayList<String> getHistorialEspaciosUsados() {
        return historialEspaciosUsados;
    }

    /**
     *
     * @return
     */
    public ArrayList<String> getHistorialMultas() {
        return historialMultas;
    }

    // Setters

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @param tiempoEspacios
     */
    public void setTiempoEspaciosI(String tiempoEspacios) {
        this.tiempoEspaciosI = tiempoEspacios;
    }

    /**
     *
     * @param tiempoEspacios
     */
    public void setTiempoEspaciosF(String tiempoEspacios) {
        this.tiempoEspaciosF = tiempoEspacios;
    }

    /**
     *
     * @param precio
     */
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    /**
     *
     * @param tiempoMinimo
     */
    public void setTiempoMinimo(int tiempoMinimo) {
        this.tiempoMinimo = tiempoMinimo;
    }

    /**
     *
     * @param multa
     */
    public void setMulta(int multa) {
        this.multa = multa;
    }

    /**
     *
     * @param espacios
     */
    public void setEspacios(ArrayList<Espacios> espacios) {
        this.espacios = espacios;
    }

    /**
     *
     * @param ingresosPago
     */
    public void setIngresosPago(ArrayList<String> ingresosPago) {
        this.ingresosPago = ingresosPago;
    }

    /**
     *
     * @param historialEspaciosUsados
     */
    public void setHistorialEspaciosUsados(ArrayList<String> historialEspaciosUsados) {
        this.historialEspaciosUsados = historialEspaciosUsados;
    }

    /**
     *
     * @param historialMultas
     */
    public void setHistorialMultas(ArrayList<String> historialMultas) {
        this.historialMultas = historialMultas;
    }
    
    /**
     *
     * @param espacio
     */
    public void agregarEspacio(Espacios espacio) {
        for (int i = 0; i < espacios.size(); i++) {
            if (espacios.get(i).idEspacio == espacio.idEspacio) {
                return;
            }
        }
        System.out.println("Agregado espacio");
        System.out.println("Disponibilidad: "+espacio.getDisponible());
        espacios.add(espacio);
    }

    /**
     *
     * @param id
     * @return
     */
    public Espacios estaEspacio(int id) {
        for (int i = 0; i < espacios.size(); i++) {
            if (espacios.get(i).idEspacio == id) {
                System.out.println("Espacio si esta");
                return espacios.get(i);
            }
        }
        System.out.println("Espacio no esta");
        return null;
    }

    /**
     *
     * @param a
     */
    public void AgregarPago(String a){
        ingresosPago.add(a);
    }

    /**
     *
     * @param a
     */
    public void AgregarUso(String a){
        historialEspaciosUsados.add(a);
    }

    /**
     *
     * @param idEspacio
     */
    public void eliminarEspacio(int idEspacio) {
        for (int i = 0; i < espacios.size(); i++) {
            if (espacios.get(i).idEspacio == idEspacio) {
                System.out.println("Eliminado espacio");
                espacios.remove(i);
                break;
            }
        }
    }
    
    /**
     *
     */
    public void guardarEnArchivo() {
    try (FileOutputStream fileOut = new FileOutputStream("Configuracion.txt");
         ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
        out.writeObject(this);
        System.out.println("Objeto guardado en Configuracion.txt");
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    
    /**
     *
     * @return
     */
    public String toString(){
     return "Nombre: " + nombre + "\n" + "Tiempo de Espacios: " + tiempoEspaciosI + " am a " + tiempoEspaciosF + " pm.\nPrecio por minuto: " + precio + "\n" + "Tiempo mínimo de pago: " + tiempoMinimo + " minutos\n" + "Multa: " + multa;
    }
    
    
    
    
}
