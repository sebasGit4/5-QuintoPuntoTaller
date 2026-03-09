/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author sebas
 */

import Modelo.ModeloFactura;
import Modelo.Cliente;
import java.util.Scanner;

public class Vista {

    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    //menus
    public void mostrarMenu() {
        System.out.println("================MENU=================");
        System.out.println(" PROMOTORA     |   TIPO DE FUNCION   ");
        System.out.println("               |     35mm | 3D       ");
        System.out.println("=====================================");
        System.out.println("Cine colombia  |   $8000  |  $9500   ");
        System.out.println("Royal Films    |   &6500  |  &8500   ");
        System.out.println("=====================================");
        System.out.println("  1. Cine Colombia");
        System.out.println("  2. Royal Films");
        System.out.println("  3. Ver facturas e imprimir");
        System.out.println("  4. Salir");
    }

    public void mostrarMenuTipoFuncion() {
        System.out.println("--- Tipo de funcion ---");
        System.out.println("     1. 35mm");
        System.out.println("     2. 3D");
        System.out.print("Seleccione: ");
    }

    public void mostrarMenuImpresion() {
        System.out.println(" ¿Que factura desea imprimir? ");
        System.out.println("  1. Cine Colombia");
        System.out.println("  2. Royal Films");
        System.out.println("  3. Ambas");
        System.out.print("Seleccione: ");
    }
    
    public void limpiarBuffer() {
    scanner.nextLine();
    }
    
    // pedir datos al cliente
    public String pedirNombre() {
        System.out.println("Nombre: ");
        return scanner.nextLine();
    }

    public int pedirBoletas() {
        System.out.println("Ingrese el numero de Entradas a comprar: ");
        return scanner.nextInt();
    }

    public int pedirTargeta() {
        System.out.println("¿Cuenta con targeta de descuento?: ");
        System.out.println(" 1 == SI ");
        System.out.println(" 2 == NO ");
        System.out.println("Digite el numero: ");
        return scanner.nextInt();
    }

    public int leerOpcion() {
        return scanner.nextInt();
    }

    //mensajes
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarClienteRegistrado(String nombre, String promotora) {
        System.out.println(" Cliente '" + nombre + "' registrado en " + promotora + ".");
    }

    public void mostrarOpcionInvalida() {
        System.out.println("Opcion no valida Intente de nuevo");
    }

    //Impresión de facturas
public void imprimirFactura(ModeloFactura factura) {
    System.out.println("==========================================");
    System.out.println("   FACTURA — " + factura.getPromotora().toUpperCase());
    System.out.println("==========================================");
    System.out.println("  Promotora      : " + factura.getPromotora());
    System.out.println("  Tipo de función: " + factura.getTipoFuncion());
    System.out.println("  Boletas        : " + factura.getBoletas());
    System.out.println("  Tarjeta desc.  : " + (factura.getTieneTargeta() == 1 ? "SÍ" : "NO"));
    System.out.println("  Total a pagar  : $" + factura.calcularTotal());
    System.out.println("==========================================");
}


public void imprimirFacturaTotal(String promotora, double totalGanancia, int boletas35mm, int boletas3D, String masVendida) {
    System.out.println("==========================================");
    System.out.println("   FACTURA TOTAL — " + promotora.toUpperCase());
    System.out.println("==========================================");
    System.out.println("  Promotora          : " + promotora);
    System.out.println("  Boletas 35mm vend. : " + boletas35mm);
    System.out.println("  Boletas 3D vend.   : " + boletas3D);
    System.out.println("  Tipo mas vendido   : " + masVendida);
    System.out.println("  Total facturado    : $" + totalGanancia);
    System.out.println("==========================================");
}
}
