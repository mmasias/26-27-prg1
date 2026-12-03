import java.util.Scanner;

class Examen {
    public static void main(String[] args) {
        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        int[] contadormaterial = { 450, 0, 0, 0 };
        int filas = 15;
        int columnas = 30;

        int[] cursor = { 7, 15, 1, 1 };
        int[][] mundo = new int[filas][columnas];
        do {
            limpiarPantalla();
            DibujarMundo(cursor[0], cursor[1], cursor[2], mosaicos, materiales, contadormaterial, mundo, filas, columnas);
            MoverCursor(cursor, filas, columnas);
            if (cursor[3] == 2) {
                PedirMaterial(mundo, contadormaterial, cursor[0], cursor[1], cursor[2]);
                cursor[3] = 1;
            }
        } while (cursor[3] != 0);

        ImprimirMundo(mundo, filas, columnas);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void MoverCursor(int[] cursor, int filas, int columnas) {
        Scanner sc = new Scanner(System.in);
        System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
        String MovimientoCursor = sc.nextLine();
        if (MovimientoCursor.equalsIgnoreCase("w") && cursor[0] - 1 >= 0) {
            cursor[0]--;
        } else if (MovimientoCursor.equalsIgnoreCase("a") && cursor[1] - 1 >= 0) {
            cursor[1]--;
        } else if (MovimientoCursor.equalsIgnoreCase("s") && cursor[0] + 1 < filas) {
            cursor[0]++;
        } else if (MovimientoCursor.equalsIgnoreCase("d") && cursor[1] + 1 < columnas) {
            cursor[1]++;
        } else if (MovimientoCursor.equals("0") || MovimientoCursor.equals("1") || MovimientoCursor.equals("2") || MovimientoCursor.equals("3")) {
            cursor[2] = Integer.parseInt(MovimientoCursor);
        } else if (MovimientoCursor.equalsIgnoreCase("e")) {
            cursor[3] = 2;
        } else if (MovimientoCursor.equalsIgnoreCase("q")) {
            cursor[3] = 0;
        }
    }

    static void PedirMaterial(int[][] mundo, int[] contadormaterial, int filaCursor, int columnaCursor, int materialElegido) {
        if (mundo[filaCursor][columnaCursor] != materialElegido) {
            contadormaterial[mundo[filaCursor][columnaCursor]]--;
            contadormaterial[materialElegido]++;
            mundo[filaCursor][columnaCursor] = materialElegido;
        }
    }

    static void DibujarMundo(int filacursor, int columnaCursor, int materialElegido, String[] mosaicos, String[] materiales, int[] contadormaterial, int[][] mundo, int filas, int columnas) {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i == filacursor && j == columnaCursor) {
                    System.out.print("<O>");
                } else {
                    System.out.print(mosaicos[mundo[i][j]]);
                }
            }
            System.out.println();
        }
        System.out.println("Material: " + materiales[materialElegido]);
        System.out.println("suelo: " + contadormaterial[0] + " | pared: " + contadormaterial[1] + " | agua: " + contadormaterial[2] + " | árbol: " + contadormaterial[3]);
    }

    static void ImprimirMundo(int[][] mundo, int filas, int columnas) {
        System.out.println("int[][] mundo = {");
        for (int i = 0; i < filas; i++) {
            System.out.print("        { ");
            for (int j = 0; j < columnas; j++) {
                System.out.print(mundo[i][j]);
                if (j < columnas - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print(" }");
            if (i < filas - 1) {
                System.out.println(",");
            } else {
                System.out.println();
            }
        }
        System.out.println("};");
    }
}