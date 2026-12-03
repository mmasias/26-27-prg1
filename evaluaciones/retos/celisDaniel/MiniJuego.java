import java.util.Scanner;

public class MiniJuego {
    public static void main(String[] args) {

        
        int[][] mapa = {
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 0, 0, 1, 0, 2, 0, 1 },
            { 1, 0, 1, 1, 0, 1, 0, 1 },
            { 1, 0, 0, 0, 0, 1, 2, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        int[] posicion = { 1, 1 }; 
        boolean jugando = true;
        Scanner scanner = new Scanner(System.in);

        do {
            imprimirMapa(mapa, posicion);
            jugando = mover(posicion, mapa, scanner);
        } while (jugando);

        scanner.close();
    }

    static void imprimirMapa(int[][] mapa, int[] posicion) {
        final int FILA = 0, COLUMNA = 1;
        final String JUGADOR = " P ";
        final String[] MOSAICOS = { " . ", "[#]", " $ " };

        System.out.println("\n--- LABERINTO ---");
        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                if (fila == posicion[FILA] && columna == posicion[COLUMNA]) {
                    System.out.print(JUGADOR);
                } else {
                    System.out.print(MOSAICOS[mapa[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static boolean mover(int[] posicion, int[][] mapa, Scanner scanner) {
        final int FILA = 0, COLUMNA = 1;
        int filaAnterior = posicion[FILA];
        int columnaAnterior = posicion[COLUMNA];

        System.out.print("Mueve con WASD (o Q para salir): ");
        String tecla = scanner.nextLine();

        if (tecla.equalsIgnoreCase("q")) {
            System.out.println("Has salido del juego.");
            return false;
        } else if (tecla.equalsIgnoreCase("w")) {
            posicion[FILA]--;
        } else if (tecla.equalsIgnoreCase("a")) {
            posicion[COLUMNA]--;
        } else if (tecla.equalsIgnoreCase("s")) {
            posicion[FILA]++;
        } else if (tecla.equalsIgnoreCase("d")) {
            posicion[COLUMNA]++;
        }

        
        if (mapa[posicion[FILA]][posicion[COLUMNA]] % 2 != 0) {
            System.out.println("¡Bloqueado por un muro!");
            posicion[FILA] = filaAnterior;
            posicion[COLUMNA] = columnaAnterior;
        } else if (mapa[posicion[FILA]][posicion[COLUMNA]] == 2) {
            imprimirMapa(mapa, posicion);
            System.out.println("¡Encontraste el tesoro ($)! ¡Ganaste!");
            return false;
        }

        return true;
    }
}

class ComprobarEdad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce tu edad: ");
        int edad = scanner.nextInt();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }

        scanner.close();
    }
}