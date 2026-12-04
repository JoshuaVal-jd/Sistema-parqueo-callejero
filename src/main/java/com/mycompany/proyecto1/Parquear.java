
package com.mycompany.proyecto1;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author jxdga
 */
public class Parquear {
    String placa;
    LocalDate fecha;
    LocalTime hora;
    
    /**
     *
     * @param placa
     */
    public Parquear(String placa){
        this.placa=placa;
        this.fecha=LocalDate.now();
        this.hora=LocalTime.now();
    }
}
