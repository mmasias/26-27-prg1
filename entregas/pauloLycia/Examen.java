import java.util.Scanner;

public class Examen {

    static final int CAPTURADA = -1;
    static final int BOCA = 4;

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

        Scanner entrada = new Scanner(System.in);

        int[] bocaA = buscarBoca(mundo, 0);
        int[] bocaB = buscarBoca(mundo, 1);

        int turno = 0;
        int capturadas = 0;
        boolean jugando = true;
        boolean abandonada = false;

        while (jugando) {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
            mostrarEstado(turno, capturadas, gallinas.length);
            System.out.print("WASD (Q para salir) > ");
            String tecla = entrada.nextLine();

            if (tecla.equalsIgnoreCase("q")) {
                abandonada = true;
                jugando = false;
            } else {
                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (tecla.equalsIgnoreCase("w")) {
                    nuevaFila--;
                } else if (tecla.equalsIgnoreCase("s")) {
                    nuevaFila++;
                } else if (tecla.equalsIgnoreCase("a")) {
                    nuevaColumna--;
                } else if (tecla.equalsIgnoreCase("d")) {
                    nuevaColumna++;
                }

                if (campesinoPuedePisar(mundo[nuevaFila][nuevaColumna])) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                capturadas = capturadas + capturarGallinas(gallinas, filaCampesino, columnaCampesino);

                moverGallinas(mundo, gallinas, filaCampesino, columnaCampesino, bocaA, bocaB);

                turno++;

                if (capturadas == gallinas.length) {
                    jugando = false;
                }
            }
        }

        limpiarPantalla();
        dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
        mostrarEstado(turno, capturadas, gallinas.length);

        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        }
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino, int columnaCampesino, int[][] gallinas) {
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print("_O_");
                } else if (hayGallina(gallinas, fila, columna)) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void mostrarEstado(int turno, int capturadas, int totalGallinas) {
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + totalGallinas);
    }

    static boolean campesinoPuedePisar(int terreno) {
        return terreno == 0 || terreno == 4;
    }

    static boolean gallinaPuedePisar(int terreno) {
        return terreno == 0 || terreno == 3 || terreno == 4;
    }

    static boolean hayGallina(int[][] gallinas, int fila, int columna) {
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] == fila && gallinas[i][1] == columna) {
                return true;
            }
        }
        return false;
    }

    static int capturarGallinas(int[][] gallinas, int filaCampesino, int columnaCampesino) {
        int nuevas = 0;
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] == filaCampesino && gallinas[i][1] == columnaCampesino) {
                gallinas[i][0] = CAPTURADA;
                gallinas[i][1] = CAPTURADA;
                nuevas++;
            }
        }
        return nuevas;
    }

    static boolean casillaLibre(int[][] gallinas, int fila, int columna, int filaCampesino, int columnaCampesino) {
        boolean estaElCampesino = fila == filaCampesino && columna == columnaCampesino;
        return !estaElCampesino && !hayGallina(gallinas, fila, columna);
    }

    static void moverGallinas(int[][] mundo, int[][] gallinas, int filaCampesino, int columnaCampesino, int[] bocaA, int[] bocaB) {
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] != CAPTURADA) {
                int direccion = (int) (Math.random() * 5);
                int nuevaFila = gallinas[i][0];
                int nuevaColumna = gallinas[i][1];

                if (direccion == 1) {
                    nuevaFila--;
                } else if (direccion == 2) {
                    nuevaFila++;
                } else if (direccion == 3) {
                    nuevaColumna--;
                } else if (direccion == 4) {
                    nuevaColumna++;
                }

                if (direccion != 0
                        && gallinaPuedePisar(mundo[nuevaFila][nuevaColumna])
                        && casillaLibre(gallinas, nuevaFila, nuevaColumna, filaCampesino, columnaCampesino)) {
                    gallinas[i][0] = nuevaFila;
                    gallinas[i][1] = nuevaColumna;

                    if (mundo[nuevaFila][nuevaColumna] == BOCA) {
                        usarTobogan(gallinas, i, filaCampesino, columnaCampesino, bocaA, bocaB);
                    }
                }
            }
        }
    }

    static void usarTobogan(int[][] gallinas, int i, int filaCampesino, int columnaCampesino, int[] bocaA, int[] bocaB) {
        int[] salida = bocaA;
        if (gallinas[i][0] == bocaA[0] && gallinas[i][1] == bocaA[1]) {
            salida = bocaB;
        }

        if (casillaLibre(gallinas, salida[0], salida[1], filaCampesino, columnaCampesino)) {
            gallinas[i][0] = salida[0];
            gallinas[i][1] = salida[1];
        }
    }

    static int[] buscarBoca(int[][] mundo, int numeroDeBoca) {
        int encontradas = 0;
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (mundo[fila][columna] == BOCA) {
                    if (encontradas == numeroDeBoca) {
                        int[] posicion = { fila, columna };
                        return posicion;
                    }
                    encontradas++;
                }
            }
        }
        return null;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
