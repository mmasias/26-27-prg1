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

        int turno = 0;
        int capturadas = 0;

        Scanner teclado = new Scanner(System.in);

        while (capturadas < gallinas.length) {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
            System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + gallinas.length);
            System.out.print("WASD (Q para salir) > ");

            if (!teclado.hasNextLine()) {
                break;
            }

            String tecla = teclado.nextLine().trim().toUpperCase();
            if (tecla.equals("Q")) {
                break;
            }

            int nuevaFila = filaCampesino;
            int nuevaColumna = columnaCampesino;

            switch (tecla) {
                case "W":
                    nuevaFila--;
                    break;
                case "A":
                    nuevaColumna--;
                    break;
                case "S":
                    nuevaFila++;
                    break;
                case "D":
                    nuevaColumna++;
                    break;
                default:
                    break;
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

            moverGallinas(mundo, gallinas, filaCampesino, columnaCampesino);
            turno++;
        }

        limpiarPantalla();
        dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas);
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + gallinas.length);
        if (capturadas == gallinas.length) {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        } else {
            System.out.println("Partida abandonada.");
        }
        teclado.close();
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino,
            int columnaCampesino, int[][] gallinas) {
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                String dibujo = mosaicos[mundo[fila][columna]];

                for (int i = 0; i < gallinas.length; i++) {
                    if (gallinas[i][0] == fila && gallinas[i][1] == columna) {
                        dibujo = " G ";
                    }
                }

                if (fila == filaCampesino && columna == columnaCampesino) {
                    dibujo = "_O_";
                }

                System.out.print(dibujo);
            }
            System.out.println();
        }
    }

    static void moverGallinas(int[][] mundo, int[][] gallinas, int filaCampesino,
            int columnaCampesino) {
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] == -1) {
                continue;
            }

            int fila = gallinas[i][0];
            int columna = gallinas[i][1];
            int movimiento = (int) (Math.random() * 5);

            switch (movimiento) {
                case 0:
                    fila--;
                    break;
                case 1:
                    fila++;
                    break;
                case 2:
                    columna--;
                    break;
                case 3:
                    columna++;
                    break;
                default:
                    continue;
            }

            int terreno = mundo[fila][columna];
            if (terreno != 1 && terreno != 2
                    && !casillaOcupada(gallinas, fila, columna, filaCampesino, columnaCampesino)) {
                gallinas[i][0] = fila;
                gallinas[i][1] = columna;

                if (terreno == 4) {
                    usarTobogan(mundo, gallinas, i, filaCampesino, columnaCampesino);
                }
            }
        }
    }

    static void usarTobogan(int[][] mundo, int[][] gallinas, int indice,
            int filaCampesino, int columnaCampesino) {
        int filaEntrada = gallinas[indice][0];
        int columnaEntrada = gallinas[indice][1];

        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (mundo[fila][columna] == 4
                        && (fila != filaEntrada || columna != columnaEntrada)) {
                    if (!casillaOcupada(gallinas, fila, columna, filaCampesino, columnaCampesino)) {
                        gallinas[indice][0] = fila;
                        gallinas[indice][1] = columna;
                    }
                    return;
                }
            }
        }
    }

    static boolean casillaOcupada(int[][] gallinas, int fila, int columna,
            int filaCampesino, int columnaCampesino) {
        if (fila == filaCampesino && columna == columnaCampesino) {
            return true;
        }

        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] == fila && gallinas[i][1] == columna) {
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
