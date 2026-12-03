
import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        int[][] mundo = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 4, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
            {1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1},
            {1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 4, 1},
            {1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1},
            {1, 2, 0, 4, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1},
            {1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1},
            {1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 4, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };

        int[] posicionPersonaje = {7, 11};
        int gallinasCapturadas = 0;
        int pasos = 0;
        boolean estaJugando = true;

        do {
            imprimir(mundo, posicionPersonaje, gallinasCapturadas);
            estaJugando = mover(posicionPersonaje, mundo);

            if (estaJugando) {
                pasos++;
                gallinasCapturadas = capturarPollo(mundo, posicionPersonaje, gallinasCapturadas);

                if (gallinasCapturadas == 5) {
                    estaJugando = false;
                    System.out.println();
                    System.out.println("FELICIDADES CAPTURASTE TODAS LAS GALLINAS");
                    System.out.println("Pasos realizados: " + pasos);
                    int puntuacion = calcularPuntuacion(pasos);
                    System.out.println("Puntuacion: " + puntuacion);
                }
            } else {
                System.out.println();
                System.out.println("Juego terminado");
            }
        } while (estaJugando);
    }

    static boolean mover(int[] posicionPersonaje, int[][] mundo) {

        final int FILA = 0, COLUMNA = 1;
        Scanner scanner = new Scanner(System.in);

        int filaOriginal = posicionPersonaje[FILA];
        int columnaOriginal = posicionPersonaje[COLUMNA];

        boolean entradaValida = false;

        do {
            System.out.print("WASD (Q para terminar) > ");
            String opcionDelUsuario = scanner.nextLine();

            if (opcionDelUsuario.equalsIgnoreCase("w")) {
                posicionPersonaje[FILA]--;
                entradaValida = true;
            } else if (opcionDelUsuario.equalsIgnoreCase("a")) {
                posicionPersonaje[COLUMNA]--;
                entradaValida = true;
            } else if (opcionDelUsuario.equalsIgnoreCase("s")) {
                posicionPersonaje[FILA]++;
                entradaValida = true;
            } else if (opcionDelUsuario.equalsIgnoreCase("d")) {
                posicionPersonaje[COLUMNA]++;
                entradaValida = true;
            } else if (opcionDelUsuario.equalsIgnoreCase("q")) {
                return false;
            } else {
                System.out.println("Opcion invalida. Usa W, A, S, D o Q");
                entradaValida = false;
            }
        } while (!entradaValida);

        if (mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] % 2 != 0) {
            posicionPersonaje[FILA] = filaOriginal;
            posicionPersonaje[COLUMNA] = columnaOriginal;
        }

        return true;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static int capturarPollo(int[][] mundo, int[] posicionPersonaje, int gallinasCapturadas) {
        final int FILA = 0, COLUMNA = 1;

        if (mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] == 4) {
            mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] = 0;
            gallinasCapturadas++;
            System.out.println("GALLINAAAAA CAPTURADA, Gallinas capturadas: " + gallinasCapturadas);
        }

        return gallinasCapturadas;
    }

    static int calcularPuntuacion(int pasos) {
        int puntuacionBase = 1000;
        int puntuacion = puntuacionBase - (pasos * 10);

        if (puntuacion < 0) {
            puntuacion = 0;
        }

        return puntuacion;
    }

    static void imprimir(int[][] mundo, int[] posicionPersonaje, int gallinasCapturadas) {

        final int FILA = 0, COLUMNA = 1;
        final String PERSONAJE = "_O_";
        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(G)"};

        limpiarPantalla();
        System.out.println("Gallinas capturadas: " + gallinasCapturadas + "/5");
        System.out.println();

        int fila = 0;
        do {
            int columna = 0;
            do {
                if (fila == posicionPersonaje[FILA] && columna == posicionPersonaje[COLUMNA]) {
                    System.out.print(PERSONAJE);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
                columna++;
            } while (columna < mundo[fila].length);
            System.out.println();
            fila++;
        } while (fila < mundo.length);
    }

}
