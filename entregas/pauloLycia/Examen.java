import java.util.Scanner;

public class Examen {

    static final int CAPTURADA = -1;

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

        int turno = 0;
        int capturadas = 0;
        boolean jugando = true;
        boolean abandonada = false;

        while (jugando) {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
            mostrarEstado(turno, capturadas, gallinas.length);
            System.out.print("WASD (Q para salir) > ");
            String tecla = entrada.nextLine().toLowerCase();

            if (tecla.equals("q")) {
                abandonada = true;
                jugando = false;
            } else {
                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (tecla.equals("w")) {
                    nuevaFila--;
                } else if (tecla.equals("s")) {
                    nuevaFila++;
                } else if (tecla.equals("a")) {
                    nuevaColumna--;
                } else if (tecla.equals("d")) {
                    nuevaColumna++;
                }

                if (campesinoPuedePisar(mundo[nuevaFila][nuevaColumna])) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                capturadas = capturadas + capturarGallinas(gallinas, filaCampesino, columnaCampesino);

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

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
