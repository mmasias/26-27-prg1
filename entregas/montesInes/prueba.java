package entregas.montesInes;

import java.util.Scanner;

public class prueba {
        
        // Localizo las dos bocas del tobogán en la matriz (valor 4)
        int[] bocaFila = new int[2];
        int[] bocaCol = new int[2];
        int encontradas = 0;
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (mundo[f][c] == 4 && encontradas < 2) {
                    bocaFila[encontradas] = f;
                    bocaCol[encontradas] = c;
                    encontradas++;
                }
            }
        }


    

        while (seguir) {
            dibujar(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, libre, turno, capturadas);
            System.out.print("WASD (Q para salir) > ");
            String tecla = sc.nextLine().trim().toUpperCase();

            if (tecla.equals("Q")) {
                abandonada = true;
                seguir = false;
            } else {
                turno++;

                // --- Movimiento del campesino ---
                int nf = filaCampesino;
                int nc = columnaCampesino;
                if (tecla.equals("W")) {
                    nf--;
                } else if (tecla.equals("S")) {
                    nf++;
                } else if (tecla.equals("A")) {
                    nc--;
                } else if (tecla.equals("D")) {
                    nc++;
                }
                // El campesino solo pisa hierba (0) y boca del tobogán (4)
                if (mundo[nf][nc] == 0 || mundo[nf][nc] == 4) {
                    filaCampesino = nf;
                    columnaCampesino = nc;
                }

                // --- Captura ---
                int g = gallinaEn(gallinas, libre, filaCampesino, columnaCampesino);
                if (g != -1) {
                    libre[g] = false;
                    capturadas++;
                }

                if (capturadas == totalGallinas) {
                    seguir = false;
                } else {
                    // --- Movimiento de las gallinas libres ---
                    for (int i = 0; i < totalGallinas; i++) {
                        if (libre[i]) {
                            int numero = (int) (Math.random() * 5);
                            int gf = gallinas[i][0];
                            int gc = gallinas[i][1];
                            if (numero == 0) {
                                gf--;
                            } else if (numero == 1) {
                                gf++;
                            } else if (numero == 2) {
                                gc--;
                            } else if (numero == 3) {
                                gc++;
                            }
                            // numero == 4: se queda quieta

                            boolean seMueve = numero != 4;
                            if (seMueve) {
                                int t = mundo[gf][gc];
                                boolean pisable = t == 0 || t == 3 || t == 4;
                                boolean ocupadaCampesino = gf == filaCampesino && gc == columnaCampesino;
                                boolean ocupadaGallina = gallinaEn(gallinas, libre, gf, gc) != -1;

                                if (pisable && !ocupadaCampesino && !ocupadaGallina) {
                                    gallinas[i][0] = gf;
                                    gallinas[i][1] = gc;

                                    // Si llega a una boca, sale por la otra (si está libre)
                                    if (mundo[gf][gc] == 4) {
                                        int otra = 0;
                                        if (gf == bocaFila[0] && gc == bocaCol[0]) {
                                            otra = 1;
                                        }
                                        int of = bocaFila[otra];
                                        int oc = bocaCol[otra];
                                        boolean otraOcupada = (of == filaCampesino && oc == columnaCampesino)
                                                || gallinaEn(gallinas, libre, of, oc) != -1;
                                        if (!otraOcupada) {
                                            gallinas[i][0] = of;
                                            gallinas[i][1] = oc;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Última vez que se dibuja el mundo
        dibujar(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, libre, turno, capturadas);
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        }
        sc.close();

        static int gallinaEn(int[][] gallinas, boolean[] libre, int f, int c) {
        for (int i = 0; i < gallinas.length; i++) {
            if (libre[i] && gallinas[i][0] == f && gallinas[i][1] == c) {
                return i;
            }
        }
        return -1;
    }

    static void dibujar(int[][] mundo, String[] mosaicos, int filaCampesino, int columnaCampesino,
            int[][] gallinas, boolean[] libre, int turno, int capturadas) {
        limpiarPantalla();
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (f == filaCampesino && c == columnaCampesino) {
                    System.out.print("_O_");
                } else if (gallinaEn(gallinas, libre, f, c) != -1) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[f][c]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + gallinas.length);
    }
}
