
package com.mycompany.proyecto1;
import java.util.ArrayList;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author jxdga
 */
// Representa al inspector encargado de revisar espacios.
public class Inspector implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    String nombre;
    String apellido;
    int telefono;
    String correo;
    String direccion;
    String fechaIngreso;
    String id;
    String pin;
    String codigo;
    private ArrayList<String> multas = new ArrayList<>();
    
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
     * @param codigo
     */
    public Inspector(String nombre,String apellido,int telefono, String correo,String direccion,String fechaIngreso,String id,String pin, String codigo){
        this.nombre=nombre;
        this.apellido=apellido;
        this.telefono=telefono;
        this.correo=correo;
        this.direccion=direccion;
        this.fechaIngreso=fechaIngreso;
        this.id=id;
        this.pin=pin;
        this.codigo=codigo;
    }

    /**
     *
     * @param nombre
     * @param apellido
     * @param telefono
     * @param correo
     * @param direccion
     * @param fechaIngreso
     * @param id
     * @param codigo
     */
    public Inspector(String nombre,String apellido,int telefono, String correo,String direccion,String fechaIngreso,String id, String codigo){
        this.nombre=nombre;
        this.apellido=apellido;
        this.telefono=telefono;
        this.correo=correo;
        this.direccion=direccion;
        this.fechaIngreso=fechaIngreso;
        this.id=id;
        this.codigo=codigo;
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

    /**
     *
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     *
     * @return
     */
    public ArrayList getMultas(){
        return multas;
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
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    /**
     *
     * @param parqueo
     * @param idEspacio
     * @return
     */
    public int revisarParqueo(Parqueo parqueo, int idEspacio) {
        Espacios espacio = parqueo.estaEspacio(idEspacio);
        if (espacio == null) return 0;
        if (espacio.consultarEspacio() != 2 || espacio.isMultado()) return 1;
        Usuario usuario = Proyecto1.buscarUsuarioPorPlaca(espacio.getPlaca());
        if (usuario == null) return 1;
        int multa = parqueo.getMulta();
        espacio.setPago(Math.addExact(espacio.getPago(), multa));
        espacio.marcarMultado();
        String registro = "Multa: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + " - Monto: " + multa;
        usuario.getMultas().add(registro);
        parqueo.getHistorialMultas().add(registro);
        multas.add(registro);
        parqueo.guardarEnArchivo();
        Proyecto1.guardarListaEnArchivo2();
        Proyecto1.guardarListaEnArchivo3();
        return 2;
    }

    /**
     *
     * @return
     */
    public String toString() {
        return "Nombre: " + nombre + "\nApellido: " + apellido + "\nTeléfono: " + telefono + "\nCorreo: " + correo + "\nDirección: " + direccion + "\nFecha de Ingreso: " + fechaIngreso + "\nID: " + id + "\nCodigo: " + codigo;
    }
}
