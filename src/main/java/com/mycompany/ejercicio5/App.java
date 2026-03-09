/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ejercicio5;

/**
 *
 * @author sebas
 */

import Modelo.ModeloFactura;
import Vista.Vista;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Vista vista = new Vista();
        
        //guarda todas las facturas ingresadas
        ArrayList<ModeloFactura> facturas = new ArrayList<>();
        boolean ejecutando = true;

        while (ejecutando) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            if (opcion == 1 || opcion == 2) {
                ModeloFactura factura = new ModeloFactura();
                factura.setPromotora(opcion == 1 ? "Cine Colombia" : "Royal Films");
                
                vista.limpiarBuffer();
                String nombre = vista.pedirNombre();
                
                vista.mostrarMenuTipoFuncion();
                
                factura.setTipoFuncion(vista.leerOpcion() == 1 ? "35mm" : "3D");
                factura.setBoletas(vista.pedirBoletas());
                factura.setTieneTargeta(vista.pedirTargeta());
                factura.calcularTotal(); // calcular y guardar ganancia

                facturas.add(factura);  // guardar en el arreglo
                
                vista.mostrarClienteRegistrado(nombre, factura.getPromotora());

            } else if (opcion == 3) {
                
                // Calcular totales por promotora
                double totalCC = 0, totalRF = 0;
                int boletas35mm = 0, boletas3D = 0;

                for (ModeloFactura f : facturas) {
                    if (f.getPromotora().equals("Cine Colombia")) {
                        totalCC += f.getGanancia();
                    } else {
                        totalRF += f.getGanancia();
                    }
                    if (f.getTipoFuncion().equals("35mm")) {
                        boletas35mm += f.getBoletas();
                    } else {
                        boletas3D += f.getBoletas();
                    }
                }
                            
                String masVendida = boletas35mm >= boletas3D ? "35mm" : "3D";

                // Preguntar que factura imprimir
                vista.mostrarMenuImpresion();
                int eleccion = vista.leerOpcion();

                if (eleccion == 1 || eleccion == 3) {
                    vista.imprimirFacturaTotal("Cine Colombia", totalCC, boletas35mm, boletas3D, masVendida);
                }
                if (eleccion == 2 || eleccion == 3) {
                    vista.imprimirFacturaTotal("Royal Films", totalRF, boletas35mm, boletas3D, masVendida);
                }

            } else if (opcion == 4) {
                vista.mostrarMensaje("Hasta luego.");
                ejecutando = false;
            } else {
                vista.mostrarOpcionInvalida();
            }
        }
    }
}