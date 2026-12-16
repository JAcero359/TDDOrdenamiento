package algoritmos;

import java.util.Arrays;

public class Ordenamiento {

    public static ResultadoOrdenamiento burbuja(int[] original) {
        int[] arr = Arrays.copyOf(original, original.length);
        long comparaciones = 0;
        long intercambios = 0;
        long inicio = System.nanoTime();

        int n = arr.length;
        boolean intercambiado;
        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparaciones++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    intercambios++;
                    intercambiado = true;
                }
            }
            if (!intercambiado) break; // Optimización: si no hubo cambios, ya está ordenado
        }

        long fin = System.nanoTime();
        return new ResultadoOrdenamiento(arr, comparaciones, intercambios, fin - inicio);
    }

    public static ResultadoOrdenamiento insercion(int[] original) {
        int[] arr = Arrays.copyOf(original, original.length);
        long comparaciones = 0;
        long movimientos = 0;
        long inicio = System.nanoTime();

        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int clave = arr[i];
            int j = i - 1;

            while (j >= 0) {
                comparaciones++;
                if (arr[j] > clave) {
                    arr[j + 1] = arr[j];
                    movimientos++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = clave;
        }

        long fin = System.nanoTime();
        return new ResultadoOrdenamiento(arr, comparaciones, movimientos, fin - inicio);
    }
}