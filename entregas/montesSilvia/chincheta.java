
public class Chincheta {

    private int fila;
    private int columna;

    public Chincheta(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean estaEn(int fila, int columna) {
        return this.fila == fila && this.columna == columna;
    }
}
