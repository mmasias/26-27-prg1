import java.util.Scanner;

public class Reto003 {

    static final int FILAS = 14;
    static final int COLUMNAS = 22;
    static final int NUM_GALLINAS = 5;

    static int[][] mundo = new int[FILAS][COLUMNAS];

    static int campesinoFila = 7;
    static int campesinoColumna = 12;

    static int[][] gallinas = {
        {1, 19},
        {3, 4},
        {9, 14},
        {10, 2},
        {12, 15}
    };

    static boolean[] gallinaCapturada = new boolean[NUM_GALLINAS];

    static int turno = 0;
    static int capturadas = 0;

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        inicializarMundo();

        char tecla = ' ';

        while (capturadas < NUM_GALLINAS && tecla != 'Q') {

            dibujarMundo();

            System.out.print("WASD (Q para salir) > ");

            tecla = teclado.nextLine().toUpperCase().charAt(0);

            if (tecla == 'Q') {
                break;
            }

            moverCampesino(tecla);
            moverGallinas();

            turno++;
        }

        dibujarMundo();

        if (capturadas == NUM_GALLINAS) {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        } else {
            System.out.println("Partida abandonada.");
        }
    }

    static void inicializarMundo() {

        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                mundo[f][c] = 0;
            }
        }

        for (int c = 0; c < COLUMNAS; c++) {
            mundo[0][c] = 1;
            mundo[FILAS - 1][c] = 1;
        }

        for (int f = 0; f < FILAS; f++) {
            mundo[f][0] = 1;
            mundo[f][COLUMNAS - 1] = 1;
        }

        for (int c = 2; c <= 6; c++) {
            ponerTerreno(2, c, 1);
        }

        ponerTerreno(3, 2, 1);
        ponerTerreno(3, 6, 1);
        ponerTerreno(4, 2, 1);

        ponerTerreno(5, 2, 1);
        ponerTerreno(5, 3, 1);
        ponerTerreno(5, 4, 1);
        ponerTerreno(5, 6, 1);

        ponerTerreno(6, 17, 1);
        ponerTerreno(6, 18, 1);
        ponerTerreno(6, 19, 1);
        ponerTerreno(7, 19, 1);
        ponerTerreno(8, 13, 1);
        ponerTerreno(8, 14, 1);
        ponerTerreno(8, 19, 1);
        ponerTerreno(9, 12, 1);
        ponerTerreno(10, 12, 1);

        ponerTerreno(1, 11, 2);
        ponerTerreno(1, 12, 2);
        ponerTerreno(2, 11, 2);
        ponerTerreno(5, 9, 2);
        ponerTerreno(6, 9, 2);
        ponerTerreno(6, 10, 2);
        ponerTerreno(6, 11, 2);
        ponerTerreno(7, 1, 2);
        ponerTerreno(8, 1, 2);
        ponerTerreno(8, 2, 2);
        ponerTerreno(9, 16, 2);
        ponerTerreno(10, 9, 2);
        ponerTerreno(10, 16, 2);
        ponerTerreno(10, 17, 2);
        ponerTerreno(10, 18, 2);
        ponerTerreno(11, 9, 2);
        ponerTerreno(11, 10, 2);
        ponerTerreno(11, 11, 2);
        ponerTerreno(11, 16, 2);

        ponerTerreno(2, 15, 3);
        ponerTerreno(2, 16, 3);
        ponerTerreno(2, 17, 3);
        ponerTerreno(3, 15, 3);
        ponerTerreno(3, 16, 3);
        ponerTerreno(3, 17, 3);
        ponerTerreno(3, 18, 3);
        ponerTerreno(4, 15, 3);

        ponerTerreno(8, 5, 3);
        ponerTerreno(8, 6, 3);
        ponerTerreno(9, 4, 3);
        ponerTerreno(9, 5, 3);
        ponerTerreno(9, 6, 3);
        ponerTerreno(9, 7, 3);
        ponerTerreno(9, 8, 3);
        ponerTerreno(10, 5, 3);
        ponerTerreno(10, 6, 3);

        ponerTerreno(3, 3, 4);
        ponerTerreno(11, 20, 4);
    }

    static void ponerTerreno(int fila, int columna, int valor) {
        mundo[fila][columna] = valor;
    }

    static void dibujarMundo() {

        limpiarPantalla();

        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {

                if (f == campesinoFila && c == campesinoColumna) {
                    System.out.print("_O_");
                } else if (hayGallina(f, c)) {
                    System.out.print(" G ");
                } else {
                    switch (mundo[f][c]) {
                        case 0:
                            System.out.print(" . ");
                            break;
                        case 1:
                            System.out.print("[#]");
                            break;
                        case 2:
                            System.out.print("^Y^");
                            break;
                        case 3:
                            System.out.print("~~~");
                            break;
                        case 4:
                            System.out.print("(U)");
                            break;
                    }
                }
            }
            System.out.println();
        }

        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/5");
    }

    static boolean hayGallina(int fila, int columna) {
        for (int i = 0; i < NUM_GALLINAS; i++) {
            if (!gallinaCapturada[i] && gallinas[i][0] == fila && gallinas[i][1] == columna) {
                return true;
            }
        }
        return false;
    }

    static void moverCampesino(char tecla) {

        int nuevaFila = campesinoFila;
        int nuevaColumna = campesinoColumna;

        switch (tecla) {
            case 'W':
                nuevaFila--;
                break;
            case 'A':
                nuevaColumna--;
                break;
            case 'S':
                nuevaFila++;
                break;
            case 'D':
                nuevaColumna++;
                break;
        }

        if (mundo[nuevaFila][nuevaColumna] == 0 || mundo[nuevaFila][nuevaColumna] == 4) {
            campesinoFila = nuevaFila;
            campesinoColumna = nuevaColumna;

            for (int i = 0; i < NUM_GALLINAS; i++) {
                if (!gallinaCapturada[i] && gallinas[i][0] == campesinoFila && gallinas[i][1] == campesinoColumna) {
                    gallinaCapturada[i] = true;
                    capturadas++;
                }
            }
        }
    }

    static void moverGallinas() {

        int[] movimientosFila = {-1, 1, 0, 0, 0};
        int[] movimientosColumna = {0, 0, -1, 1, 0};

        for (int i = 0; i < NUM_GALLINAS; i++) {

            if (gallinaCapturada[i]) {
                continue;
            }

            int movimiento = (int) (Math.random() * 5);

            int nuevaFila = gallinas[i][0] + movimientosFila[movimiento];
            int nuevaColumna = gallinas[i][1] + movimientosColumna[movimiento];

            int terreno = mundo[nuevaFila][nuevaColumna];

            if (terreno == 0 || terreno == 3 || terreno == 4) {

                if (!(nuevaFila == campesinoFila && nuevaColumna == campesinoColumna)
                        && !hayOtraGallina(i, nuevaFila, nuevaColumna)) {

                    gallinas[i][0] = nuevaFila;
                    gallinas[i][1] = nuevaColumna;

                    if (terreno == 4) {
                        int[] otraBoca = buscarOtraBoca(nuevaFila, nuevaColumna);

                        if (otraBoca != null
                                && !(otraBoca[0] == campesinoFila && otraBoca[1] == campesinoColumna)
                                && !hayOtraGallina(i, otraBoca[0], otraBoca[1])) {

                            gallinas[i][0] = otraBoca[0];
                            gallinas[i][1] = otraBoca[1];
                        }
                    }
                }
            }
        }
    }

    static boolean hayOtraGallina(int indice, int fila, int columna) {

        for (int i = 0; i < NUM_GALLINAS; i++) {
            if (i != indice && !gallinaCapturada[i]
                    && gallinas[i][0] == fila && gallinas[i][1] == columna) {
                return true;
            }
        }

        return false;
    }

    static int[] buscarOtraBoca(int fila, int columna) {

        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (mundo[f][c] == 4 && (f != fila || c != columna)) {
                    return new int[]{f, c};
                }
            }
        }

        return null;
    }

    static void limpiarPantalla() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
}