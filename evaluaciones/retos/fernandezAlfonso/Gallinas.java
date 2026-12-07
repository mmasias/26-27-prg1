import java.util.Scanner;

public class Gallinas {
    public static void main(String[] args) {

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        int[] posicionCampesino = { filaCampesino, columnaCampesino };
        int[][] bocasTobogan = buscarBocasTobogan(mundo);

        int turnos = 0;
        int capturadas = 0;
        boolean estaJugando = true;
        boolean partidaAbandonada = false;

        do {
            imprimir(mundo, mosaicos, posicionCampesino, gallinas, turnos, capturadas);

            String opcion = pedirOpcion();

            if (opcion.equalsIgnoreCase("q")) {
                estaJugando = false;
                partidaAbandonada = true;
            } else {
                turnos++;
                moverCampesino(posicionCampesino, mundo, opcion);
                capturadas = capturadas + capturarGallinas(posicionCampesino, gallinas);

                if (capturadas == gallinas.length) {
                    estaJugando = false;
                } else {
                    moverGallinas(gallinas, posicionCampesino, mundo, bocasTobogan);
                }
            }
        } while (estaJugando);

        imprimir(mundo, mosaicos, posicionCampesino, gallinas, turnos, capturadas);

        if (partidaAbandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turnos + " turnos.");
        }
    }

    static String pedirOpcion() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("WASD (Q para salir) > ");
        return scanner.nextLine();
    }

    static void moverCampesino(int[] posicionCampesino, int[][] mundo, String opcion) {

        final int FILA = 0, COLUMNA = 1;
        final int HIERBA = 0, TOBOGAN = 4;

        int filaOriginal = posicionCampesino[FILA];
        int columnaOriginal = posicionCampesino[COLUMNA];

        if (opcion.equalsIgnoreCase("w")) {
            posicionCampesino[FILA]--;
        } else if (opcion.equalsIgnoreCase("a")) {
            posicionCampesino[COLUMNA]--;
        } else if (opcion.equalsIgnoreCase("s")) {
            posicionCampesino[FILA]++;
        } else if (opcion.equalsIgnoreCase("d")) {
            posicionCampesino[COLUMNA]++;
        }

        int terrenoDestino = mundo[posicionCampesino[FILA]][posicionCampesino[COLUMNA]];
        if (terrenoDestino != HIERBA && terrenoDestino != TOBOGAN) {
            posicionCampesino[FILA] = filaOriginal;
            posicionCampesino[COLUMNA] = columnaOriginal;
        }
    }

    static int capturarGallinas(int[] posicionCampesino, int[][] gallinas) {

        final int FILA = 0, COLUMNA = 1;
        final int CAPTURADA = -1;
        int nuevasCapturas = 0;

        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][FILA] == posicionCampesino[FILA] && gallinas[i][COLUMNA] == posicionCampesino[COLUMNA]) {
                gallinas[i][FILA] = CAPTURADA;
                gallinas[i][COLUMNA] = CAPTURADA;
                nuevasCapturas++;
            }
        }
        return nuevasCapturas;
    }

    static void moverGallinas(int[][] gallinas, int[] posicionCampesino, int[][] mundo, int[][] bocasTobogan) {

        final int FILA = 0, COLUMNA = 1;
        final int CAPTURADA = -1;
        final int HIERBA = 0, AGUA = 3, TOBOGAN = 4;

        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][FILA] != CAPTURADA) {

                int filaOriginal = gallinas[i][FILA];
                int columnaOriginal = gallinas[i][COLUMNA];

                int direccion = (int) (Math.random() * 5);

                if (direccion == 1) {
                    gallinas[i][FILA]--;
                } else if (direccion == 2) {
                    gallinas[i][FILA]++;
                } else if (direccion == 3) {
                    gallinas[i][COLUMNA]--;
                } else if (direccion == 4) {
                    gallinas[i][COLUMNA]++;
                }

                if (direccion != 0) {
                    int filaDestino = gallinas[i][FILA];
                    int columnaDestino = gallinas[i][COLUMNA];
                    int terrenoDestino = mundo[filaDestino][columnaDestino];

                    boolean terrenoValido = (terrenoDestino == HIERBA || terrenoDestino == AGUA || terrenoDestino == TOBOGAN);

                    if (!terrenoValido || estaOcupada(filaDestino, columnaDestino, posicionCampesino, gallinas, i)) {
                        gallinas[i][FILA] = filaOriginal;
                        gallinas[i][COLUMNA] = columnaOriginal;
                    } else if (terrenoDestino == TOBOGAN) {
                        usarTobogan(gallinas, i, posicionCampesino, bocasTobogan);
                    }
                }
            }
        }
    }

    static void usarTobogan(int[][] gallinas, int indiceGallina, int[] posicionCampesino, int[][] bocasTobogan) {

        final int FILA = 0, COLUMNA = 1;
        int bocaSalida = 0;

        if (gallinas[indiceGallina][FILA] == bocasTobogan[0][FILA] && gallinas[indiceGallina][COLUMNA] == bocasTobogan[0][COLUMNA]) {
            bocaSalida = 1;
        }

        int filaSalida = bocasTobogan[bocaSalida][FILA];
        int columnaSalida = bocasTobogan[bocaSalida][COLUMNA];

        if (!estaOcupada(filaSalida, columnaSalida, posicionCampesino, gallinas, indiceGallina)) {
            gallinas[indiceGallina][FILA] = filaSalida;
            gallinas[indiceGallina][COLUMNA] = columnaSalida;
        }
    }

    static boolean estaOcupada(int fila, int columna, int[] posicionCampesino, int[][] gallinas, int indiceGallinaIgnorada) {

        final int FILA = 0, COLUMNA = 1;

        if (fila == posicionCampesino[FILA] && columna == posicionCampesino[COLUMNA]) {
            return true;
        }

        for (int i = 0; i < gallinas.length; i++) {
            if (i != indiceGallinaIgnorada && gallinas[i][FILA] == fila && gallinas[i][COLUMNA] == columna) {
                return true;
            }
        }

        return false;
    }

    static int[][] buscarBocasTobogan(int[][] mundo) {

        final int FILA = 0, COLUMNA = 1;
        final int TOBOGAN = 4;
        int[][] bocas = new int[2][2];
        int contador = 0;

        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (mundo[fila][columna] == TOBOGAN && contador < 2) {
                    bocas[contador][FILA] = fila;
                    bocas[contador][COLUMNA] = columna;
                    contador++;
                }
            }
        }
        return bocas;
    }

    static void imprimir(int[][] mundo, String[] mosaicos, int[] posicionCampesino, int[][] gallinas, int turnos, int capturadas) {

        final int FILA = 0, COLUMNA = 1;
        final String CAMPESINO = "_O_";
        final String GALLINA = " G ";

        limpiarPantalla();
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == posicionCampesino[FILA] && columna == posicionCampesino[COLUMNA]) {
                    System.out.print(CAMPESINO);
                } else if (hayGallina(fila, columna, gallinas)) {
                    System.out.print(GALLINA);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turnos + " | Gallinas capturadas: " + capturadas + "/" + gallinas.length);
    }

    static boolean hayGallina(int fila, int columna, int[][] gallinas) {

        final int FILA = 0, COLUMNA = 1;

        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][FILA] == fila && gallinas[i][COLUMNA] == columna) {
                return true;
            }
        }
        return false;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}