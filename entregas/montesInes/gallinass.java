package entregas.montesInes;

import java.util.Scanner;

public class gallinass {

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

        int[][] posicionGallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        int turno = 0;
        int capturadas = 0;

        limpiarPantalla();
        for (int fila = 0; fila < mundo.length; fila++) {

            for (int columna = 0; columna < mundo[fila].length; columna++) {

                boolean hayGallina = false;

                for (int i = 0; i < posicionGallinas.length; i++) {

                    if (posicionGallinas[i][0] == fila && posicionGallinas[i][1] == columna) {
                        hayGallina = true;
                    }
                }

                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print("_O_");

                } else if (hayGallina) {

                    System.out.print(" G ");
                } else {

                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + posicionGallinas.length);

        Scanner sc = new Scanner(System.in);
        boolean seguir = true;

        while (seguir) {

            limpiarPantalla();
            for (int f = 0; f < mundo.length; f++) {
                for (int c = 0; c < mundo[f].length; c++) {

                    boolean hayGallina = false;
                    for (int i = 0; i < posicionGallinas.length; i++) {

                        if (posicionGallinas[i][0] == f && posicionGallinas[i][1] == c) {
                            hayGallina = true;
                        }
                    }

                    if (f == filaCampesino && c == columnaCampesino) {

                        System.out.print("_O_");
                    } else if (hayGallina) {

                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[mundo[f][c]]);
                    }
                }
                System.out.println();
            }
            System.out.println(
                    "Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + posicionGallinas.length);

            System.out.print("Pulsa WASD (pincha en Q para salir): ");

            String tecla = sc.nextLine();

            if (tecla.equalsIgnoreCase("W")) {

                filaCampesino--;
            } else if (tecla.equalsIgnoreCase("S")) {

                filaCampesino++;
            } else if (tecla.equalsIgnoreCase("A")) {

                columnaCampesino--;
            } else if (tecla.equalsIgnoreCase("D")) {

                columnaCampesino++;
            } else if (tecla.equalsIgnoreCase("Q")) {
                seguir = false;
            }

           // falta mover int[] nuevaPosicion =  mover ( tecla, filaCampesino, columnaCampesino);
            int nuevafila = nuevaPosicion[0];
            int nuevacolumna = nuevaPosicion[1];

            if (mundo[nuevafila][nuevacolumna] == 0 || mundo[nuevafila][nuevacolumna] == 4) {
                filaCampesino = nuevafila;
                columnaCampesino = nuevacolumna;
            }
        }

    }

    }

    // Puedo hacer método para pintar el mundo

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
