
package com.mycompany.proyecto1;
import java.util.ArrayList;
import java.time.LocalTime;
import java.io.Serializable;

/**
 *
 * @author jxdga
 */
// Representa los datos de la persona que utiliza el parqueo.
public class Usuario  implements Serializable{
        private static final long serialVersionUID = 1L;
    private String nombre;
    private String apellido;
    private int telefono;
    private String correo;
    private String direccion;
    private long tarjetaNum;
    private String tarjetaVencimiento;
    private int tarjetaCode;
    private ArrayList<Carro> carros;
    private String fechaIngreso;
    private String id;
    private String pin;
    private ArrayList<String> historial;
    private ArrayList<String> multas;
    private long acumulado;

    // Constructor vacío

    /**
     *
     */
    public Usuario() {
        this.carros = new ArrayList<>();
        this.historial = new ArrayList<>();
        this.multas = new ArrayList<>();
    }

    // Constructor con parámetros

    /**
     *
     * @param nombre
     * @param apellido
     * @param telefono
     * @param correo
     * @param direccion
     * @param tarjetaNum
     * @param tarjetaVencimiento
     * @param tarjetaCode
     * @param fechaIngreso
     * @param id
     * @param pin
     */
    public Usuario(String nombre, String apellido, int telefono, String correo, String direccion, long tarjetaNum, 
                   String tarjetaVencimiento, int tarjetaCode, String fechaIngreso, String id, String pin) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.tarjetaNum = tarjetaNum;
        this.tarjetaVencimiento = tarjetaVencimiento;
        this.tarjetaCode = tarjetaCode;
        this.fechaIngreso = fechaIngreso;
        this.id = id;
        this.pin = pin;
        this.carros = new ArrayList<Carro>();
        this.historial = new ArrayList<String>();
        this.multas = new ArrayList<String>();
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
     * @param tarjetaNum
     */
    public void setTarjetaNum(long tarjetaNum) {
        this.tarjetaNum = tarjetaNum;
    }

    /**
     *
     * @param tarjetaVencimiento
     */
    public void setTarjetaVencimiento(String tarjetaVencimiento) {
        this.tarjetaVencimiento = tarjetaVencimiento;
    }

    /**
     *
     * @param tarjetaCode
     */
    public void setTarjetaCode(int tarjetaCode) {
        this.tarjetaCode = tarjetaCode;
    }

    /**
     *
     * @param carros
     */
    public void setCarros(ArrayList<Carro> carros) {
        this.carros = carros;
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
     * @param historial
     */
    public void setHistorial(ArrayList<String> historial) {
        this.historial = historial;
    }

    /**
     *
     * @param multas
     */
    public void setMultas(ArrayList<String> multas) {
        this.multas = multas;
    }

    /**
     *
     * @param acumulado
     */
    public void setAcumulado(long acumulado) {
        this.acumulado = acumulado;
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
    public long getTarjetaNum() {
        return tarjetaNum;
    }

    /**
     *
     * @return
     */
    public String getTarjetaVencimiento() {
        return tarjetaVencimiento;
    }

    /**
     *
     * @return
     */
    public int getTarjetaCode() {
        return tarjetaCode;
    }

    /**
     *
     * @return
     */
    public ArrayList<Carro> getCarros() {
        return carros;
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
    public ArrayList<String> getHistorial() {
        return historial;
    }

    /**
     *
     * @return
     */
    public ArrayList<String> getMultas() {
        return multas;
    }

    /**
     *
     * @return
     */
    public long getAcumulado() {
        return acumulado;
    }

    // Método para agregar un carro

    /**
     *
     * @param carro
     */
    public void agregarCarro(Carro carro) {
        if (!verificarCarroPorPlaca(carro.getPlaca())) this.carros.add(carro);
    }

    /**
     *
     * @param a
     */
    public void agregarRegistro(String a) {
        this.historial.add(a);
    }
    // Método para parquear 

    /**
     *
     * @param parqueo
     * @param dato
     * @param idEspacio
     * @param placaCarro
     * @param tiempo
     */
    public void Parquear(Parqueo parqueo, Parquear dato, int idEspacio, String placaCarro, int tiempo) {
        for (Carro carro : carros) {
        if (carro.getPlaca().equals(placaCarro)) {
        for (Espacios espacio : parqueo.getEspacios()) {
            if (espacio.getIdEspacio() == idEspacio) {
                espacio.setPlacaCarro(placaCarro);
                espacio.setDisponible(false);
                espacio.setTiempo(tiempo);
                espacio.setHora(LocalTime.now());
                return;
            }
        }
        }
        else{
            new VentanaError().setVisible(true);
        }}
    }

    // Método para agregar tiempo 

    /**
     *
     * @param parqueo
     * @param idEspacio
     * @param tiempo
     */
    public void AgregarTiempo(Parqueo parqueo, int idEspacio, int tiempo) {
        for (Espacios espacio : parqueo.getEspacios()) {
            if (espacio.getIdEspacio() == idEspacio) {
                espacio.setTiempo(espacio.getTiempo()+tiempo);
                return;
            }
        }
    }

    // Método para desaparcar 

    /**
     *
     * @param parqueo
     * @param idEspacio
     */
    public void Desaparcar(Parqueo parqueo, int idEspacio) {
        int minutos=0;
        for (Espacios espacio : parqueo.getEspacios()) {
            if (espacio.getIdEspacio() == idEspacio) {
                int horas=LocalTime.now().getHour()-espacio.getHora().getHour();
                if (horas>0){
                    minutos=(LocalTime.now().getMinute()-espacio.getHora().getMinute())+horas*60;
                }
                else{
                    minutos=LocalTime.now().getMinute()-espacio.getHora().getMinute();
                }
                if (minutos<espacio.getTiempo()){
                
                }
                return;
            }
        }
    }
    
    /**
     *
     * @param placa
     * @return
     */
    public boolean eliminarCarroPorPlaca(String placa) {
    for (Carro carro : carros) {
        if (carro.getPlaca().equals(placa)) {
            carros.remove(carro);
            return true; // Se encontró y eliminó el carro
        }
    }
    return false; // No se encontró ningún carro con esa placa
    }

    /**
     *
     * @param placa
     * @return
     */
    public Carro BuscarCarroPorPlaca(String placa) {
    for (Carro carro : carros) {
        if (carro.getPlaca().equals(placa)) {
            return carro; // Se encontró y eliminó el carro
        }
    }
    return null; // No se encontró ningún carro con esa placa
    }
    
    /**
     *
     * @param placa
     * @return
     */
    public boolean verificarCarroPorPlaca(String placa) {
    // Recorre la lista y verifica si la placa existe
    for (Carro carroPlaca : carros) {
        if (carroPlaca.getPlaca().equalsIgnoreCase(placa)) {
            return true; // El carro existe en la lista
        }
    }
    return false; // El carro no se encontró en la lista
}
}
