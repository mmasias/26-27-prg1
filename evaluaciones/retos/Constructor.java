import java.util.Scanner;

public class Constructor {
    public static void main(String[] args) {
        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "arbol"};

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int[][]  mundo = new int[filas][columnas];
        int materialElegido = 1;

        Scanner teclado = new Scanner(System.in);
        String tecla;

        do {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCursor, columnaCursor);
            mostrarEstado(mundo, materiales, materialElegido);

            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
            tecla = teclado.nextLine().trim();

            if (tecla.equalsIgnoreCase("w")) {
            if (filaCursor > 0) filaCursor--;
        } else if (tecla.equalsIgnoreCase("s")) {
            if (filaCursor < filas - 1) filaCursor++;
        } else if (tecla.equalsIgnoreCase("a")) {
            if (columnaCursor > 0) columnaCursor--;
        } else if (tecla.equalsIgnoreCase("d")) {
            if (columnaCursor < columnas - 1) columnaCursor++;
        } else if (tecla.equals("0")) {
            materialElegido = 0;
        } else if (tecla.equals("1")) {
            materialElegido = 1;
        } else if (tecla.equals("2")) {
            materialElegido = 2;
        } else if (tecla.equals("3")) {
            materialElegido = 3;
        } else if (tecla.equalsIgnoreCase("e")) {
            mundo[filaCursor][columnaCursor] = materialElegido;
        }
        } while (!tecla.equalsIgnoreCase("q"));

        escribirMundo(mundo);
        teclado.close();

    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCursor, int columnaCursor) {
    for (int f = 0; f < mundo.length; f++) {
        for (int c = 0; c < mundo[f].length; c++) {
            if (f == filaCursor && c == columnaCursor) {
                System.out.print("<O>");
            } else {
                System.out.print(mosaicos[mundo[f][c]]);
            }
        }
        System.out.println();
    }
}

    static int contarMaterial(int[][] mundo, int material) {
    int total = 0;
    for (int f = 0; f < mundo.length; f++) {
        for (int c = 0; c < mundo[f].length; c++) {
            if (mundo[f][c] == material) total++;
        }
    }
    return total;
}

    static void mostrarEstado(int[][] mundo, String[] materiales, int materialElegido) {
        System.out.println("Material: " + materiales[materialElegido]);
        System.out.println("suelo: " + contarMaterial(mundo, 0)
                + " | pared: " + contarMaterial(mundo, 1)
                + " | agua: " + contarMaterial(mundo, 2)
                + " | árbol: " + contarMaterial(mundo, 3));
    }

    static void escribirMundo(int[][] mundo) {
    System.out.println("int[][] mundo = {");
    for (int f = 0; f < mundo.length; f++) {
        System.out.print("        { ");
        for (int c = 0; c < mundo[f].length; c++) {
            System.out.print(mundo[f][c]);
            if (c < mundo[f].length - 1) System.out.print(", ");
        }
        System.out.print(" }");
        if (f < mundo.length - 1) System.out.print(",");
        System.out.println();
    }
    System.out.println("};");
}

    static void limpiarPantalla() {
        System.out.println("\033[H\033[2J");
        System.out.flush();
    }
}