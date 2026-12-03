import java.util.Random;
import java.util.Scanner;

public class RetoParcial2 {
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

        boolean[] vivas = { true, true, true, true, true };

        int capturadas = 0;
        int turno = 0;

        Scanner teclado = new Scanner(System.in);
        String orden = "";

        do {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas, vivas);

            System.out.println("Turno: " + turno);
            System.out.println("Gallinas capturadas: " + capturadas);
            System.out.println("Controles: W (arriba), A (izquierda), S (abajo), D (derecha), Q (salir)");
            System.out.print("Movimiento: ");
            orden = teclado.nextLine().toUpperCase();

            if (orden..length() > 0 && !orden.equals("Q")) {

                char tecla = orden.charAt(0);

                int nf = filaCampesino;
                int nc = columnaCampesino;

                if (tecla == 'W') {
                    nf--;
                } else if (tecla == 'S') {
                    nf++;
                } else if (tecla == 'A') {
                    nc--;
                } else if (tecla == 'D') {
                    nc++;
                }

               if (terreno == 0 || terreno == 4) {
                    if (terreno == 4) {
                        int[] salida = buscarOtraBoca(mundo, nf, nc);
                        nf = salida[0];
                        nc = salida[1];
                    }
                    filaCampesino = nf;
                    columnaCampesino = nc;

                    capturadas = capturarGallinas(filaCampesino, columnaCampesino, gallinas, vivas, capturadas);


                    moverGallinas(mundo, gallinas, vivas, filaCampesino, columnaCampesino);

                    turno++;

                }

            } while (capturadas < 5 && !orden.equals("Q"));

            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas, vivas);

                    if (capturadas == 5) {
                        System.out.println("¡Felicidades! Has capturado todas las gallinas.");
                    } else {
                        System.out.println("Has salido del juego.");
                    }


                


                }

                static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino,
                                         int columnaCampesino, int[][] gallinas, boolean[] vivas) {ç

                                            for (int i = 0; i < mundo.length; i++) {
                                                for (int j = 0; j < mundo[i].length; j++) {
                                                    if (i == filaCampesino && j == columnaCampesino) {
                                                        System.out.print(" C ");
                                                    } else {
                                                        boolean hayGallina = false;
                                                        for (int k = 0; k < gallinas.length; k++) {
                                                            if (vivas[k] && gallinas[k][0] == i && gallinas[k][1] == j) {
                                                                System.out.print(" G ");
                                                                hayGallina = true;
                                                                break;
                                                            }
                                                        }
                                                        if (!hayGallina) {
                                                            System.out.print(mosaicos[mundo[i][j]]);
                                                        }
                                                    }
                                                }
                                                System.out.println();

                                            }


                                    static int capturarGallinas(int filaCampesino, int columnaCampesino, int[][] gallinas, boolean[] vivas, int capturadas) {
                                        for (int i = 0; i < gallinas.length; i++) {
                                            if (vivas[i] && gallinas[i][0] == filaCampesino && gallinas[i][1] == columnaCampesino) {
                                                vivas[i] = false;
                                                capturadas++;
                                                System.out.println("¡Has capturado una gallina!");
                                            }
                                        }
                                        return capturadas;
                                    }

                                    static int[] buscarOtraBoca(int[][] mundo, int fila, int columna) {
                                        for (int i = 0; i < mundo.length; i++) {
                                            for (int j = 0; j < mundo[i].length; j++) {
                                                if (mundo[i][j] == 4 && (i != fila || j != columna)) {
                                                    return new int[]{i, j};
                                                }
                                            }
                                        }
                                        return new int[]{fila, columna};
                                    }

                                    static void moverGallinas(int[][] mundo, int[][] gallinas, boolean[] vivas, int filaCampesino, int columnaCampesino) {
                                        Random rand = new Random();
                                        for (int i = 0; i < gallinas.length; i++) {
                                            if (vivas[i]) {
                                                int filaActual = gallinas[i][0];
                                                int columnaActual = gallinas[i][1];

                                                int direccion = rand.nextInt(4);
                                                int nuevaFila = filaActual;
                                                int nuevaColumna = columnaActual;

                                                if (direccion == 0) {
                                                    nuevaFila--;
                                                } else if (direccion == 1) {
                                                    nuevaFila++;
                                                } else if (direccion == 2) {
                                                    nuevaColumna--;
                                                } else if (direccion == 3) {
                                                    nuevaColumna++;
                                                }

                                                if (nuevaFila >= 0 && nuevaFila < mundo.length &&
                                                        nuevaColumna >= 0 && nuevaColumna < mundo[0].length &&
                                                        (mundo[nuevaFila][nuevaColumna] == 0 || mundo[nuevaFila][nuevaColumna] == 4)) {
                                                    gallinas[i][0] = nuevaFila;
                                                    gallinas[i][1] = nuevaColumna;
                                                }
                                            }
                                        }
                                    }

            
                   
        


    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
