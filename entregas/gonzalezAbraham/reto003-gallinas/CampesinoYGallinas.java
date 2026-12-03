import java.util.Scanner;

public class CampesinoYGallinas {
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

        final int VALLA = 1;
        final int ARBOL = 2;
        final int AGUA = 3;
        final int BOCA_TOBOGAN = 4;
        final int OPCIONES_DE_MOVIMIENTO = 5;
        final int TOTAL_GALLINAS = gallinas.length;

        int[] desplazamientoFila = { -1, 1, 0, 0, 0 };
        int[] desplazamientoColumna = { 0, 0, -1, 1, 0 };

        int[][] bocas = new int[2][2];
        int bocasEncontradas = 0;
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (mundo[fila][columna] == BOCA_TOBOGAN) {
                    bocas[bocasEncontradas][0] = fila;
                    bocas[bocasEncontradas][1] = columna;
                    bocasEncontradas++;
                }
            }
        }

        Scanner entrada = new Scanner(System.in);
        boolean[] capturada = new boolean[TOTAL_GALLINAS];
        int capturadas = 0;
        int turno = 0;
        boolean abandonada = false;

        do {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, capturada);
            System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + TOTAL_GALLINAS);
            System.out.print("WASD (Q para salir) > ");
            String tecla = entrada.nextLine().trim().toUpperCase();

            if (tecla.equals("Q")) {
                abandonada = true;
            } else {
                turno++;

                int filaDestino = filaCampesino;
                int columnaDestino = columnaCampesino;
                if (tecla.equals("W")) {
                    filaDestino--;
                } else if (tecla.equals("S")) {
                    filaDestino++;
                } else if (tecla.equals("A")) {
                    columnaDestino--;
                } else if (tecla.equals("D")) {
                    columnaDestino++;
                }
                int terrenoDestino = mundo[filaDestino][columnaDestino];
                if (terrenoDestino != VALLA && terrenoDestino != ARBOL && terrenoDestino != AGUA) {
                    filaCampesino = filaDestino;
                    columnaCampesino = columnaDestino;
                }

                for (int gallina = 0; gallina < TOTAL_GALLINAS; gallina++) {
                    if (!capturada[gallina] && gallinas[gallina][0] == filaCampesino
                            && gallinas[gallina][1] == columnaCampesino) {
                        capturada[gallina] = true;
                        capturadas++;
                    }
                }

                for (int gallina = 0; gallina < TOTAL_GALLINAS; gallina++) {
                    int opcion = (int) (Math.random() * OPCIONES_DE_MOVIMIENTO);
                    boolean seMueve = desplazamientoFila[opcion] != 0 || desplazamientoColumna[opcion] != 0;
                    if (!capturada[gallina] && seMueve) {
                        int filaGallina = gallinas[gallina][0] + desplazamientoFila[opcion];
                        int columnaGallina = gallinas[gallina][1] + desplazamientoColumna[opcion];
                        int terreno = mundo[filaGallina][columnaGallina];
                        boolean terrenoPisable = terreno != VALLA && terreno != ARBOL;
                        if (terrenoPisable && !estaOcupada(filaGallina, columnaGallina, filaCampesino,
                                columnaCampesino, gallinas, capturada)) {
                            gallinas[gallina][0] = filaGallina;
                            gallinas[gallina][1] = columnaGallina;

                            if (terreno == BOCA_TOBOGAN) {
                                int otraBoca = 0;
                                if (bocas[0][0] == filaGallina && bocas[0][1] == columnaGallina) {
                                    otraBoca = 1;
                                }
                                if (!estaOcupada(bocas[otraBoca][0], bocas[otraBoca][1], filaCampesino,
                                        columnaCampesino, gallinas, capturada)) {
                                    gallinas[gallina][0] = bocas[otraBoca][0];
                                    gallinas[gallina][1] = bocas[otraBoca][1];
                                }
                            }
                        }
                    }
                }
            }
        } while (!abandonada && capturadas < TOTAL_GALLINAS);

        limpiarPantalla();
        dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, capturada);
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + TOTAL_GALLINAS);
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        }
    }

    static boolean estaOcupada(int fila, int columna, int filaCampesino, int columnaCampesino,
            int[][] gallinas, boolean[] capturada) {
        boolean ocupada = fila == filaCampesino && columna == columnaCampesino;
        for (int gallina = 0; gallina < gallinas.length; gallina++) {
            if (!capturada[gallina] && gallinas[gallina][0] == fila && gallinas[gallina][1] == columna) {
                ocupada = true;
            }
        }
        return ocupada;
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino, int columnaCampesino,
            int[][] gallinas, boolean[] capturada) {
        final String CAMPESINO = "_O_";
        final String GALLINA = " G ";
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                boolean hayGallina = false;
                for (int gallina = 0; gallina < gallinas.length; gallina++) {
                    if (!capturada[gallina] && gallinas[gallina][0] == fila && gallinas[gallina][1] == columna) {
                        hayGallina = true;
                    }
                }
                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print(CAMPESINO);
                } else if (hayGallina) {
                    System.out.print(GALLINA);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
