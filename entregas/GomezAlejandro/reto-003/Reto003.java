import java.util.Scanner;

public class Reto003 {
    public static void main(String[] args) {
        int[][] mundo = {
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,0,0,0,0,0,0,2,2,0,0,0,0,0,0,0,0,0,1},
            {1,0,1,1,1,1,1,0,0,0,0,2,0,0,0,3,3,3,0,0,0,1},
            {1,0,1,4,0,0,1,0,0,0,0,0,0,0,3,3,3,3,3,0,0,1},
            {1,0,1,0,0,0,0,0,0,0,0,0,0,0,0,3,3,3,0,0,0,1},
            {1,0,1,1,1,0,1,0,0,2,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,2,2,2,0,0,0,0,0,0,1,1,1,0,1},
            {1,2,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0,0,0,1,0,1},
            {1,2,2,0,0,3,3,0,0,0,0,0,0,1,1,0,0,0,0,1,0,1},
            {1,0,0,0,3,3,3,3,0,0,0,0,0,1,0,0,0,2,0,0,0,1},
            {1,0,0,0,0,3,3,0,0,0,2,0,0,1,0,0,2,2,2,0,0,1},
            {1,0,0,0,0,0,0,0,0,2,2,2,0,0,0,0,0,2,0,0,4,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
        };

        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};
        int filaCampesino = 7;
        int columnaCampesino = 11;
        int gallinasCapturadas = 0;

        int[][] gallinas = new int[5][2];

        for (int i = 0; i < gallinas.length; i++) {
            int fila = 0;
            int columna = 0;
            boolean libre = false;

            while (!libre) {
                fila = (int)(Math.random() * mundo.length);
                columna = (int)(Math.random() * mundo[fila].length);
                libre = mundo[fila][columna] == 0;

                if (fila == filaCampesino && columna == columnaCampesino) {
                    libre = false;
                }

                for (int j = 0; j < i; j++) {
                    if (gallinas[j][0] == fila && gallinas[j][1] == columna) {
                        libre = false;
                    }
                }
            }

            gallinas[i][0] = fila;
            gallinas[i][1] = columna;
        }

        Scanner scanner = new Scanner(System.in);

        while (gallinasCapturadas < gallinas.length) {
            limpiarPantalla();

            for (int fila = 0; fila < mundo.length; fila++) {
                for (int columna = 0; columna < mundo[fila].length; columna++) {
                    if (fila == filaCampesino && columna == columnaCampesino) {
                        System.out.print("(_O_)");
                    } else {
                        boolean hayGallina = false;

                        for (int i = 0; i < gallinas.length; i++) {
                            if (gallinas[i][0] == fila && gallinas[i][1] == columna) {
                                hayGallina = true;
                            }
                        }

                        if (hayGallina) {
                            System.out.print(" G ");
                        } else {
                            System.out.print(mosaicos[mundo[fila][columna]]);
                        }
                    }
                }
                System.out.println();
            }

            System.out.println("Gallinas capturadas: " + gallinasCapturadas);
            System.out.print("WASD para mover, Q para salir: ");

            String tecla = scanner.nextLine();

            if (tecla.equalsIgnoreCase("q")) {
                break;
            }

            int nuevaFila = filaCampesino;
            int nuevaColumna = columnaCampesino;

            if (tecla.equalsIgnoreCase("w")) {
                nuevaFila--;
            }

            if (tecla.equalsIgnoreCase("s")) {
                nuevaFila++;
            }

            if (tecla.equalsIgnoreCase("a")) {
                nuevaColumna--;
            }

            if (tecla.equalsIgnoreCase("d")) {
                nuevaColumna++;
            }

            if (nuevaFila >= 0 && nuevaFila < mundo.length
                    && nuevaColumna >= 0
                    && nuevaColumna < mundo[nuevaFila].length) {
                if (mundo[nuevaFila][nuevaColumna] != 1) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }
            }

            for (int i = 0; i < gallinas.length; i++) {
                if (gallinas[i][0] == filaCampesino
                        && gallinas[i][1] == columnaCampesino) {
                    gallinasCapturadas++;
                    gallinas[i][0] = -1;
                    gallinas[i][1] = -1;
                }
            }
        }

        scanner.close();
        System.out.println("Gallinas capturadas: " + gallinasCapturadas);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}