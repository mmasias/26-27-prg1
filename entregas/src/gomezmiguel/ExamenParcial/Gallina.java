import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };
        boolean[] gallinaLibre = { true, true, true, true, true };

        int[][] bocas = new int[2][2];
        int bocasEncontradas = 0;
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (mundo[f][c] == 4) {
                    bocas[bocasEncontradas][0] = f;
                    bocas[bocasEncontradas][1] = c;
                    bocasEncontradas++;
                }
            }
        }

        Scanner scanner = new Scanner(System.in);
        int turnos = 0;
        int capturadas = 0;
        boolean abandonada = false;

        do {
            limpiarPantalla();
            for (int f = 0; f < mundo.length; f++) {
                for (int c = 0; c < mundo[f].length; c++) {
                    if (f == filaCampesino && c == columnaCampesino) {
                        System.out.print("_O_");
                    } else {
                        boolean hayGallina = false;
                        for (int g = 0; g < gallinas.length; g++) {
                            if (gallinaLibre[g] && gallinas[g][0] == f && gallinas[g][1] == c) {
                                hayGallina = true;
                            }
                        }
                        if (hayGallina) {
                            System.out.print(" G ");
                        } else {
                            System.out.print(mosaicos[mundo[f][c]]);
                        }
                    }
                }
                System.out.println();
            }

            System.out.println("Turno " + turnos + " | Gallinas capturadas: " + capturadas + "/5");
            System.out.print("WASD (Q para salir) > ");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("Q")) {
                abandonada = true;
            } else {
                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (entrada.equalsIgnoreCase("W")) {
                    nuevaFila--;
                } else if (entrada.equalsIgnoreCase("S")) {
                    nuevaFila++;
                } else if (entrada.equalsIgnoreCase("A")) {
                    nuevaColumna--;
                } else if (entrada.equalsIgnoreCase("D")) {
                    nuevaColumna++;
                }

                int terrenoDestino = mundo[nuevaFila][nuevaColumna];
                if (terrenoDestino == 0 || terrenoDestino == 4) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                for (int g = 0; g < gallinas.length; g++) {
                    if (gallinaLibre[g] && gallinas[g][0] == filaCampesino && gallinas[g][1] == columnaCampesino) {
                        gallinaLibre[g] = false;
                        capturadas++;
                    }
                }

                if (capturadas < 5) {
                    for (int g = 0; g < gallinas.length; g++) {
                        if (gallinaLibre[g]) {
                            int direccion = (int) (Math.random() * 5);
                            int filaG = gallinas[g][0];
                            int colG = gallinas[g][1];

                            if (direccion == 0) {
                                filaG--;
                            } else if (direccion == 1) {
                                filaG++;
                            } else if (direccion == 2) {
                                colG--;
                            } else if (direccion == 3) {
                                colG++;
                            }

                            if (direccion != 4) {
                                int terrenoG = mundo[filaG][colG];
                                boolean puedePisar = (terrenoG == 0 || terrenoG == 3 || terrenoG == 4);
                                boolean ocupada = (filaG == filaCampesino && colG == columnaCampesino);

                                for (int otra = 0; otra < gallinas.length; otra++) {
                                    if (otra != g && gallinaLibre[otra] && gallinas[otra][0] == filaG && gallinas[otra][1] == colG) {
                                        ocupada = true;
                                    }
                                }

                                if (puedePisar && !ocupada) {
                                    if (terrenoG == 4) {
                                        int otraBocaFila = bocas[0][0];
                                        int otraBocaCol = bocas[0][1];
                                        if (filaG == bocas[0][0] && colG == bocas[0][1]) {
                                            otraBocaFila = bocas[1][0];
                                            otraBocaCol = bocas[1][1];
                                        }

                                        boolean salidaOcupada = (otraBocaFila == filaCampesino && otraBocaCol == columnaCampesino);
                                        for (int otra = 0; otra < gallinas.length; otra++) {
                                            if (otra != g && gallinaLibre[otra] && gallinas[otra][0] == otraBocaFila && gallinas[otra][1] == otraBocaCol) {
                                                salidaOcupada = true;
                                            }
                                        }

                                        if (!salidaOcupada) {
                                            filaG = otraBocaFila;
                                            colG = otraBocaCol;
                                        }
                                    }

                                    gallinas[g][0] = filaG;
                                    gallinas[g][1] = colG;
                                }
                            }
                        }
                    }
                }

                turnos++;
            }
        } while (!abandonada && capturadas < 5);

        limpiarPantalla();
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (f == filaCampesino && c == columnaCampesino) {
                    System.out.print("_O_");
                } else {
                    boolean hayGallina = false;
                    for (int g = 0; g < gallinas.length; g++) {
                        if (gallinaLibre[g] && gallinas[g][0] == f && gallinas[g][1] == c) {
                            hayGallina = true;
                        }
                    }
                    if (hayGallina) {
                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[mundo[f][c]]);
                    }
                }
            }
            System.out.println();
        }

        if (abandonada) {
            System.out.println("Partida acabada .");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turnos + " turnos.");
        }

        scanner.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}