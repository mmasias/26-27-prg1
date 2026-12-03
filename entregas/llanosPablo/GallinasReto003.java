package entregas.llanosPablo;

import java.util.Scanner;

public class GallinasReto003 {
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

        Scanner scanner = new Scanner(System.in);
        int turno = 0;
        int capturadas = 0;
        boolean abandonada = false;

        while (capturadas < gallinas.length && !abandonada) {
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, turno, capturadas);
            System.out.print("WASD (Q para salir) > ");
            String entrada = scanner.nextLine();
            char tecla = ' ';
            if (entrada.length() > 0) {
                tecla = Character.toLowerCase(entrada.charAt(0));
            }

            if (tecla == 'q') {
                abandonada = true;
            } else {
                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (tecla == 'w') {
                    nuevaFila--;
                } else if (tecla == 'a') {
                    nuevaColumna--;
                } else if (tecla == 's') {
                    nuevaFila++;
                } else if (tecla == 'd') {
                    nuevaColumna++;
                }

                int terreno = mundo[nuevaFila][nuevaColumna];
                if (terreno == 0 || terreno == 4) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                for (int i = 0; i < gallinas.length; i++) {
                    if (gallinas[i][0] == filaCampesino && gallinas[i][1] == columnaCampesino) {
                        gallinas[i][0] = -1;
                        gallinas[i][1] = -1;
                        capturadas++;
                    }
                }

                for (int i = 0; i < gallinas.length; i++) {
                    if (gallinas[i][0] != -1) {
                        int movimiento = (int) (Math.random() * 5);
                        int filaDestino = gallinas[i][0];
                        int columnaDestino = gallinas[i][1];

                        if (movimiento == 0) {
                            filaDestino--;
                        } else if (movimiento == 1) {
                            filaDestino++;
                        } else if (movimiento == 2) {
                            columnaDestino--;
                        } else if (movimiento == 3) {
                            columnaDestino++;
                        }

                        int terrenoDestino = mundo[filaDestino][columnaDestino];
                        if ((terrenoDestino == 0 || terrenoDestino == 3 || terrenoDestino == 4)
                                && !(filaDestino == filaCampesino && columnaDestino == columnaCampesino)
                                && !hayGallina(gallinas, filaDestino, columnaDestino, i)) {
                            gallinas[i][0] = filaDestino;
                            gallinas[i][1] = columnaDestino;
                        }
                    }
                }
                turno++;
            }
        }

        dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, turno, capturadas);
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        }

    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino, int columnaCampesino,
            int[][] gallinas, int turno, int capturadas) {
        limpiarPantalla();
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print("_O_");
                } else if (hayGallina(gallinas, fila, columna, -1)) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + gallinas.length);
    }

    static boolean hayGallina(int[][] gallinas, int fila, int columna, int ignorar) {
        for (int i = 0; i < gallinas.length; i++) {
            if (i != ignorar && gallinas[i][0] == fila && gallinas[i][1] == columna) {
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
