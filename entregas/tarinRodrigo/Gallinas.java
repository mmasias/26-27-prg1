import java.util.Scanner;

public class Gallinas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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
        boolean[] capturadas = new boolean[gallinas.length];

        int turnos = 0;
        int totalCapturadas = 0;
        boolean jugando = true;
        boolean abandonada = false;

        while (jugando) {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, capturadas, turnos, totalCapturadas);

            System.out.print("WASD (Q para salir) > ");
            String tecla = scanner.nextLine();

            if (tecla.equalsIgnoreCase("Q")) {
                abandonada = true;
                jugando = false;
            } else {
                turnos++;
            }
        }

        limpiarPantalla();
        dibujarMundo(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, capturadas, turnos, totalCapturadas);
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turnos + " turnos.");
        }
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCampesino, int columnaCampesino, int[][] gallinas, boolean[] capturadas, int turnos, int totalCapturadas) {
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (f == filaCampesino && c == columnaCampesino) {
                    System.out.print("_O_");
                } else if (indiceGallinaEn(f, c, gallinas, capturadas) != -1) {
                    System.out.print(" G ");
                } else {
                    System.out.print(mosaicos[mundo[f][c]]);
                }
            }
            System.out.println();
        }
        System.out.println("Turno " + turnos + " | Gallinas capturadas: " + totalCapturadas + "/" + gallinas.length);
    }

    static int indiceGallinaEn(int fila, int columna, int[][] gallinas, boolean[] capturadas) {
        for (int i = 0; i < gallinas.length; i++) {
            if (!capturadas[i] && gallinas[i][0] == fila && gallinas[i][1] == columna) {
                return i;
            }
        }
        return -1;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}