import java.util.Scanner;

public class Gallinas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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
        boolean[] capturadas = new boolean[gallinas.length];

        int turnos = 0;
        int totalCapturadas = 0;
        boolean jugando = true;
        boolean abandonada = false;

        while (jugando) {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, capturadas, turnos, totalCapturadas);

            System.out.print("WASD (Q para salir) > ");
            String tecla = scanner.nextLine();

            if (tecla.equalsIgnoreCase("Q")) {
                abandonada = true;
                jugando = false;
            } else {
                turnos++;

                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (tecla.equalsIgnoreCase("W")) {
                    nuevaFila--;
                } else if (tecla.equalsIgnoreCase("S")) {
                    nuevaFila++;
                } else if (tecla.equalsIgnoreCase("A")) {
                    nuevaColumna--;
                } else if (tecla.equalsIgnoreCase("D")) {
                    nuevaColumna++;
                }

                if (puedePisarCampesino(mundo[nuevaFila][nuevaColumna])) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                int indiceCapturada = indiceGallinaEn(filaCampesino, columnaCampesino, gallinas, capturadas);
                if (indiceCapturada != -1) {
                    capturadas[indiceCapturada] = true;
                    totalCapturadas++;
                }

                if (totalCapturadas == gallinas.length) {
                    jugando = false;
                } else {
                    moverGallinas(mundo, gallinas, capturadas, filaCampesino, columnaCampesino);
                }
            }
        }

        limpiarPantalla();
        dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, capturadas, turnos, totalCapturadas);
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turnos + " turnos.");
        }
        scanner.close();
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino, int columnaCampesino, int[][] gallinas, boolean[] capturadas, int turnos, int totalCapturadas) {
        final int NO_ENCONTRADA = -1;

        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (f == filaCampesino && c == columnaCampesino) {
                    System.out.print("_O_");
                } else if (indiceGallinaEn(f, c, gallinas, capturadas) != NO_ENCONTRADA) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[f][c]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turnos + " | Gallinas capturadas: " + totalCapturadas + "/" + gallinas.length);
    }

    static int indiceGallinaEn(int fila, int columna, int[][] gallinas, boolean[] capturadas) {
        final int FILA = 0;
        final int COLUMNA = 1;
        final int NO_ENCONTRADA = -1;

        int indiceEncontrada = NO_ENCONTRADA;
        for (int i = 0; i < gallinas.length && indiceEncontrada == NO_ENCONTRADA; i++) {
            if (!capturadas[i] && gallinas[i][FILA] == fila && gallinas[i][COLUMNA] == columna) {
                indiceEncontrada = i;
            }
        }
        return indiceEncontrada;
    }

    static boolean puedePisarCampesino(int terreno) {
        final int HIERBA = 0;
        final int BOCA_TOBOGAN = 4;

        return terreno == HIERBA || terreno == BOCA_TOBOGAN;
    }

    static boolean puedePisarGallina(int terreno) {
        final int HIERBA = 0;
        final int AGUA = 3;
        final int BOCA_TOBOGAN = 4;

        return terreno == HIERBA || terreno == AGUA || terreno == BOCA_TOBOGAN;
    }

    static void moverGallinas(int[][] mundo, int[][] gallinas, boolean[] capturadas, int filaCampesino, int columnaCampesino) {
        final int FILA = 0;
        final int COLUMNA = 1;
        final int NO_ENCONTRADA = -1;
        final int OPCIONES_MOVIMIENTO = 5;
        final int QUIETA = 4;

        for (int i = 0; i < gallinas.length; i++) {
            if (!capturadas[i]) {
                int direccion = (int) (Math.random() * OPCIONES_MOVIMIENTO);

                if (direccion != QUIETA) {
                    int destinoFila = gallinas[i][FILA];
                    int destinoColumna = gallinas[i][COLUMNA];

                    if (direccion == 0) {
                        destinoFila--;
                    } else if (direccion == 1) {
                        destinoFila++;
                    } else if (direccion == 2) {
                        destinoColumna--;
                    } else if (direccion == 3) {
                        destinoColumna++;
                    }

                    boolean ocupadaPorCampesino = destinoFila == filaCampesino && destinoColumna == columnaCampesino;
                    boolean ocupadaPorGallina = indiceGallinaEn(destinoFila, destinoColumna, gallinas, capturadas) != NO_ENCONTRADA;

                    if (puedePisarGallina(mundo[destinoFila][destinoColumna]) && !ocupadaPorCampesino && !ocupadaPorGallina) {
                        gallinas[i][FILA] = destinoFila;
                        gallinas[i][COLUMNA] = destinoColumna;
                    }
                }
            }
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}