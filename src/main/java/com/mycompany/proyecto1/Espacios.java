
package com.mycompany.proyecto1;
import java.util.ArrayList;
import java.time.LocalTime;
import java.time.Duration;
import java.io.Serializable;

/**
 *
 * @author jxdga
 */
public class Espacios implements Serializable{
    private static final long serialVersionUID = 1L;
    int idEspacio;
    String placaCarro;
    ArrayList<String> listaUso;
    boolean disponible;
    int tiempo; //tiempo que se pago para parquear
    LocalTime hora;// hora que lo parqueo
    private java.time.LocalDateTime inicio;
    private boolean multado;
    int pago;//cuanto a pagar, si tiene multa se le agrega valor
    
    /**
     *
     * @param idEspacio
     */
    public Espacios( int idEspacio){
        this.idEspacio=idEspacio;
        this.placaCarro="";
        this.disponible=true;
        this.tiempo=0;
        this.hora=LocalTime.now();
        listaUso = new ArrayList<String>();
    }
    
    /**
     *
     * @param a
     */
    public void setPlacaCarro(String a){
        this.placaCarro=a;
    }

    /**
     *
     * @param a
     */
    public void setDisponible(boolean a){
        this.disponible=a;
    }

    /**
     *
     * @param a
     */
    public void setTiempo(int a){
        this.tiempo=a;
    }

    /**
     *
     * @param a
     */
    public void setHora(LocalTime a){
        this.hora=a;
        this.inicio=a == null ? null : java.time.LocalDateTime.of(java.time.LocalDate.now(), a);
        this.multado=false;
    }

    /**
     *
     * @param a
     */
    public void setPago(int a){
        this.pago=a;
    }
    
    /**
     *
     * @return
     */
    public int getIdEspacio(){
        return idEspacio;
    }

    /**
     *
     * @return
     */
    public int getTiempo(){
        return tiempo;
    }

    /**
     *
     * @return
     */
    public LocalTime getHora(){
        return hora;
    }

    /**
     *
     * @return
     */
    public int getPago(){
        return pago;
    }

    /**
     *
     * @return
     */
    public boolean getDisponible(){
        return disponible;
    }

    /**
     *
     * @return
     */
    public String getPlaca(){
        return placaCarro;
    }

    /**
     *
     * @param dato
     */
    public void AgregarUso(String dato){
        listaUso.add(dato);
    }
    
    /**
     *
     * @return
     */
    public int consultarEspacio() {
        if (disponible || placaCarro == null || placaCarro.isEmpty()) return 0;
        return minutosTranscurridos(hora) >= tiempo ? 2 : 1;
    }

    public boolean isMultado() { return multado; }
    public void marcarMultado() { multado = true; }

    private long minutosTranscurridos(LocalTime horaParqueo) {
        if (horaParqueo == null) return 0;
        java.time.LocalDateTime desde = inicio;
        if (desde == null) {
            desde = java.time.LocalDateTime.of(java.time.LocalDate.now(), horaParqueo);
            if (desde.isAfter(java.time.LocalDateTime.now())) desde = desde.minusDays(1);
        }
        return Math.max(0, Duration.between(desde, java.time.LocalDateTime.now()).toMinutes());
    }
    
    /**
     *
     * @param horaParqueo
     * @param tiempoPagado
     * @return
     */
    public int verificarTiempoEspacio(LocalTime horaParqueo, int tiempoPagado) {
    // Calcula la diferencia entre la hora actual y la hora de parqueo
    long minutosTranscurridos = minutosTranscurridos(horaParqueo);

    if (minutosTranscurridos < tiempoPagado - 5L) {
        return 1; // No se ha pasado el tiempo pagado
    } else if (minutosTranscurridos < tiempoPagado) {
        return 2; // Quedan menos de 5 minutos
    } else {
        return 3; // El tiempo pagado se ha excedido
    }
    }
    
    /**
     *
     * @param horaParqueo
     * @param tiempoPagado
     * @return
     */
    public long minutosRestantes(LocalTime horaParqueo, int tiempoPagado) {
        return Math.max(0, tiempoPagado - minutosTranscurridos(horaParqueo));
    }


    /**
     *
     * @param horaParqueo
     * @return
     */
    public long tiempoParqueado(LocalTime horaParqueo) {
        return minutosTranscurridos(horaParqueo);
    }
    
    /**
     *
     * @return
     */
    public String toString(){
     return "ID de espacio: " + idEspacio + "\n" + "Esta disponible: " + disponible;
    }
}
