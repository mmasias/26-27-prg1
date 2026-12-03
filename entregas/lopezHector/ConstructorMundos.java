import java.util.Scanner;

public class ConstructorMundos {

    static final int FILA = 0, COLUMNA = 1;
    static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int[] posicionPersonaje = { 10, 12 };
        boolean estaJugando = true;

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
            moverJugado(posicionPersonaje, mundo);
        } while (estaJugando);
    }

    static boolean dentroDelMundo(int[][] mundo, int fila, int columna) {
        return fila >= 0 && fila < mundo.length
            && columna >= 0 && columna < mundo[fila].length;
    }

    static void moverJugado(int[] posicionPersonaje, int[][] mundo) {

        int filaOriginal = posicionPersonaje[FILA];
        int columnaOriginal = posicionPersonaje[COLUMNA];

        System.out.print("WASD > ");
        String opcionDelUsuario = scanner.nextLine();

        if (opcionDelUsuario.equalsIgnoreCase("w")) {
            posicionPersonaje[FILA]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("a")) {
            posicionPersonaje[COLUMNA]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("s")) {
            posicionPersonaje[FILA]++;
        } else if (opcionDelUsuario.equalsIgnoreCase("d")) {
            posicionPersonaje[COLUMNA]++;
        }

        boolean fuera = !dentroDelMundo(mundo, posicionPersonaje[FILA], posicionPersonaje[COLUMNA]);
        if (fuera || mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]] % 2 != 0) {
            posicionPersonaje[FILA] = filaOriginal;
            posicionPersonaje[COLUMNA] = columnaOriginal;
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void imprimir(int[][] mundo, int[] posicionPersonaje) {

        final String PERSONAJE = "<O>";
        final String VACIO = "   ";
        final String[] MATERIALES = { " . ", "[#]", "~~~", "^Y^" };

        final int VIEWPORT = 5;

        limpiarPantalla();
        for (int fila = posicionPersonaje[FILA] - VIEWPORT; fila <= posicionPersonaje[FILA] + VIEWPORT; fila++) {
            for (int columna = posicionPersonaje[COLUMNA] - VIEWPORT; columna <= posicionPersonaje[COLUMNA] + VIEWPORT; columna++) {
                if (fila == posicionPersonaje[FILA] && columna == posicionPersonaje[COLUMNA]) {
                    System.out.print(PERSONAJE);
                } else if (dentroDelMundo(mundo, fila, columna)) {
                    System.out.print(MATERIALES[mundo[fila][columna]]);
                } else {
                    System.out.print(VACIO);
                }
            }
            System.out.println();
        }
    }
}