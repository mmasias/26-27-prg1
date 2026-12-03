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

        int[][] gallinas = {
                { 3, 4 },
                { 1, 19 },
                { 10, 2 },
                { 12, 15 },
                { 9, 15 }
        };

        Scanner teclado = new Scanner(System.in);

        int turno = 0;
        int capturadas = 0;
        boolean salir = false;

        while (capturadas < 5 && !salir) {

            limpiarPantalla();

            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas);

            System.out.println("Turno " + turno
                    + " | Gallinas capturadas: " + capturadas + "/5");

            System.out.print("WASD (Q para salir) > ");

            String entrada = teclado.nextLine();

            char tecla = ' ';

            if (!entrada.isEmpty()) {
                tecla = Character.toUpperCase(entrada.charAt(0));
            }

            // Salir del juego
            if (tecla == 'Q') {
                salir = true;
            } else {

                // Movimiento del campesino
                int[] nuevaPosicion = moverCampesino(
                        mundo, filaCampesino, columnaCampesino, tecla);

                filaCampesino = nuevaPosicion[0];
                columnaCampesino = nuevaPosicion[1];

                // Comprobar si ha capturado una gallina
                if (capturarGallina(gallinas,
                        filaCampesino, columnaCampesino)) {
                    capturadas++;
                }

                // Movimiento de las gallinas
                moverGallinas(mundo, gallinas,
                        filaCampesino, columnaCampesino);

                turno++;
            }
        }

        // Dibujar el mundo por última vez
        limpiarPantalla();

        dibujarMundo(mundo, mosaicos, filaCampesino,
                columnaCampesino, gallinas);

        if (capturadas == 5) {
            System.out.println("Todas las gallinas capturadas en "
                    + turno + " turnos.");
        } else {
            System.out.println("Partida abandonada.");
        }

        teclado.close();
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos,
            int filaCampesino, int columnaCampesino,
            int[][] gallinas) {

        for (int i = 0; i < mundo.length; i++) {

            for (int j = 0; j < mundo[i].length; j++) {

                if (i == filaCampesino && j == columnaCampesino) {
                    System.out.print("_O_");
                } else if (hayGallina(gallinas, i, j)) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[i][j]]);
                }
            }

            System.out.println();
        }
    }

    static boolean hayGallina(int[][] gallinas, int fila, int columna) {

        for (int i = 0; i < gallinas.length; i++) {

            if (gallinas[i][0] == fila &&
                    gallinas[i][1] == columna) {
                return true;
            }
        }

        return false;
    }

    static int[] moverCampesino(int[][] mundo,
            int fila, int columna, char tecla) {

        int nuevaFila = fila;
        int nuevaColumna = columna;

        switch (tecla) {

            case 'W':
                nuevaFila--;
                break;

            case 'S':
                nuevaFila++;
                break;

            case 'A':
                nuevaColumna--;
                break;

            case 'D':
                nuevaColumna++;
                break;
        }

        // El campesino solo puede pisar hierba y tobogán
        if (mundo[nuevaFila][nuevaColumna] == 0 ||
                mundo[nuevaFila][nuevaColumna] == 4) {

            fila = nuevaFila;
            columna = nuevaColumna;
        }

        return new int[] { fila, columna };
    }

    static boolean capturarGallina(int[][] gallinas,
            int fila, int columna) {

        for (int i = 0; i < gallinas.length; i++) {

            if (gallinas[i][0] == fila &&
                    gallinas[i][1] == columna) {

                // Marcar gallina como capturada
                gallinas[i][0] = -1;
                gallinas[i][1] = -1;

                return true;
            }
        }

        return false;
    }

    static void moverGallinas(int[][] mundo, int[][] gallinas,
            int filaCampesino, int columnaCampesino) {

        for (int i = 0; i < gallinas.length; i++) {

            // Saltar gallinas capturadas
            if (gallinas[i][0] == -1) {
                continue;
            }

            int fila = gallinas[i][0];
            int columna = gallinas[i][1];

            int nuevaFila = fila;
            int nuevaColumna = columna;

            // Número aleatorio entre 0 y 4
            int movimiento = (int) (Math.random() * 5);

            switch (movimiento) {

                case 0:
                    nuevaFila--;
                    break;

                case 1:
                    nuevaFila++;
                    break;

                case 2:
                    nuevaColumna--;
                    break;

                case 3:
                    nuevaColumna++;
                    break;

                case 4:
                    // Quedarse quieta
                    continue;
            }

            // Comprobar si puede moverse
            if (mundo[nuevaFila][nuevaColumna] != 1 &&
                    mundo[nuevaFila][nuevaColumna] != 2 &&
                    !(nuevaFila == filaCampesino &&
                            nuevaColumna == columnaCampesino) &&
                    !ocupadaPorGallina(gallinas, nuevaFila,
                            nuevaColumna, i)) {

                fila = nuevaFila;
                columna = nuevaColumna;

                // Comprobar si ha llegado al tobogán
                if (mundo[fila][columna] == 4) {

                    int[] otraBoca = buscarOtraBoca(
                            mundo, fila, columna);

                    if (otraBoca[0] != filaCampesino ||
                            otraBoca[1] != columnaCampesino) {

                        if (!ocupadaPorGallina(gallinas,
                                otraBoca[0], otraBoca[1], i)) {

                            fila = otraBoca[0];
                            columna = otraBoca[1];
                        }
                    }
                }

                gallinas[i][0] = fila;
                gallinas[i][1] = columna;
            }
        }
    }

    static boolean ocupadaPorGallina(int[][] gallinas,
            int fila, int columna, int indiceExcluir) {

        for (int i = 0; i < gallinas.length; i++) {

            if (i != indiceExcluir &&
                    gallinas[i][0] == fila &&
                    gallinas[i][1] == columna) {

                return true;
            }
        }

        return false;
    }

    static int[] buscarOtraBoca(int[][] mundo,
            int filaActual, int columnaActual) {

        for (int i = 0; i < mundo.length; i++) {

            for (int j = 0; j < mundo[i].length; j++) {

                if (mundo[i][j] == 4 &&
                        (i != filaActual || j != columnaActual)) {

                    return new int[] { i, j };
                }
            }
        }

        return new int[] { filaActual, columnaActual };
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}