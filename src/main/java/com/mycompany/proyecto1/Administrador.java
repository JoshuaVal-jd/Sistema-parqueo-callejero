
package com.mycompany.proyecto1;
import java.io.Serializable;

/**
 *
 * @author jxdga
 */
// Representa al administrador del sistema.
public class Administrador implements Serializable{
    private static final long serialVersionUID = 1L;
    String nombre;
    String apellido;
    int telefono;
    String correo;
    String direccion;
    String fechaIngreso;
    String id;
    String pin;
    
    /**
     *
     * @param nombre
     * @param apellido
     * @param telefono
     * @param correo
     * @param direccion
     * @param fechaIngreso
     * @param id
     * @param pin
     */
    public Administrador(String nombre,String apellido, int telefono, String correo, String direccion, String fechaIngreso, String id, String pin){
        this.nombre=nombre;
        this.apellido=apellido;
        this.telefono=telefono;
        this.correo=correo;
        this.direccion=direccion;
        this.fechaIngreso=fechaIngreso;
        this.id=id;
        this.pin=pin;
    }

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
    public String getApellido() {
        return apellido;
    }

    /**
     *
     * @return
     */
    public int getTelefono() {
        return telefono;
    }

    /**
     *
     * @return
     */
    public String getCorreo() {
        return correo;
    }

    /**
     *
     * @return
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     *
     * @return
     */
    public String getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     *
     * @return
     */
    public String getId() {
        return id;
    }

    /**
     *
     * @return
     */
    public String getPin() {
        return pin;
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
     * @param apellido
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     *
     * @param telefono
     */
    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    /**
     *
     * @param correo
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     *
     * @param direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     *
     * @param fechaIngreso
     */
    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     *
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     *
     * @param pin
     */
    public void setPin(String pin) {
        this.pin = pin;
    }
    
    /**
     *
     * @return
     */
    public String toString() {
        return "Nombre: " + nombre + "\n" + "Apellido: " + apellido + "\n" + "Teléfono: " + telefono + "\n" + "Correo: " + correo + "\n" + "Dirección: " + direccion + "\n" + "Fecha de Ingreso: " + fechaIngreso + "\n" + "ID: " + id;
    }
}
