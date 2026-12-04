import java.util.Scanner;

public class JuegoGallinas {

    static final int HIERBA = 0;
    static final int VALLA = 1;
    static final int ARBOL = 2;
    static final int AGUA = 3;
    static final int TOBOGAN = 4;

    static final int FILA = 0;
    static final int COLUMNA = 1;

    static final int ARRIBA = 0;
    static final int ABAJO = 1;
    static final int IZQUIERDA = 2;
    static final int DERECHA = 3;
    static final int QUIETO = 4;
    static final int[] DESPLAZAMIENTO_FILA = { -1, 1, 0, 0, 0 };
    static final int[] DESPLAZAMIENTO_COLUMNA = { 0, 0, -1, 1, 0 };

    static final String MOSAICO_CAMPESINO = "_O_";
    static final String MOSAICO_GALLINA = " G ";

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

        int[] campesino = { filaCampesino, columnaCampesino };

        boolean[] gallinaLibre = new boolean[gallinas.length];
        for (int gallina = 0; gallina < gallinas.length; gallina++) {
            gallinaLibre[gallina] = true;
        }

        int[][] bocas = buscarBocas(mundo);

        Scanner entrada = new Scanner(System.in);
        int turno = 0;
        boolean abandonada = false;

        while (!abandonada && quedanGallinasLibres(gallinaLibre)) {
            dibujarMundo(mundo, mosaicos, campesino, gallinas, gallinaLibre, turno);
            System.out.print("WASD (Q para salir) > ");
            String tecla = entrada.nextLine();

            if (tecla.equalsIgnoreCase("Q")) {
                abandonada = true;
            } else {
                turno++;
                moverCampesino(mundo, campesino, direccionDeTecla(tecla));
                capturarGallina(campesino, gallinas, gallinaLibre);
                moverGallinas(mundo, campesino, gallinas, gallinaLibre, bocas);
            }
        }

        dibujarMundo(mundo, mosaicos, campesino, gallinas, gallinaLibre, turno);
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        }
        entrada.close();
    }

    static int[][] buscarBocas(int[][] mundo) {
        int[][] bocas = new int[2][2];
        int encontradas = 0;
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (mundo[fila][columna] == TOBOGAN) {
                    bocas[encontradas][FILA] = fila;
                    bocas[encontradas][COLUMNA] = columna;
                    encontradas++;
                }
            }
        }
        return bocas;
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int[] campesino, int[][] gallinas,
            boolean[] gallinaLibre, int turno) {
        limpiarPantalla();
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == campesino[FILA] && columna == campesino[COLUMNA]) {
                    System.out.print(MOSAICO_CAMPESINO);
                } else if (buscarGallina(fila, columna, gallinas, gallinaLibre) != -1) {
                    System.out.print(MOSAICO_GALLINA);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turno + " | Gallinas capturadas: "
                + contarCapturadas(gallinaLibre) + "/" + gallinas.length);
    }

    static int direccionDeTecla(String tecla) {
        if (tecla.equalsIgnoreCase("W")) {
            return ARRIBA;
        } else if (tecla.equalsIgnoreCase("S")) {
            return ABAJO;
        } else if (tecla.equalsIgnoreCase("A")) {
            return IZQUIERDA;
        } else if (tecla.equalsIgnoreCase("D")) {
            return DERECHA;
        }
        return QUIETO;
    }

    static void moverCampesino(int[][] mundo, int[] campesino, int direccion) {
        int filaDestino = campesino[FILA] + DESPLAZAMIENTO_FILA[direccion];
        int columnaDestino = campesino[COLUMNA] + DESPLAZAMIENTO_COLUMNA[direccion];

        if (campesinoPuedePisar(mundo[filaDestino][columnaDestino])) {
            campesino[FILA] = filaDestino;
            campesino[COLUMNA] = columnaDestino;
        }
    }

    static void capturarGallina(int[] campesino, int[][] gallinas, boolean[] gallinaLibre) {
        int gallina = buscarGallina(campesino[FILA], campesino[COLUMNA], gallinas, gallinaLibre);
        if (gallina != -1) {
            gallinaLibre[gallina] = false;
        }
    }

    static void moverGallinas(int[][] mundo, int[] campesino, int[][] gallinas, boolean[] gallinaLibre,
            int[][] bocas) {
        for (int gallina = 0; gallina < gallinas.length; gallina++) {
            if (gallinaLibre[gallina]) {
                int direccion = (int) (Math.random() * 5);
                int filaDestino = gallinas[gallina][FILA] + DESPLAZAMIENTO_FILA[direccion];
                int columnaDestino = gallinas[gallina][COLUMNA] + DESPLAZAMIENTO_COLUMNA[direccion];

                if (direccion != QUIETO
                        && gallinaPuedePisar(mundo[filaDestino][columnaDestino])
                        && !estaOcupada(filaDestino, columnaDestino, campesino, gallinas, gallinaLibre)) {
                    gallinas[gallina][FILA] = filaDestino;
                    gallinas[gallina][COLUMNA] = columnaDestino;

                    if (mundo[filaDestino][columnaDestino] == TOBOGAN) {
                        usarTobogan(gallinas[gallina], campesino, gallinas, gallinaLibre, bocas);
                    }
                }
            }
        }
    }

    static void usarTobogan(int[] gallina, int[] campesino, int[][] gallinas, boolean[] gallinaLibre,
            int[][] bocas) {
        int[] salida = bocas[0];
        if (gallina[FILA] == bocas[0][FILA] && gallina[COLUMNA] == bocas[0][COLUMNA]) {
            salida = bocas[1];
        }

        if (!estaOcupada(salida[FILA], salida[COLUMNA], campesino, gallinas, gallinaLibre)) {
            gallina[FILA] = salida[FILA];
            gallina[COLUMNA] = salida[COLUMNA];
        }
    }

    static boolean campesinoPuedePisar(int terreno) {
        return terreno == HIERBA || terreno == TOBOGAN;
    }

    static boolean gallinaPuedePisar(int terreno) {
        return terreno != VALLA && terreno != ARBOL;
    }

    static boolean estaOcupada(int fila, int columna, int[] campesino, int[][] gallinas, boolean[] gallinaLibre) {
        boolean estaElCampesino = fila == campesino[FILA] && columna == campesino[COLUMNA];
        return estaElCampesino || buscarGallina(fila, columna, gallinas, gallinaLibre) != -1;
    }

    static int buscarGallina(int fila, int columna, int[][] gallinas, boolean[] gallinaLibre) {
        for (int gallina = 0; gallina < gallinas.length; gallina++) {
            if (gallinaLibre[gallina] && gallinas[gallina][FILA] == fila && gallinas[gallina][COLUMNA] == columna) {
                return gallina;
            }
        }
        return -1;
    }

    static int contarCapturadas(boolean[] gallinaLibre) {
        int capturadas = 0;
        for (int gallina = 0; gallina < gallinaLibre.length; gallina++) {
            if (!gallinaLibre[gallina]) {
                capturadas++;
            }
        }
        return capturadas;
    }

    static boolean quedanGallinasLibres(boolean[] gallinaLibre) {
        return contarCapturadas(gallinaLibre) < gallinaLibre.length;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}