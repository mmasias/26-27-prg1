

import java.util.Scanner;

public class ConstructorMundos {

    static final String[] NOMBRES = { "suelo", "pared", "agua", "árbol" };

    public static void main(String[] args) {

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
            materialElegido = moverJugador(posicionPersonaje, mundo, materialElegido);
        } while (estaJugando);
    }

    static int moverJugador(int[] posicionPersonaje, int[][] mundo, int materialElegido) {

        final int FILA = 0, COLUMNA = 1;
        Scanner scanner = new Scanner(System.in);
        
        int filaOriginal = posicionPersonaje[FILA];
        int columnaOriginal = posicionPersonaje[COLUMNA];
    
        System.out.print("WASD mover · 0-3 poner material > ");
        String opcionDelUsuario = scanner.nextLine();
    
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
                || mundo[posicionPersonaje[FILA]][posicionPersonaje[COLUMNA]]%2!=0){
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
        final String[] MATERIALES = { " . ", "[#]","~~~","^Y^" };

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
}