
import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        int[][] mundo = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
            {1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1},
            {1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1},
            {1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1},
            {1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1},
            {1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };

        int[] posicionPersonaje = {7, 11};
        int[][] posicionesGallinas = {{1, 5}, {4, 20}, {7, 3}, {10, 20}, {12, 19}};
        int gallinasCapturadas = 0;
        int pasos = 0;
        boolean estaJugando = true;

        do {
            imprimir(mundo, posicionPersonaje, gallinasCapturadas, posicionesGallinas);
            estaJugando = mover(posicionPersonaje, mundo);

            if (estaJugando) {
                pasos++;
                moverGallinas(posicionesGallinas, mundo);
                gallinasCapturadas = capturarPollo(mundo, posicionPersonaje, gallinasCapturadas, posicionesGallinas);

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

        boolean entradaValida = true;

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
        } while (entradaValida == false);

        boolean[] celda_permitida = {true, false, false, false, true};
        if (!celda_permitida[mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]]]) {
            posicionPersonaje[FILA] = filaOriginal;
            posicionPersonaje[COLUMNA] = columnaOriginal;
        }

        return true;
    }

    static void moverGallinas(int[][] posicionesGallinas, int[][] mundo) {
        final int FILA = 0, COLUMNA = 1;
        int[][] desplazamientos = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {0, 0}};
        int movimiento_gallinas = (int) (Math.random() * 4);

        for (int i = 0; i < posicionesGallinas.length; i++) {    
            int nuevaFila = posicionesGallinas[i][FILA] + desplazamientos[movimiento_gallinas][FILA];
            int nuevaColumna = posicionesGallinas[i][COLUMNA] + desplazamientos[movimiento_gallinas][COLUMNA];
            
            if (esMovimientoValidoGallina(nuevaFila, nuevaColumna, mundo)) {
                posicionesGallinas[i][FILA] = nuevaFila;
                posicionesGallinas[i][COLUMNA] = nuevaColumna;
            }
        }
    }

    static boolean esMovimientoValido(int fila, int columna, int[][] mundo) {
        boolean[] permitido = {true, false, false, false, true};
        return fila >= 0 && fila < mundo.length && columna >= 0 && columna < mundo[0].length &&
               permitido[mundo[fila][columna]];
    }

    static boolean esMovimientoValidoGallina(int fila, int columna, int[][] mundo) {
        boolean[] permitido = {true, false, false, true};
        return fila >= 0 && fila < mundo.length && columna >= 0 && columna < mundo[0].length &&
               permitido[mundo[fila][columna]];
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static int capturarPollo(int[][] mundo, int[] posicionPersonaje, int gallinasCapturadas, int[][] posicionesGallinas) {
        final int FILA = 0, COLUMNA = 1;

        for (int i = 0; i < posicionesGallinas.length && gallinasCapturadas < 5; i++) {
            if (posicionPersonaje[FILA] == posicionesGallinas[i][FILA] && 
                posicionPersonaje[COLUMNA] == posicionesGallinas[i][COLUMNA] &&
                posicionesGallinas[i][FILA] != -1) {
                posicionesGallinas[i][FILA] = -1;
                posicionesGallinas[i][COLUMNA] = -1;
                gallinasCapturadas++;
                System.out.println("GALLINAAAAA CAPTURADA, Gallinas capturadas: " + gallinasCapturadas);
            }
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

    static void imprimir(int[][] mundo, int[] posicionPersonaje, int gallinasCapturadas, int[][] posicionesGallinas) {

        final int FILA = 0, COLUMNA = 1;
        final String PERSONAJE = "_O_";
        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(G)"};

        limpiarPantalla();
        System.out.println("Gallinas capturadas: " + gallinasCapturadas + "/5");
        System.out.println();

        int totalCeldas = mundo.length * mundo[0].length;
        int posicion = 0;
        int filaAnterior = 0;
        do {
            int fila = posicion / mundo[0].length;
            int columna = posicion % mundo[0].length;
            boolean esGallina = false;

            if (fila > filaAnterior) {
                System.out.println();
                filaAnterior = fila;
            }

            if (fila == posicionPersonaje[FILA] && columna == posicionPersonaje[COLUMNA]) {
                System.out.print(PERSONAJE);
            } else {
                for (int i = 0; i < posicionesGallinas.length && !esGallina; i++) {
                    if (fila == posicionesGallinas[i][FILA] && columna == posicionesGallinas[i][COLUMNA]) {
                        System.out.print(mosaicos[4]);
                        esGallina = true;
                    }
                }
                if (esGallina == false) {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            } 
            posicion++;
        } while (posicion < totalCeldas);
    }
}
