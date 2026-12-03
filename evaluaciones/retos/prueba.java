boolean[] vivas = {true, true, true, true, true};

        int capturadas = 0;
        int turno = 0;

        Scanner teclado = new Scanner(System.in);

        String orden = "";

        // Bucle principal del juego
        do {

            limpiarPantalla();

            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas, vivas);

            System.out.println("Turno: " + turno);
            System.out.println("Gallinas capturadas: " + capturadas + "/5");
            System.out.println("W: arriba | A: izquierda");
            System.out.println("S: abajo | D: derecha | Q: salir");

            System.out.print("Movimiento: ");
            orden = teclado.nextLine().toUpperCase();

            if (orden.length() > 0 && !orden.equals("Q")) {

                char tecla = orden.charAt(0);

                int nf = filaCampesino;
                int nc = columnaCampesino;

                // Movimiento del campesino
                if (tecla == 'W') {
                    nf--;
                } else if (tecla == 'S') {
                    nf++;
                } else if (tecla == 'A') {
                    nc--;
                } else if (tecla == 'D') {
                    nc++;
                }

                // Comprobar los limites del mundo
                if (nf >= 0 && nf < mundo.length &&
                    nc >= 0 && nc < mundo[0].length) {

                    int terreno = mundo[nf][nc];

                    // El campesino pasa por hierba y tobogan
                    if (terreno == 0 || terreno == 4) {

                        // Si entra en el tobogan sale por la otra boca
                        if (terreno == 4) {
                            int[] salida = buscarOtraBoca(mundo, nf, nc);
                            nf = salida[0];
                            nc = salida[1];
                        }

                        filaCampesino = nf;
                        columnaCampesino = nc;

                        // Comprobar si captura una gallina
                        capturadas = capturarGallina(
                                gallinas, vivas,
                                filaCampesino, columnaCampesino,
                                capturadas);

                        // Mover las gallinas
                        moverGallinas(mundo, gallinas, vivas,
                                filaCampesino, columnaCampesino);

                        turno++;
                    }
                }
            }

        } while (capturadas < 5 && !orden.equals("Q"));

        dibujarMundo(mundo, mosaicos, filaCampesino,
                columnaCampesino, gallinas, vivas);

        if (capturadas == 5) {
            System.out.println("¡Has ganado! Has capturado todas las gallinas.");
        } else {
            System.out.println("Has abandonado la partida.");
        }

    }

    // Dibujar el mundo
    static void dibujarMundo(int[][] mundo, String[] mosaicos,
            int fila, int columna, int[][] gallinas,
            boolean[] vivas) {

        for (int f = 0; f < mundo.length; f++) {

            for (int c = 0; c < mundo[f].length; c++) {

                if (f == fila && c == columna) {

                    System.out.print("O");

                } else {

                    boolean hayGallina = false;

                    for (int i = 0; i < gallinas.length; i++) {

                        if (vivas[i] &&
                            gallinas[i][0] == f &&
                            gallinas[i][1] == c) {

                            System.out.print(" G ");
                            hayGallina = true;
                        }
                    }

                    if (!hayGallina) {
                        System.out.print(mosaicos[mundo[f][c]]);
                    }
                }
            }

            System.out.println();
        }
    }

    // Capturar gallinas
    static int capturarGallina(int[][] gallinas,
            boolean[] vivas, int fila, int columna,
            int capturadas) {

        for (int i = 0; i < gallinas.length; i++) {

            if (vivas[i] &&
                gallinas[i][0] == fila &&
                gallinas[i][1] == columna) {

                vivas[i] = false;
                capturadas++;

                System.out.println("¡Gallina capturada!");
            }
        }

        return capturadas;
    }

    // Buscar la otra boca del tobogan
    static int[] buscarOtraBoca(int[][] mundo,
            int fila, int columna) {

        int[] salida = {fila, columna};

        for (int f = 0; f < mundo.length; f++) {

            for (int c = 0; c < mundo[f].length; c++) {

                if (mundo[f][c] == 4 &&
                    (f != fila || c != columna)) {

                    salida[0] = f;
                    salida[1] = c;
                }
            }
        }

        return salida;
    }

    // Movimiento aleatorio de las gallinas
    static void moverGallinas(int[][] mundo,
            int[][] gallinas, boolean[] vivas,
            int filaCampesino, int columnaCampesino) {

        int[] df = {-1, 1, 0, 0, 0};
        int[] dc = {0, 0, -1, 1, 0};

        for (int i = 0; i < gallinas.length; i++) {

            if (vivas[i]) {

                // Numero aleatorio entre 0 y 4
                int movimiento = (int)(Math.random() * 5);

                int nf = gallinas[i][0] + df[movimiento];
                int nc = gallinas[i][1] + dc[movimiento];

                if (nf >= 0 && nf < mundo.length &&
                    nc >= 0 && nc < mundo[0].length) {

                    int terreno = mundo[nf][nc];

                    // Las gallinas pasan por hierba, agua y tobogan
                    if (terreno == 0 || terreno == 3 ||
                        terreno == 4) {

                        // Si entra en el tobogan sale por la otra boca
                        if (terreno == 4) {
                            int[] salida = buscarOtraBoca(mundo, nf, nc);
                            nf = salida[0];
                            nc = salida[1];
                        }

                        boolean ocupada = false;

                        // Comprobar si esta el campesino
                        if (nf == filaCampesino &&
                            nc == columnaCampesino) {
                            ocupada = true;
                        }

                        // Comprobar si hay otra gallina
                        for (int j = 0; j < gallinas.length; j++) {

                            if (j != i && vivas[j] &&
                                gallinas[j][0] == nf &&
                                gallinas[j][1] == nc) {

                                ocupada = true;
                            }
                        }

                        if (!ocupada) {
                            gallinas[i][0] = nf;
                            gallinas[i][1] = nc;
                        }
                    }
                }
            }
        }
    }

    // Limpiar pantalla
    static void limpiarPantalla() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}