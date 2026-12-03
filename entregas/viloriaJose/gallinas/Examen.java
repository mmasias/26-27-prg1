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

        final String[] MOSAICOS = { " . ", "[#]", "^Y^", "~~~", "(U)" };
        final String PERSONAJE = "_O_";
        final String GALLINA = " G ";

        int posicionCampesino[] = { 7, 11 };

        boolean estaJugando = true;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        int turnos = 0;
        int capturadas = 0;

        do {
            dibujar(mundo, posicionCampesino[0], posicionCampesino[1], MOSAICOS, PERSONAJE, GALLINA, gallinas, turnos, capturadas);
            estaJugando = mover(posicionCampesino, mundo, estaJugando);
            if (estaJugando) {
                turnos++;
                capturadas = capturar(posicionCampesino, gallinas, capturadas);
                if (capturadas < gallinas.length) {
                    moverAleatorio(mundo, posicionCampesino, gallinas);
                } else {
                    estaJugando = false;
                }
            }
        } while (estaJugando);

        dibujar(mundo, posicionCampesino[0], posicionCampesino[1], MOSAICOS, PERSONAJE, GALLINA, gallinas, turnos, capturadas);
        if (capturadas == gallinas.length) {
            System.out.println("Todas las gallinas capturadas en " + turnos + " turnos.");
        } else {
            System.out.println("Partida abandonada.");
        }
    }

    static void dibujar(int[][] mundo, int filaCampesino, int columnaCampesino, String[] MOSAICOS, String PERSONAJE, String GALLINA, int[][] gallinas, int turnos, int capturadas) {

        limpiarPantalla();
        for (int fila = 0; fila < 14; fila++) {
            for (int columna = 0; columna < 22; columna++) {

                String dibujo = MOSAICOS[mundo[fila][columna]];

                for (int i = 0; i < gallinas.length; i++) {
                    if (fila == gallinas[i][0] && columna == gallinas[i][1]) {
                        dibujo = GALLINA;
                    }
                }

                if (fila == filaCampesino && columna == columnaCampesino) {
                    dibujo = PERSONAJE;
                }
    
                System.out.print(dibujo);
            }
            System.out.println();
        }

        System.out.println("Turno " + turnos + " | Gallinas capturadas: " + capturadas + "/" + gallinas.length);
    }

    static boolean mover (int[] posicionCampesino, int[][] mundo, boolean estaJugando){
        Scanner scanner = new Scanner(System.in);
  
        int filaOriginal = posicionCampesino[0];
        int columnaOriginal = posicionCampesino[1];
        System.out.print("WASD (Q para salir) > ");
        String opcionDelUsuario = scanner.nextLine();

        if (opcionDelUsuario.equalsIgnoreCase("w")) {
            posicionCampesino[0]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("a")) {
            posicionCampesino[1]--;
        } else if (opcionDelUsuario.equalsIgnoreCase("s")) {
            posicionCampesino[0]++;
        } else if (opcionDelUsuario.equalsIgnoreCase("d")) {
            posicionCampesino[1]++;
        } else if (opcionDelUsuario.equalsIgnoreCase("q")) {
            estaJugando = !estaJugando;
        }

        if (mundo[posicionCampesino[0]][posicionCampesino[1]] %4 != 0){
            posicionCampesino[0] = filaOriginal;
            posicionCampesino[1] = columnaOriginal;
        }
        return estaJugando;
    }

    static int capturar(int[] posicionCampesino, int[][] gallinas, int capturadas) {
        for (int i = 0; i < gallinas.length; i++) {
            if (posicionCampesino[0] == gallinas[i][0] && posicionCampesino[1] == gallinas[i][1]) {
                gallinas[i][0] = -1;
                gallinas[i][1] = -1;
                capturadas++;
            }
        }
        return capturadas;
    }

    static void moverAleatorio(int[][] mundo, int[] posicionCampesino, int[][] gallinas) {
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] != -1) {
                int[] posicionGallina = { gallinas[i][0], gallinas[i][1] };
                int numero = (int) (Math.random() * 5);

                if (numero == 0) {
                    posicionGallina[0]--;
                } else if (numero == 1) {
                    posicionGallina[0]++;
                } else if (numero == 2) {
                    posicionGallina[1]--;
                } else if (numero == 3) {
                    posicionGallina[1]++;
                }

                int terreno = mundo[posicionGallina[0]][posicionGallina[1]];
                if ((terreno == 0 || terreno == 3 || terreno == 4) && !verificarPosicionOcupada(posicionGallina[0], posicionGallina[1], posicionCampesino, gallinas, i)) {
                    gallinas[i][0] = posicionGallina[0];
                    gallinas[i][1] = posicionGallina[1];
                }
            }
        }
    }

    static boolean verificarPosicionOcupada(int fila, int columna, int[] posicionCampesino, int[][] gallinas, int indiceActual) {
        if (fila == posicionCampesino[0] && columna == posicionCampesino[1]) {
            return true;
        }
        for (int j = 0; j < gallinas.length; j++) {
            if (j != indiceActual && gallinas[j][0] == fila && gallinas[j][1] == columna) {
                return true;
            }
        }
        return false;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
