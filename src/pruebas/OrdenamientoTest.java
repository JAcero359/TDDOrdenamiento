package pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import algoritmos.Ordenamiento;
import algoritmos.ResultadoOrdenamiento;

class OrdenamientoTest {

    @Test
    void testBurbujaArregloDesordenado() {
        int[] datos = {64, 34, 25, 12, 22, 11, 90};
        int[] esperado = {11, 12, 22, 25, 34, 64, 90};
        
        ResultadoOrdenamiento res = Ordenamiento.burbuja(datos);
        assertArrayEquals(esperado, res.arregloOrdenado);
        assertTrue(res.comparaciones > 0);
    }

    @Test
    void testInsercionArregloDesordenado() {
        int[] datos = {64, 34, 25, 12, 22, 11, 90};
        int[] esperado = {11, 12, 22, 25, 34, 64, 90};
        
        ResultadoOrdenamiento res = Ordenamiento.insercion(datos);
        assertArrayEquals(esperado, res.arregloOrdenado);
        assertTrue(res.comparaciones > 0);
    }

    @Test
    void testCasosBordeVacioYUnElemento() {
        int[] vacio = {};
        int[] unElemento = {5};
        
        assertArrayEquals(new int[]{}, Ordenamiento.burbuja(vacio).arregloOrdenado);
        assertArrayEquals(new int[]{5}, Ordenamiento.insercion(unElemento).arregloOrdenado);
    }

    @Test
    void testComparacionEficienciaArregloCasiOrdenado() {
        int[] casiOrdenado = {1, 2, 3, 5, 4, 6, 7};
        
        ResultadoOrdenamiento resBurbuja = Ordenamiento.burbuja(casiOrdenado);
        ResultadoOrdenamiento resInsercion = Ordenamiento.insercion(casiOrdenado);
        
        // Inserción debe requerir menos o igual operaciones en arreglos casi ordenados
        assertTrue(resInsercion.intercambios <= resBurbuja.intercambios);
    }
}