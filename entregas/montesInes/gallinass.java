package entregas.montesInes;

import java.util.Scanner;

public class gallinass {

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

        int[][] posicionGallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        int turno = 0;
        int capturadas = 0;

        Scanner sc = new Scanner(System.in);
        boolean[] gCapturadas = new boolean[5];

        boolean partidaAbandonada = false;

        int[][] bocasTob = new int[2][2];
        int contadorBocasTobogan = 0;

        for (int fila = 0; fila < mundo.length; fila++) {

            for (int columna = 0; columna < mundo[fila].length; columna++) {

                if (mundo[fila][columna] == 4) {

                    bocasTob[contadorBocasTobogan][0] = fila;
                    bocasTob[contadorBocasTobogan][1] = columna;
                    contadorBocasTobogan++;

                }
            }

        }

        while (capturadas < posicionGallinas.length && !partidaAbandonada) {

            limpiarPantalla();

            for (int fila = 0; fila < mundo.length; fila++) {

                for (int columna = 0; columna < mundo[fila].length; columna++) {

                    boolean hayGallina = false;

                    for (int i = 0; i < posicionGallinas.length; i++) {
                        if (!gCapturadas[i] && fila == posicionGallinas[i][0] && columna == posicionGallinas[i][1]) {

                            hayGallina = true;
                        }
                    }

                    if (fila == filaCampesino && columna == columnaCampesino) {

                        System.out.print("_O_");

                    } else if (hayGallina) {

                        System.out.print(" G ");

                    } else {
                        System.out.print(mosaicos[mundo[fila][columna]]);
                    }
                }
                System.out.println();
            }

            String respuesta;

            System.out.println(
                    "Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + posicionGallinas.length);

            System.out.println("Usa WASD para moverte, Q para salir");
            respuesta = sc.nextLine();

            if (!respuesta.equalsIgnoreCase("q")) {
                turno++;
            }

            int nuevaFilaCampesino = filaCampesino;
            int nuevaColumnaCampesino = columnaCampesino;

            if (respuesta.equalsIgnoreCase("w")) {
                nuevaFilaCampesino--;
            } else if (respuesta.equalsIgnoreCase("s")) {
                nuevaFilaCampesino++;
            } else if (respuesta.equalsIgnoreCase("d")) {
                nuevaColumnaCampesino++;
            } else if (respuesta.equalsIgnoreCase("a")) {
                nuevaColumnaCampesino--;

            } else if (respuesta.equalsIgnoreCase("q")) {
                partidaAbandonada = true;
            }

            if (mundo[nuevaFilaCampesino][nuevaColumnaCampesino] == 0
                    || mundo[nuevaFilaCampesino][nuevaColumnaCampesino] == 4) {
                filaCampesino = nuevaFilaCampesino;
                columnaCampesino = nuevaColumnaCampesino;

                for (int i = 0; i < posicionGallinas.length; i++) {

                    if (!gCapturadas[i] && posicionGallinas[i][0] == filaCampesino
                            && posicionGallinas[i][1] == columnaCampesino) {
                        gCapturadas[i] = true;
                        capturadas++;
                    }
                }
            }

            if (!partidaAbandonada) {
                for (int i = 0; i < posicionGallinas.length; i++) {

                    if (!gCapturadas[i]) {

                        int numero = (int) (Math.random() * 5);

                        int nuevaFilaGallina = posicionGallinas[i][0];

                        int nuevaColumnaGallina = posicionGallinas[i][1];

                        if (numero == 0) {
                            nuevaFilaGallina--;
                        } else if (numero == 1) {
                            nuevaFilaGallina++;
                        } else if (numero == 2) {
                            nuevaColumnaGallina--;
                        } else if (numero == 3) {
                            nuevaColumnaGallina++;
                        }
                        int terreno = mundo[nuevaFilaGallina][nuevaColumnaGallina];

                        boolean terrenoValido = (terreno == 0 || terreno == 3 || terreno == 4);

                        boolean ocupada = (nuevaFilaGallina == filaCampesino
                                && nuevaColumnaGallina == columnaCampesino);

                        for (int j = 0; j < posicionGallinas.length; j++) {
                            if (j != i && !gCapturadas[j] && posicionGallinas[j][0] == nuevaFilaGallina
                                    && posicionGallinas[j][1] == nuevaColumnaGallina) {
                                ocupada = true;
                            }
                        }
                        if (numero != 4 && terrenoValido && !ocupada) {
                            posicionGallinas[i][0] = nuevaFilaGallina;
                            posicionGallinas[i][1] = nuevaColumnaGallina;

                            if (terreno == 4) {

                                int otraFila;
                                int otraColumna;

                                if (nuevaFilaGallina == bocasTob[0][0] && nuevaColumnaGallina == bocasTob[0][1]) {

                                    otraFila = bocasTob[1][0];
                                    otraColumna = bocasTob[1][1];

                                } else {

                                    otraFila = bocasTob[0][0];
                                    otraColumna = bocasTob[0][1];
                                }

                                boolean otraOcupada = (otraFila == filaCampesino && otraColumna == columnaCampesino);

                                for (int j = 0; j < posicionGallinas.length; j++) {

                                    if (j != i && !gCapturadas[j] && posicionGallinas[j][0] == otraFila
                                            && posicionGallinas[j][1] == otraColumna) {
                                        otraOcupada = true;
                                    }
                                }

                                if (!otraOcupada) {
                                    posicionGallinas[i][0] = otraFila;
                                    posicionGallinas[i][1] = otraColumna;
                                }
                            }
                        }
                    }
                }
            }
        }

        limpiarPantalla();

        dibujarMundo(mundo, mosaicos, posicionGallinas, gCapturadas, filaCampesino, columnaCampesino);

        if (partidaAbandonada) {
            System.out.println("Partida abandonada");
        } else {
            System.out.println("Has capturado todas las gallinas en " + turno + " turnos.");
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int[][] posicionGallinas,
            boolean[] gCapturadas, int filaCampesino, int columnaCampesino) {

        for (int fila = 0; fila < mundo.length; fila++) {

            for (int columna = 0; columna < mundo[fila].length; columna++) {

                boolean hayGallina = false;

                for (int i = 0; i < posicionGallinas.length; i++) {
                    if (!gCapturadas[i] && fila == posicionGallinas[i][0] && columna == posicionGallinas[i][1]) {
                        hayGallina = true;
                    }
                }

                if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print("_O_");
                } else if (hayGallina) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

}
