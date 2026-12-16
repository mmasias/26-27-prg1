public class Gallina {

    static int filaCampesino;
    static int columnaCampesino;
    static int[][] gallinas;
    static int capturadas = 0;
    static int turno = 0;
    static int[][] mundo = new int[14][22];

    
    static void dibujarMundo() {
    for (int fila = 0; fila < mundo.length; fila++) {

        for (int columna = 0; columna < mundo[fila].length; columna++) {

            if (fila == filaCampesino &&
                columna == columnaCampesino) {

                System.out.print("_O_");

            } else if (hayGallina(fila, columna)) {

                System.out.print(" G ");

            } else {

                dibujarTerreno(mundo[fila][columna]);
            }
        }

        System.out.println();
    }

    System.out.println("Turno " + turno +
            " | Gallinas capturadas: " + capturadas + "/5");
    }

    static boolean hayGallina(int fila, int columna) {

    for (int i = 0; i < gallinas.length; i++) {
        if (gallinas[i][0] == fila &&
            gallinas[i][1] == columna) {
            return true;
        }
    }
    return false;
    }

    static void dibujarTerreno(int terreno) {
    switch (terreno) {
        case 0:
            System.out.print(" . ");
            break;

        case 1:
            System.out.print("[#]");
            break;

        case 2:
            System.out.print("^Y^");
            break;

        case 3:
            System.out.print("~~~");
            break;

        case 4:
            System.out.print("(U)");
            break;
        }
    }

    static boolean puedePasarCampesino(int fila, int columna) {
    int terreno = mundo[fila][columna];
    return terreno == 0 || terreno == 4;
    }

    
    static void moverCampesino(char tecla) {

    int nuevaFila = filaCampesino;
    int nuevaColumna = columnaCampesino;

    switch (Character.toUpperCase(tecla)) {

        case 'W':
            nuevaFila--;
            break;

        case 'S':
            nuevaFila++;
            break;

        case 'A':
            nuevaColumna--;
            break;

        case 'D':
            nuevaColumna++;
            break;
    }

    if (puedePasarCampesino(nuevaFila, nuevaColumna)) {

        filaCampesino = nuevaFila;
        columnaCampesino = nuevaColumna;

        capturarGallina();
        }
    }

    static void capturarGallina() {

    for (int i = 0; i < gallinas.length; i++) {

        if (gallinas[i][0] == filaCampesino &&
            gallinas[i][1] == columnaCampesino) {

            gallinas[i][0] = -1;
            gallinas[i][1] = -1;

            capturadas++;
            }
        }
    }

    static void moverGallinas() {

    for (int i = 0; i < gallinas.length; i++) {

        if (gallinas[i][0] == -1) {
            continue;
        }

        int nuevaFila = gallinas[i][0];
        int nuevaColumna = gallinas[i][1];

        int movimiento = (int) (Math.random() * 5);

        switch (movimiento) {

            case 0:
                nuevaFila--;
                break;

            case 1:
                nuevaFila++;
                break;

            case 2:
                nuevaColumna--;
                break;

            case 3:
                nuevaColumna++;
                break;

            case 4:
                break;
        }

        if (puedePasarGallina(nuevaFila, nuevaColumna)
                && !ocupadaPorCampesino(nuevaFila, nuevaColumna)
                && !ocupadaPorOtraGallina(nuevaFila, nuevaColumna, i)) {

            gallinas[i][0] = nuevaFila;
            gallinas[i][1] = nuevaColumna;

            usarTobogan(i);
            }
        }
    }

    static boolean puedePasarGallina(int fila, int columna) {

    if (fila < 0 || fila >= mundo.length ||
        columna < 0 || columna >= mundo[0].length) {

        return false;
    }
    int terreno = mundo[fila][columna];
    return terreno == 0 || terreno == 3 || terreno == 4;
    }


    static boolean ocupadaPorCampesino(int fila, int columna) {
    return fila == filaCampesino &&
        columna == columnaCampesino;
    }


    static boolean ocupadaPorOtraGallina(int fila, int columna, int indice) {
    for (int i = 0; i < gallinas.length; i++) {

        if (i != indice &&
            gallinas[i][0] == fila &&
            gallinas[i][1] == columna) {

            return true;
        }
    }

    return false;
    }

    static int[] buscarOtraBoca(int filaActual, int columnaActual) {
    for (int fila = 0; fila < mundo.length; fila++) {

        for (int columna = 0; columna < mundo[fila].length; columna++) {

            if (mundo[fila][columna] == 4 &&
                (fila != filaActual || columna != columnaActual)) {

                return new int[]{fila, columna};
            }
        }
    }
    return null;
    }

    static void usarTobogan(int indice) {
    int fila = gallinas[indice][0];
    int columna = gallinas[indice][1];

    if (mundo[fila][columna] == 4) {

        int[] otraBoca = buscarOtraBoca(fila, columna);

        int otraFila = otraBoca[0];
        int otraColumna = otraBoca[1];

        if (!ocupadaPorCampesino(otraFila, otraColumna)
                && !ocupadaPorOtraGallina(otraFila, otraColumna, indice)) {

            gallinas[indice][0] = otraFila;
            gallinas[indice][1] = otraColumna;
        }
    }
    }


}