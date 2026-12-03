import java.util.Scanner;

class constructor{
    static int filaCursor = 7;
    static int columnaCursor = 15;
    static int materialElegido = 1;
    static boolean EstaModificando = true;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        int filas = 15;
        int columnas = 30;
        int[] contadormaterial = { filas * columnas, 0, 0, 0 };

        int[][] mundo = new int[filas][columnas];
        do {
            limpiarPantalla();
            DibujarMundo(filaCursor, columnaCursor, mosaicos, materiales, contadormaterial, mundo, filas, columnas);
            MoverCursor(sc, mundo, contadormaterial, filas, columnas);
        } while (EstaModificando);

        ImprimirMundoJava(mundo, filas, columnas);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void MoverCursor(Scanner sc, int[][] mundo, int[] contadormaterial, int filas, int columnas) {
        System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
        String MovimientoCursor = sc.nextLine();
        if (MovimientoCursor.equalsIgnoreCase("w") && filaCursor - 1 >= 0) {
            filaCursor--;
        } else if (MovimientoCursor.equalsIgnoreCase("a") && columnaCursor - 1 >= 0) {
            columnaCursor--;
        } else if (MovimientoCursor.equalsIgnoreCase("s") && filaCursor + 1 < filas) {
            filaCursor++;
        } else if (MovimientoCursor.equalsIgnoreCase("d") && columnaCursor + 1 < columnas) {
            columnaCursor++;
        } else if (MovimientoCursor.equals("0") || MovimientoCursor.equals("1") || MovimientoCursor.equals("2") || MovimientoCursor.equals("3")) {
            materialElegido = Integer.parseInt(MovimientoCursor);
        } else if (MovimientoCursor.equalsIgnoreCase("e")) {
            PedirMaterial(mundo, contadormaterial, filaCursor, columnaCursor);
        } else if (MovimientoCursor.equalsIgnoreCase("q")) {
            EstaModificando = false;
        }
    }

    static void PedirMaterial(int[][] mundo, int[] contadormaterial, int filaCursor, int columnaCursor) {
        if (mundo[filaCursor][columnaCursor] != materialElegido) {
            contadormaterial[mundo[filaCursor][columnaCursor]]--;
            contadormaterial[materialElegido]++;
            mundo[filaCursor][columnaCursor] = materialElegido;
        }
    }

    static void DibujarMundo(int filacursor, int columnaCursor, String[] mosaicos, String[] materiales, int[] contadormaterial, int[][] mundo, int filas, int columnas) {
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

    static void ImprimirMundoJava(int[][] mundo, int filas, int columnas) {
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