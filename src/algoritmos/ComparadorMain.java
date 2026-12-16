package algoritmos;

import java.util.Random;

public class ComparadorMain {

    public static void main(String[] args) {
        int tamano = 5000;
        int[] aleatorio = generarAleatorio(tamano);
        int[] ordenado = generarOrdenado(tamano);
        int[] inverso = generarInverso(tamano);

        System.out.printf("%-15s | %-12s | %-14s | %-14s | %-12s%n", 
                "Escenario", "Algoritmo", "Comparaciones", "Intercambios", "Tiempo (ms)");
        System.out.println("----------------------------------------------------------------------------");

        ejecutarBenchmark("Aleatorio", aleatorio);
        ejecutarBenchmark("Ordenado", ordenado);
        ejecutarBenchmark("Inverso", inverso);
    }

    private static void ejecutarBenchmark(String escenario, int[] datos) {
        ResultadoOrdenamiento resBurbuja = Ordenamiento.burbuja(datos);
        ResultadoOrdenamiento resInsercion = Ordenamiento.insercion(datos);

        System.out.printf("%-15s | %-12s | %-14d | %-14d | %-12.3f%n",
                escenario, "Burbuja", resBurbuja.comparaciones, resBurbuja.intercambios, resBurbuja.tiempoNanosegundos / 1_000_000.0);
        System.out.printf("%-15s | %-12s | %-14d | %-14d | %-12.3f%n",
                escenario, "Inserción", resInsercion.comparaciones, resInsercion.intercambios, resInsercion.tiempoNanosegundos / 1_000_000.0);
        System.out.println("----------------------------------------------------------------------------");
    }

    private static int[] generarAleatorio(int n) {
        Random rand = new Random(42);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt(10000);
        return arr;
    }

    private static int[] generarOrdenado(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i;
        return arr;
    }

    private static int[] generarInverso(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = n - i;
        return arr;
    }
}