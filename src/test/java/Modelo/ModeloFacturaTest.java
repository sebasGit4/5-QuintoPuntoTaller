/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author sebas
 */

public class ModeloFacturaTest {

    @BeforeAll
    public static void setUpClass() {}

    @AfterAll
    public static void tearDownClass() {}

    @BeforeEach
    public void setUp() {}

    @AfterEach
    public void tearDown() {}   

    @Test
    public void testGetPromotora() {
        ModeloFactura instance = new ModeloFactura();
        String result = instance.getPromotora();
        assertNull(result);
    }

    @Test
    public void testSetPromotora() {
        ModeloFactura instance = new ModeloFactura();
        instance.setPromotora("Cine Colombia");
        assertEquals("Cine Colombia", instance.getPromotora());
    }

    @Test
    public void testGetTipoFuncion() {
        ModeloFactura instance = new ModeloFactura();
        assertNull(instance.getTipoFuncion());
    }

    @Test
    public void testSetTipoFuncion() {
        ModeloFactura instance = new ModeloFactura();
        instance.setTipoFuncion("3D");
        assertEquals("3D", instance.getTipoFuncion());
    }

    @Test
    public void testGetBoletas() {
        ModeloFactura instance = new ModeloFactura();
        assertEquals(0, instance.getBoletas());
    }

    @Test
    public void testSetBoletas() {
        ModeloFactura instance = new ModeloFactura();
        instance.setBoletas(5);
        assertEquals(5, instance.getBoletas());
    }

    @Test
    public void testGetTieneTargeta() {
        ModeloFactura instance = new ModeloFactura();
        assertEquals(0, instance.getTieneTargeta());
    }

    @Test
    public void testSetTieneTargeta() {
        ModeloFactura instance = new ModeloFactura();
        instance.setTieneTargeta(1);
        assertEquals(1, instance.getTieneTargeta());
    }

    @Test
    public void testGetGanancia() {
        ModeloFactura instance = new ModeloFactura();
        assertEquals(0.0, instance.getGanancia(), 0);
    }

    @Test
    public void testSetGanancia() {
        ModeloFactura instance = new ModeloFactura();
        instance.setGanancia(50000.0);
        assertEquals(50000.0, instance.getGanancia(), 0);
    }

    @Test
    public void testGetPrecioUnitario() {
        ModeloFactura instance = new ModeloFactura();
        assertEquals(0.0, instance.getPrecioUnitario(), 0);
    }

    @Test
    public void testCalcularTotal() {
        // Cine Colombia, 3D, 2 boletas, sin tarjeta
        // espera 9500 * 2 = 19000
        ModeloFactura instance = new ModeloFactura();
        instance.setPromotora("Cine Colombia");
        instance.setTipoFuncion("3D");
        instance.setBoletas(2);
        instance.setTieneTargeta(2); // 2 = NO tiene tarjeta
        assertEquals(19000.0, instance.calcularTotal(), 0);
    }
}
