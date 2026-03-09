/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */

public class ModeloFactura {

    private String promotora;
    private String tipoFuncion;
    private int boletas;
    private int tieneTargeta;
    private double ganancia;


    public ModeloFactura() {}


    public ModeloFactura(String promotora, String tipoFuncion, int boletas, int tieneTargeta) {
        this.promotora     = promotora;
        this.tipoFuncion   = tipoFuncion;
        this.boletas       = boletas;
        this.tieneTargeta  = tieneTargeta;
    }

    public String getPromotora() {
        return promotora;
    }

    public void setPromotora(String promotora) {
        this.promotora = promotora;
    }

    public String getTipoFuncion() {
        return tipoFuncion;
    }

    public void setTipoFuncion(String tipoFuncion) {
        this.tipoFuncion = tipoFuncion;
    }

    public int getBoletas() {
        return boletas;
    }

    public void setBoletas(int boletas) {
        this.boletas = boletas;
    }

    public int getTieneTargeta() {
        return tieneTargeta;
    }

    public void setTieneTargeta(int tieneTargeta) {
        this.tieneTargeta = tieneTargeta;
    }

    public double getGanancia() {
        return ganancia;
    }

    public void setGanancia(double ganancia) {
        this.ganancia = ganancia;
    }



    // Retorna el precio unitario segun promotora y tipo de función
    public double getPrecioUnitario() {
        if (promotora.equals("Cine Colombia") && tipoFuncion.equals("35mm")) return 8000;
        if (promotora.equals("Cine Colombia") && tipoFuncion.equals("3D"))   return 9500;
        if (promotora.equals("Royal Films")   && tipoFuncion.equals("35mm")) return 6500;
        if (promotora.equals("Royal Films")   && tipoFuncion.equals("3D"))   return 8500;
        return 0;
    }

    // Calcular total a pagar
    public double calcularTotal() {
        double precio = getPrecioUnitario();
        if (tieneTargeta == 1) {
            precio = precio - (precio * 0.10);
        }
        ganancia = precio * boletas;
        return ganancia;
    }
}