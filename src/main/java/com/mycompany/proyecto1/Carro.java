
package com.mycompany.proyecto1;

/**
 *
 * @author jxdga
 */
// Representa los datos de un vehículo registrado.
public class Carro implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    String placa;
    String marca;
    String modelo;
    int multa;
    
    /**
     *
     * @param placa
     * @param marca
     * @param modelo
     */
    public Carro(String placa,String marca, String modelo){
        this.placa=placa;
        this.marca=marca;
        this.modelo=modelo;
        this.multa=0;
    }
    
    // Getters

    /**
     *
     * @return
     */
    public String getPlaca() {
        return placa;
    }

    /**
     *
     * @return
     */
    public String getMarca() {
        return marca;
    }

    /**
     *
     * @return
     */
    public String getModelo() {
        return modelo;
    }

    // Setters

    /**
     *
     * @param placa
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     *
     * @param marca
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     *
     * @param modelo
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     *
     * @return
     */
    public String toString(){
        return "Placa del carro: " + placa + "\nMarca del Carro: " + marca + "\nModelo del carro: " + modelo;
    }
}
