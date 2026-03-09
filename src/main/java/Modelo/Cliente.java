/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */

public class Cliente {

    private String nombre;
    private int entradas;
    private String tipoFuncion;   
    private String promotora;     
    private boolean tieneTargeta;

    
    public Cliente() {}

    public Cliente(String nombre, int entradas, String tipoFuncion,
                   String promotora, boolean tieneTargeta) {
        this.nombre       = nombre;
        this.entradas     = entradas;
        this.tipoFuncion  = tipoFuncion;
        this.promotora    = promotora;
        this.tieneTargeta = tieneTargeta;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEntradas() {
        return entradas;
    }

    public void setEntradas(int entradas) {
        this.entradas = entradas;
    }

    public String getTipoFuncion() {
        return tipoFuncion;
    }

    public void setTipoFuncion(String tipoFuncion) {
        this.tipoFuncion = tipoFuncion;
    }

    public String getPromotora() {
        return promotora;
    }

    public void setPromotora(String promotora) {
        this.promotora = promotora;
    }

    public boolean isTieneTargeta() {
        return tieneTargeta;
    }

    public void setTieneTargeta(boolean tieneTargeta) {
        this.tieneTargeta = tieneTargeta;
    }
    
}
