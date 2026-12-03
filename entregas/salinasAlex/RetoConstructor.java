package entregas.salinasAlex;

import java.util.Scanner;

public class RetoConstructor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] mosaicos = {" . ", "[#]", "~~~", "^Y^"};
        String[] materiales = {"suelo", "pared", "agua", "árbol"};
        String[] caracteres = {".", "#", "~", "Y"};

        int filas = 15;
        int columnas = 30;

        int[] cursor = {7, 15};

        int material = 0;

        String[][] mapa = new String[filas][columnas];

        String orden = "";

        inicializarMapa(mapa);

        while (!orden.equals("q")) {

            mostrarMapa(mapa, mosaicos, caracteres, cursor);

            System.out.println("Material: " + materiales[material]);

            if (mapa[cursor[0]][cursor[1]].equals("~")) {
                System.out.println("Splash! Te has mojado!");
            }

            System.out.println("Mover: w/a/s/d | Material: 1-4 | Colocar: p | Salir: q");

            orden = sc.nextLine();

            if (orden.equals("1")) {
                material = 0;

            } else if (orden.equals("2")) {
                material = 1;

            } else if (orden.equals("3")) {
                material = 2;

            } else if (orden.equals("4")) {
                material = 3;

            } else if (orden.equals("p")) {
                mapa[cursor[0]][cursor[1]] = caracteres[material];

            } else if (orden.equals("w") || orden.equals("s")
                    || orden.equals("a") || orden.equals("d")) {

                moverCursor(orden, cursor, mapa, filas, columnas);
            }
        }

        sc.close();
    }

    static void inicializarMapa(String[][] mapa) {

        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                mapa[i][j] = ".";
            }
        }
    }

    static void mostrarMapa(String[][] mapa, String[] mosaicos,
            String[] caracteres, int[] cursor) {

        limpiarPantalla();

        for (int i = 0; i < mapa.length; i++) {

            for (int j = 0; j < mapa[i].length; j++) {

                int posicion = 0;

                while (posicion < caracteres.length
                        && !mapa[i][j].equals(caracteres[posicion])) {
                    posicion++;
                }

                if (i == cursor[0] && j == cursor[1]) {
                    System.out.print("<" + mapa[i][j] + ">");
                } else if (posicion < mosaicos.length) {
                    System.out.print(mosaicos[posicion]);
                } else {
                    System.out.print(" ? ");
                }
            }

            System.out.println();
        }
    }

    static void moverCursor(String orden, int[] cursor,
            String[][] mapa, int filas, int columnas) {

        int nuevaFila = cursor[0];
        int nuevaColumna = cursor[1];

        if (orden.equals("w")) {
            nuevaFila--;
        } else if (orden.equals("s")) {
            nuevaFila++;
        } else if (orden.equals("a")) {
            nuevaColumna--;
        } else if (orden.equals("d")) {
            nuevaColumna++;
        }

        if (nuevaFila >= 0 && nuevaFila < filas
                && nuevaColumna >= 0 && nuevaColumna < columnas
                && !esSolido(mapa[nuevaFila][nuevaColumna])) {

            cursor[0] = nuevaFila;
            cursor[1] = nuevaColumna;
        }
    }

    static boolean esSolido(String material) {

        return material.equals("#") || material.equals("Y");
    }

    static void limpiarPantalla() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}