package entregas.herranzIzan;

import java.util.Scanner;

public class Gallinas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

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

        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = {
            {3, 4},
            {1, 19},
            {10, 2},
            {12, 15},
            {9, 15}
        };

        int turno = 0;
        int gallinasCapturadas = 0;

        int fila = 0;

        while (fila < mundo.length) {
            int columna = 0;

            while (columna < mundo[fila].length) {

                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print("_O_");
                } else {
                    boolean hayGallina = false;
                    int gallinaActual = 0;

                    while (gallinaActual < gallinas.length) {

                        if (gallinas[gallinaActual][0] == fila
                                && gallinas[gallinaActual][1] == columna) {
                            hayGallina = true;
                        }

                        gallinaActual++;
                    }

                    if (hayGallina == true) {
                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[mundo[fila][columna]]);
                    }
                }

                columna++;
            }

            System.out.println();
            fila++;
        }

        System.out.println("Turno " + turno
                + " | Gallinas capturadas: " + gallinasCapturadas + "/5");

        teclado.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}


    

