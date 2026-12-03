import java.util.Scanner;

public class ConstructorDeMundos {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        final int PARED = 1;

        Scanner entrada = new Scanner(System.in);
        int[][] mundo = new int[filas][columnas];
        int materialElegido = PARED;
        boolean terminado = false;

        do {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCursor, columnaCursor);
            mostrarEstado(mundo, materiales, materialElegido);
            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
            String tecla = entrada.nextLine().trim().toUpperCase();

            if (tecla.equals("W") && filaCursor > 0) {
                filaCursor--;
            } else if (tecla.equals("S") && filaCursor < filas - 1) {
                filaCursor++;
            } else if (tecla.equals("A") && columnaCursor > 0) {
                columnaCursor--;
            } else if (tecla.equals("D") && columnaCursor < columnas - 1) {
                columnaCursor++;
            } else if (esTeclaDeMaterial(tecla, materiales.length)) {
                materialElegido = tecla.charAt(0) - '0';
            } else if (tecla.equals("E")) {
                mundo[filaCursor][columnaCursor] = materialElegido;
            } else if (tecla.equals("Q")) {
                terminado = true;
            }
        } while (!terminado);

        imprimirMundoComoJava(mundo);
    }

    static void imprimirMundoComoJava(int[][] mundo) {
        final String SANGRIA = "        ";
        System.out.println("int[][] mundo = {");
        for (int fila = 0; fila < mundo.length; fila++) {
            System.out.print(SANGRIA + "{ ");
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (columna > 0) {
                    System.out.print(", ");
                }
                System.out.print(mundo[fila][columna]);
            }
            System.out.print(" }");
            if (fila < mundo.length - 1) {
                System.out.print(",");
            }
            System.out.println();
        }
        System.out.println("};");
    }

    static boolean esTeclaDeMaterial(String tecla, int numeroDeMateriales) {
        return tecla.length() == 1
                && tecla.charAt(0) >= '0'
                && tecla.charAt(0) < '0' + numeroDeMateriales;
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCursor, int columnaCursor) {
        final String CURSOR = "<O>";
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == filaCursor && columna == columnaCursor) {
                    System.out.print(CURSOR);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void mostrarEstado(int[][] mundo, String[] materiales, int materialElegido) {
        int[] casillasPorMaterial = new int[materiales.length];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                casillasPorMaterial[mundo[fila][columna]]++;
            }
        }

        System.out.println("Material: " + materiales[materialElegido]);
        for (int material = 0; material < materiales.length; material++) {
            if (material > 0) {
                System.out.print(" | ");
            }
            System.out.print(materiales[material] + ": " + casillasPorMaterial[material]);
        }
        System.out.println();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
