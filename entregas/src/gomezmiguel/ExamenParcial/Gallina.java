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

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };
        boolean[] gallinaLibre = { true, true, true, true, true };

        Scanner scanner = new Scanner(System.in);
        int turnos = 0;
        int capturadas = 0;
        boolean jugando = true;

        do {
            limpiarPantalla();
            for (int f = 0; f < mundo.length; f++) {
                for (int c = 0; c < mundo[f].length; c++) {
                    if (f == filaCampesino && c == columnaCampesino) {
                        System.out.print("_O_");
                    } else {
                        boolean hayGallina = false;
                        for (int g = 0; g < gallinas.length; g++) {
                            if (gallinaLibre[g] && gallinas[g][0] == f && gallinas[g][1] == c) {
                                hayGallina = true;
                            }
                        }
                        if (hayGallina) {
                            System.out.print(" G ");
                        } else {
                            System.out.print(mosaicos[mundo[f][c]]);
                        }
                    }
                }
                System.out.println();
            }

            System.out.println("Turno " + turnos + " | Gallinas capturadas: " + capturadas + "/5");
            System.out.print("WASD (Q para salir) > ");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("Q")) {
                jugando = false;
            } else {
                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (entrada.equalsIgnoreCase("W")) {
                    nuevaFila--;
                } else if (entrada.equalsIgnoreCase("S")) {
                    nuevaFila++;
                } else if (entrada.equalsIgnoreCase("A")) {
                    nuevaColumna--;
                } else if (entrada.equalsIgnoreCase("D")) {
                    nuevaColumna++;
                }

                int terrenoDestino = mundo[nuevaFila][nuevaColumna];
                if (terrenoDestino == 0 || terrenoDestino == 4) {
                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                for (int g = 0; g < gallinas.length; g++) {
                    if (gallinaLibre[g] && gallinas[g][0] == filaCampesino && gallinas[g][1] == columnaCampesino) {
                        gallinaLibre[g] = false;
                        capturadas++;
                    }
                }

                turnos++;
            }
        } while (jugando);

        scanner.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}