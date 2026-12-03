import java.util.Scanner;

public class ConstructorMundos {

    static final String[] NOMBRES = { "suelo", "pared", "agua", "árbol" };

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] posicionPersonaje = { 10, 12 };
        boolean estaJugando = true;
        int materialElegido = 1;

        int[][] mundo = {
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        };

        do {
            imprimir(mundo, posicionPersonaje);
            imprimirEstado(mundo, materialElegido);

            System.out.print("WASD mover · 0-3 poner material · Q salir > ");
            String opcionDelUsuario = scanner.nextLine();

            estaJugando = sigueJugando(opcionDelUsuario);
            materialElegido = moverJugador(opcionDelUsuario, posicionPersonaje, mundo, materialElegido);
        } while (estaJugando);

        imprimirNuevoMundo(mundo);
    }

    static boolean sigueJugando(String opcionDelUsuario) {
        return !opcionDelUsuario.equalsIgnoreCase("q");
    }

    static int moverJugador(String opcionDelUsuario, int[] posicionPersonaje, int[][] mundo, int materialElegido) {

        final int FILA = 0, COLUMNA = 1;

        int filaOriginal = posicionPersonaje[FILA];
        int columnaOriginal = posicionPersonaje[COLUMNA];

        if (opcionDelUsuario.equalsIgnoreCase("w")) {
            posicionPersonaje[FILA]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("a")) {
            posicionPersonaje[COLUMNA]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("s")) {
            posicionPersonaje[FILA]++;
        } else if (opcionDelUsuario.equalsIgnoreCase("d")) {
            posicionPersonaje[COLUMNA]++;
        } else if (opcionDelUsuario.equals("0") || opcionDelUsuario.equals("1")
                || opcionDelUsuario.equals("2") || opcionDelUsuario.equals("3")) {
            materialElegido = Integer.parseInt(opcionDelUsuario);
            mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] = materialElegido;
        }

        if (posicionPersonaje[FILA] < 0 || posicionPersonaje[FILA] >= mundo.length
                || posicionPersonaje[COLUMNA] < 0 || posicionPersonaje[COLUMNA] >= mundo[0].length
                || mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] % 2 != 0) {
            posicionPersonaje[FILA] = filaOriginal;
            posicionPersonaje[COLUMNA] = columnaOriginal;
        }

        return materialElegido;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void imprimir(int[][] mundo, int[] posicionPersonaje) {

        final int FILA = 0, COLUMNA = 1;
        final String PERSONAJE = "_O_";
        final String[] MATERIALES = { " . ", "[#]", "~~~", "^Y^" };

        final int VIEWPORT = 5;

        limpiarPantalla();
        for (int fila = posicionPersonaje[FILA] - VIEWPORT; fila < posicionPersonaje[FILA] + VIEWPORT; fila++) {
            for (int columna = posicionPersonaje[COLUMNA] - VIEWPORT; columna < posicionPersonaje[COLUMNA]
                    + VIEWPORT; columna++) {
                if (fila == posicionPersonaje[FILA] && columna == posicionPersonaje[COLUMNA]) {
                    System.out.print(PERSONAJE);
                } else if (fila < 0 || fila >= mundo.length || columna < 0 || columna >= mundo[fila].length) {
                    System.out.print("   ");
                } else {
                    System.out.print(MATERIALES[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void imprimirEstado(int[][] mundo, int materialElegido) {
        System.out.println("Material: " + NOMBRES[materialElegido]);

        int[] cantidades = new int[NOMBRES.length];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                cantidades[mundo[fila][columna]]++;
            }
        }

        for (int i = 0; i < NOMBRES.length; i++) {
            System.out.print(NOMBRES[i] + ": " + cantidades[i]);
            if (i < NOMBRES.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    static void imprimirNuevoMundo(int[][] mundo) {
        System.out.println("int[][] mundo = {");
        for (int fila = 0; fila < mundo.length; fila++) {
            System.out.print("        { ");
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                System.out.print(mundo[fila][columna]);
                if (columna < mundo[fila].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print(" }");
            if (fila < mundo.length - 1) {
                System.out.print(",");
            }
            System.out.println();
        }
        System.out.println("};");
    }
}