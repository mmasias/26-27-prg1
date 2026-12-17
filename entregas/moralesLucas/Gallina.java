
import java.util.Scanner;

public class Gallina {

    static int[][] mundo = {
        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
        {1,0,0,0,0,0,0,0,0,0,2,2,0,0,0,0,0,0,0,0,0,1},
        {1,0,1,1,1,1,1,0,0,0,0,2,0,0,0,3,3,3,0,0,0,1},
        {1,0,1,4,0,0,1,0,0,0,0,0,0,0,0,3,3,3,3,0,0,1},
        {1,0,1,0,0,0,0,0,0,0,0,0,0,0,0,3,3,0,0,0,0,1},
        {1,0,1,1,1,0,1,0,0,2,0,0,0,0,0,0,0,0,0,0,0,1},
        {1,0,0,0,0,0,0,0,2,2,2,0,0,0,0,0,1,1,1,0,1,1},
        {1,2,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0,0,0,0,1,1},
        {1,2,2,0,0,3,3,0,0,0,0,0,1,1,0,0,0,0,1,0,1,1},
        {1,0,0,0,3,3,3,3,0,0,0,0,1,0,0,0,2,0,0,0,0,1},
        {1,0,0,0,0,3,3,0,0,2,0,0,1,0,0,0,2,2,2,0,0,1},
        {1,0,0,0,0,0,0,0,0,2,2,2,0,0,0,0,2,0,0,0,4,1},
        {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
    };

    static int filaCampesino = 7;
    static int columnaCampesino = 12;

    static int[][] gallinas = {
        {1,19},
        {3,4},
        {9,14},
        {10,2},
        {12,15}
    };

    static int capturadas = 0;
    static int turno = 0;
    static final int TOTAL_GALLINAS = 5;

    static void limpiarPantalla() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }

    static void dibujarMundo() {

        for (int fila = 0; fila < mundo.length; fila++) {

            for (int columna = 0; columna < mundo[fila].length; columna++) {

                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print("_O_");
                } else if (hayGallina(fila, columna)) {
                    System.out.print(" G ");
                } else {
                    dibujarTerreno(mundo[fila][columna]);
                }
            }

            System.out.println();
        }

        System.out.println("Turno: " + turno +
                " | Gallinas capturadas: " + capturadas + "/" + TOTAL_GALLINAS);
    }

    static void dibujarTerreno(int terreno) {

        switch (terreno) {

            case 0:
                System.out.print(" . ");
                break;

            case 1:
                System.out.print("[#]");
                break;

            case 2:
                System.out.print("^Y^");
                break;

            case 3:
                System.out.print("~~~");
                break;

            case 4:
                System.out.print("(U)");
                break;
        }
    }


