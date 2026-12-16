package algoritmos;

public class ResultadoOrdenamiento {
    public int[] arregloOrdenado;
    public long comparaciones;
    public long intercambios;
    public long tiempoNanosegundos;

    public ResultadoOrdenamiento(int[] arregloOrdenado, long comparaciones, long intercambios, long tiempoNanosegundos) {
        this.arregloOrdenado = arregloOrdenado;
        this.comparaciones = comparaciones;
        this.intercambios = intercambios;
        this.tiempoNanosegundos = tiempoNanosegundos;
    }
}