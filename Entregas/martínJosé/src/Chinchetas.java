import java.util.Scanner;

class MapaConChinchetas {
    public static void main(String[] args) {
        String[] mosaicos = { " . ", "~~~", "^Y^", "/^\\", "[#]", " = " };
        int filas = 40;
        int columnas = 80;
        int radioVista = 5;

        int[][] mundo = new int[filas][columnas];

        int[] cursor = { 20, 40, 1 };

        int maxChinchetas = 5;
        int[] chinchetasFila = new int[maxChinchetas];
        int[] chinchetasCol = new int[maxChinchetas];
        int[] datosChinchetas = { 0, 0 };

        do {
            limpiarPantalla();
            dibujarVista(cursor, radioVista, mosaicos, mundo, chinchetasFila, chinchetasCol, datosChinchetas, maxChinchetas);
            procesarEntrada(cursor, chinchetasFila, chinchetasCol, datosChinchetas, maxChinchetas);
        } while (cursor[2] != 0);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void dibujarVista(int[] cursor, int radioVista, String[] mosaicos, int[][] mundo, int[] chinchetasFila, int[] chinchetasCol, int[] datosChinchetas, int maxChinchetas) {
        int filaInicio = cursor[0] - radioVista;
        int filaFin = cursor[0] + radioVista;
        int colInicio = cursor[1] - radioVista;
        int colFin = cursor[1] + radioVista;
        int numChinchetas = datosChinchetas[0];

        for (int f = filaInicio; f <= filaFin; f++) {
            for (int c = colInicio; c <= colFin; c++) {
                boolean hayChincheta = false;
                for (int i = 0; i < numChinchetas; i++) {
                    if (chinchetasFila[i] == f && chinchetasCol[i] == c) {
                        hayChincheta = true;
                    }
                }

                if (f == cursor[0] && c == cursor[1]) {
                    System.out.print("<O>");
                } else if (hayChincheta) {
                    System.out.print("(P)");
                } else {
                    System.out.print(mosaicos[mundo[f][c]]);
                }
            }
            System.out.println();
        }

        int fueraDeVista = 0;
        for (int i = 0; i < numChinchetas; i++) {
            if (chinchetasFila[i] < filaInicio || chinchetasFila[i] > filaFin || chinchetasCol[i] < colInicio || chinchetasCol[i] > colFin) {
                fueraDeVista++;
            }
        }

        System.out.println("Posición (" + cursor[0] + ", " + cursor[1] + ") | Chinchetas: " + numChinchetas + "/" + maxChinchetas + " | Fuera de la vista: " + fueraDeVista);
    }

    static void procesarEntrada(int[] cursor, int[] chinchetasFila, int[] chinchetasCol, int[] datosChinchetas, int maxChinchetas) {
        Scanner sc = new Scanner(System.in);
        System.out.print("WASD mover · P chincheta · N siguiente · Q salir > ");
        String tecla = sc.nextLine();

        if (tecla.equalsIgnoreCase("w") && cursor[0] - 1 >= 5) {
            cursor[0]--;
        } else if (tecla.equalsIgnoreCase("s") && cursor[0] + 1 <= 34) {
            cursor[0]++;
        } else if (tecla.equalsIgnoreCase("a") && cursor[1] - 1 >= 5) {
            cursor[1]--;
        } else if (tecla.equalsIgnoreCase("d") && cursor[1] + 1 <= 74) {
            cursor[1]++;
        } else if (tecla.equalsIgnoreCase("p")) {
            int posExistente = -1;
            for (int i = 0; i < datosChinchetas[0]; i++) {
                if (chinchetasFila[i] == cursor[0] && chinchetasCol[i] == cursor[1]) {
                    posExistente = i;
                }
            }

            if (posExistente != -1) {
                for (int i = posExistente; i < datosChinchetas[0] - 1; i++) {
                    chinchetasFila[i] = chinchetasFila[i + 1];
                    chinchetasCol[i] = chinchetasCol[i + 1];
                }
                datosChinchetas[0]--;
                datosChinchetas[1] = 0;
            } else if (datosChinchetas[0] < maxChinchetas) {
                chinchetasFila[datosChinchetas[0]] = cursor[0];
                chinchetasCol[datosChinchetas[0]] = cursor[1];
                datosChinchetas[0]++;
            }
        } else if (tecla.equalsIgnoreCase("n")) {
            if (datosChinchetas[0] > 0) {
                cursor[0] = chinchetasFila[datosChinchetas[1]];
                cursor[1] = chinchetasCol[datosChinchetas[1]];
                datosChinchetas[1] = (datosChinchetas[1] + 1) % datosChinchetas[0];
            }
        } else if (tecla.equalsIgnoreCase("q")) {
            cursor[2] = 0;
        }
    }
}