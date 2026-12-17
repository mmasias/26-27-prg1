package entregas.herranzIzan;

import java.util.Scanner;

public class Gallinas {
    
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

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

        System.out.println("EL CAMPESINO Y LAS GALLINAS");
        System.out.println("Gallinas por capturar: 5");
        System.out.println("Turno: " + turno);

        teclado.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
}
