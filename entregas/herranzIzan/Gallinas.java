package entregas.herranzIzan;

import java.util.Scanner;

public class Gallinas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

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

        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = {
            {3, 4},
            {1, 19},
            {10, 2},
            {12, 15},
            {9, 15}
        };

        int turno = 0;
        int gallinasCapturadas = 0;

        boolean jugando = true;

        int filaToboganUno = -1;
        int columnaToboganUno = -1;
        int filaToboganDos = -1;
        int columnaToboganDos = -1;

        int filaBusqueda = 0;

        while (filaBusqueda < mundo.length) {
            int columnaBusqueda = 0;

            while (columnaBusqueda < mundo[filaBusqueda].length) {

                if (mundo[filaBusqueda][columnaBusqueda] == 4) {

                    if (filaToboganUno == -1) {
                        filaToboganUno = filaBusqueda;
                        columnaToboganUno = columnaBusqueda;
                    } else {
                        filaToboganDos = filaBusqueda;
                        columnaToboganDos = columnaBusqueda;
                    }
                }

                columnaBusqueda++;
            }

            filaBusqueda++;
        }

        do {
            limpiarPantalla();

            int fila = 0;

            while (fila < mundo.length) {
                int columna = 0;

                while (columna < mundo[fila].length) {

                    if (fila == filaCampesino && columna == columnaCampesino) {
                        System.out.print("_O_");
                    } else {
                        boolean hayGallina = false;
                        int gallinaActual = 0;

                        while (gallinaActual < gallinas.length) {

                            if (gallinas[gallinaActual][0] == fila
                                    && gallinas[gallinaActual][1] == columna) {
                                hayGallina = true;
                            }

                            gallinaActual++;
                        }

                        if (hayGallina == true) {
                            System.out.print(" G ");
                        } else {
                            System.out.print(mosaicos[mundo[fila][columna]]);
                        }
                    }

                    columna++;
                }

                System.out.println();
                fila++;
            }

            System.out.println("Turno " + turno
                    + " | Gallinas capturadas: " + gallinasCapturadas + "/5");

            System.out.print("WASD (Q para salir) > ");
            String tecla = teclado.nextLine().toUpperCase();

            if (tecla.equals("Q")) {
                jugando = false;
            } else {

                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (tecla.equals("W")) {
                    nuevaFila--;
                } else if (tecla.equals("S")) {
                    nuevaFila++;
                } else if (tecla.equals("A")) {
                    nuevaColumna--;
                } else if (tecla.equals("D")) {
                    nuevaColumna++;
                }

                if (nuevaFila >= 0 && nuevaFila < mundo.length
                        && nuevaColumna >= 0
                        && nuevaColumna < mundo[0].length) {

                    if (mundo[nuevaFila][nuevaColumna] == 0
                            || mundo[nuevaFila][nuevaColumna] == 4) {

                        filaCampesino = nuevaFila;
                        columnaCampesino = nuevaColumna;

                        int gallinaActual = 0;

                        while (gallinaActual < gallinas.length) {

                            if (gallinas[gallinaActual][0] == filaCampesino
                                    && gallinas[gallinaActual][1] == columnaCampesino) {

                                gallinas[gallinaActual][0] = -1;
                                gallinas[gallinaActual][1] = -1;

                                gallinasCapturadas++;
                            }

                            gallinaActual++;
                        }
                    }
                }

                if (gallinasCapturadas < 5) {

                    int gallinaActual = 0;

                    while (gallinaActual < gallinas.length) {

                        if (gallinas[gallinaActual][0] != -1) {

                            int nuevaFilaGallina = gallinas[gallinaActual][0];
                            int nuevaColumnaGallina = gallinas[gallinaActual][1];

                            int movimiento = (int) (Math.random() * 5);

                            if (movimiento == 0) {
                                nuevaFilaGallina--;
                            } else if (movimiento == 1) {
                                nuevaFilaGallina++;
                            } else if (movimiento == 2) {
                                nuevaColumnaGallina--;
                            } else if (movimiento == 3) {
                                nuevaColumnaGallina++;
                            }

                            if (nuevaFilaGallina >= 0
                                    && nuevaFilaGallina < mundo.length
                                    && nuevaColumnaGallina >= 0
                                    && nuevaColumnaGallina < mundo[0].length) {

                                if (mundo[nuevaFilaGallina][nuevaColumnaGallina] != 1
                                        && mundo[nuevaFilaGallina][nuevaColumnaGallina] != 2) {

                                    boolean posicionOcupada = false;

                                    if (nuevaFilaGallina == filaCampesino
                                            && nuevaColumnaGallina == columnaCampesino) {
                                        posicionOcupada = true;
                                    }

                                    int otraGallina = 0;

                                    while (otraGallina < gallinas.length) {

                                        if (otraGallina != gallinaActual
                                                && gallinas[otraGallina][0] == nuevaFilaGallina
                                                && gallinas[otraGallina][1] == nuevaColumnaGallina) {

                                            posicionOcupada = true;
                                        }

                                        otraGallina++;
                                    }

                                    if (posicionOcupada == false) {

                                        if (movimiento != 4
                                                && mundo[nuevaFilaGallina][nuevaColumnaGallina] == 4) {

                                            int salidaFila;
                                            int salidaColumna;

                                            if (nuevaFilaGallina == filaToboganUno
                                                    && nuevaColumnaGallina == columnaToboganUno) {

                                                salidaFila = filaToboganDos;
                                                salidaColumna = columnaToboganDos;

                                            } else {
                                                salidaFila = filaToboganUno;
                                                salidaColumna = columnaToboganUno;
                                            }

                                            boolean salidaOcupada = false;

                                            if (salidaFila == filaCampesino
                                                    && salidaColumna == columnaCampesino) {
                                                salidaOcupada = true;
                                            }

                                            otraGallina = 0;

                                            while (otraGallina < gallinas.length) {

                                                if (otraGallina != gallinaActual
                                                        && gallinas[otraGallina][0] == salidaFila
                                                        && gallinas[otraGallina][1] == salidaColumna) {

                                                    salidaOcupada = true;
                                                }

                                                otraGallina++;
                                            }

                                            if (salidaOcupada == false) {
                                                nuevaFilaGallina = salidaFila;
                                                nuevaColumnaGallina = salidaColumna;
                                            }
                                        }

                                        gallinas[gallinaActual][0] = nuevaFilaGallina;
                                        gallinas[gallinaActual][1] = nuevaColumnaGallina;
                                    }
                                }
                            }
                        }

                        gallinaActual++;
                    }
                }

                turno++;
            }

        } while (jugando == true && gallinasCapturadas < 5);

                limpiarPantalla();

        int filaFinal = 0;

        while (filaFinal < mundo.length) {
            int columnaFinal = 0;

            while (columnaFinal < mundo[filaFinal].length) {

                if (filaFinal == filaCampesino
                        && columnaFinal == columnaCampesino) {
                    System.out.print("_O_");
                } else {

                    boolean hayGallina = false;
                    int gallinaActual = 0;

                    while (gallinaActual < gallinas.length) {

                        if (gallinas[gallinaActual][0] == filaFinal
                                && gallinas[gallinaActual][1] == columnaFinal) {
                            hayGallina = true;
                        }

                        gallinaActual++;
                    }

                    if (hayGallina == true) {
                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[mundo[filaFinal][columnaFinal]]);
                    }
                }

                columnaFinal++;
            }

            System.out.println();
            filaFinal++;
        }

        System.out.println("Turno " + turno
                + " | Gallinas capturadas: " + gallinasCapturadas + "/5");

        if (gallinasCapturadas == 5) {
            System.out.println("Todas las gallinas capturadas en "
                    + turno + " turnos.");
        } else {
            System.out.println("Partida abandonada.");
        }

        teclado.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}



