import java.util.Scanner;

public class ExamenGallinas {

    static final int FILA = 0;
    static final int COLUMNA = 1;
    static final int CAPTURADA = -1;
    static final int VACIO = 0;
    static final int TOBOGAN = 4;
    static int totalFilas;
    static int totalColumnas;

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

        int[] posicionCampesino = { 7, 11 };

        int[][] posicionGallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        totalFilas = mundo.length;
        totalColumnas = mundo[0].length;

        Scanner scanner = new Scanner(System.in);
        int[] turno = { 0 };
        boolean[] estaJugando = { true };

        do {
            imprimir(mundo, mosaicos, posicionCampesino, posicionGallinas, turno);
            moverCampesino(scanner, mundo, posicionCampesino, turno, estaJugando);
            capturarGallinas(posicionCampesino, posicionGallinas);
            moverGallinas(mundo, posicionCampesino, posicionGallinas);
        } while (partidaEnCurso(estaJugando, posicionGallinas));

        mostrarFinal(mundo, mosaicos, posicionCampesino, posicionGallinas, turno);

        scanner.close();
    }

    static boolean partidaEnCurso(boolean[] estaJugando, int[][] posicionGallinas) {
        return estaJugando[0] && !hanCapturadoTodas(posicionGallinas);
    }

    static int contarGallinasCapturadas(int[][] posicionGallinas) {

        int capturadas = 0;

        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            if (posicionGallinas[gallina][FILA] == CAPTURADA) {
                capturadas++;
            }
        }

        return capturadas;
    }

    static boolean hanCapturadoTodas(int[][] posicionGallinas) {
        return contarGallinasCapturadas(posicionGallinas) == posicionGallinas.length;
    }

    static void mostrarFinal(int[][] mundo, String[] mosaicos, int[] posicionCampesino,
            int[][] posicionGallinas, int[] turno) {
        if (hanCapturadoTodas(posicionGallinas)) {
            imprimir(mundo, mosaicos, posicionCampesino, posicionGallinas, turno);
            System.out.println("¡Has capturado todas las gallinas en " + turno[0] + " turnos!");
        }
    }

    static void capturarGallinas(int[] posicionCampesino, int[][] posicionGallinas) {

        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            if (posicionGallinas[gallina][FILA] == posicionCampesino[FILA]
                    && posicionGallinas[gallina][COLUMNA] == posicionCampesino[COLUMNA]) {
                posicionGallinas[gallina][FILA] = CAPTURADA;
                posicionGallinas[gallina][COLUMNA] = CAPTURADA;
            }
        }
    }

    static void moverGallinas(int[][] mundo, int[] posicionCampesino, int[][] posicionGallinas) {

        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            int filaAnterior = posicionGallinas[gallina][FILA];
            int columnaAnterior = posicionGallinas[gallina][COLUMNA];

            final int ARRIBA = 0;
            final int ABAJO = 1;
            final int IZQUIERDA = 2;
            final int DERECHA = 3;
            final int OPCIONES_DE_MOVIMIENTO = 5;

            int direccion = (int) (Math.random() * OPCIONES_DE_MOVIMIENTO);

            if (direccion == ARRIBA) {
                posicionGallinas[gallina][FILA]--;
            }
            if (direccion == ABAJO) {
                posicionGallinas[gallina][FILA]++;
            }
            if (direccion == IZQUIERDA) {
                posicionGallinas[gallina][COLUMNA]--;
            }
            if (direccion == DERECHA) {
                posicionGallinas[gallina][COLUMNA]++;
            }

            int filaNueva = posicionGallinas[gallina][FILA];
            int columnaNueva = posicionGallinas[gallina][COLUMNA];

            boolean dentroDelMundo = filaNueva >= 0 && filaNueva < totalFilas
                    && columnaNueva >= 0 && columnaNueva < totalColumnas;

            final int AGUA = 3;

            boolean puedePasar = false;
            if (dentroDelMundo) {
                int mosaico = mundo[filaNueva][columnaNueva];
                puedePasar = mosaico == VACIO || mosaico == AGUA || mosaico == TOBOGAN;
            }

            if (puedePasar && mundo[filaNueva][columnaNueva] == TOBOGAN) {
                int filaOrigenTobogan = filaNueva;
                int columnaOrigenTobogan = columnaNueva;

                for (int fila = 0; fila < totalFilas; fila++) {
                    for (int columna = 0; columna < totalColumnas; columna++) {
                        if (mundo[fila][columna] == TOBOGAN
                                && (fila != filaOrigenTobogan || columna != columnaOrigenTobogan)) {
                            filaNueva = fila;
                            columnaNueva = columna;
                        }
                    }
                }

                posicionGallinas[gallina][FILA] = filaNueva;
                posicionGallinas[gallina][COLUMNA] = columnaNueva;
            }

            if (filaNueva == posicionCampesino[FILA] && columnaNueva == posicionCampesino[COLUMNA]) {
                puedePasar = false;
            }

            for (int otraGallina = 0; otraGallina < posicionGallinas.length; otraGallina++) {
                if (otraGallina != gallina && posicionGallinas[otraGallina][FILA] == filaNueva
                        && posicionGallinas[otraGallina][COLUMNA] == columnaNueva) {
                    puedePasar = false;
                }
            }

            if (!puedePasar) {
                posicionGallinas[gallina][FILA] = filaAnterior;
                posicionGallinas[gallina][COLUMNA] = columnaAnterior;
            }
        }
    }

    static void moverCampesino(Scanner scanner, int[][] mundo, int[] posicionCampesino, int[] turno,
            boolean[] estaJugando) {
        System.out.print("Movimiento (W/A/S/D, Q para salir): ");
        String tecla = scanner.nextLine();
        turno[0]++;

        int filaAnterior = posicionCampesino[FILA];
        int columnaAnterior = posicionCampesino[COLUMNA];

        if (tecla.equalsIgnoreCase("q")) {
            estaJugando[0] = false;
        }
        if (tecla.equalsIgnoreCase("w")) {
            posicionCampesino[FILA]--;
        }
        if (tecla.equalsIgnoreCase("s")) {
            posicionCampesino[FILA]++;
        }
        if (tecla.equalsIgnoreCase("a")) {
            posicionCampesino[COLUMNA]--;
        }
        if (tecla.equalsIgnoreCase("d")) {
            posicionCampesino[COLUMNA]++;
        }

        int filaNueva = posicionCampesino[FILA];
        int columnaNueva = posicionCampesino[COLUMNA];

        boolean dentroDelMundo = filaNueva >= 0 && filaNueva < totalFilas
                && columnaNueva >= 0 && columnaNueva < totalColumnas;

        boolean puedePasar = false;
        if (dentroDelMundo) {
            int mosaico = mundo[filaNueva][columnaNueva];
            puedePasar = mosaico == VACIO || mosaico == TOBOGAN;
        }

        if (!puedePasar) {
            posicionCampesino[FILA] = filaAnterior;
            posicionCampesino[COLUMNA] = columnaAnterior;
        }
    }

    static void imprimir(int[][] mundo, String[] mosaicos, int[] posicionCampesino,
            int[][] posicionGallinas, int[] turno) {
        final String ASPECTO_GALLINA = " G ";
        final String ASPECTO_CAMPESINO = "_0_";

        limpiarPantalla();
        for (int fila = 0; fila < totalFilas; fila++) {
            for (int columna = 0; columna < totalColumnas; columna++) {
                String celda = mosaicos[mundo[fila][columna]];

                for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
                    if (posicionGallinas[gallina][FILA] == fila && posicionGallinas[gallina][COLUMNA] == columna) {
                        celda = ASPECTO_GALLINA;
                    }
                }

                if (posicionCampesino[FILA] == fila && posicionCampesino[COLUMNA] == columna) {
                    celda = ASPECTO_CAMPESINO;
                }

                System.out.print(celda);
            }
            System.out.println();
        }
        System.out.println("Turno " + turno[0] + " | Gallinas capturadas: "
                + contarGallinasCapturadas(posicionGallinas) + "/"
                + posicionGallinas.length);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}