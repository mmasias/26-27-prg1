package evaluaciones.retos.cuevasRuben.reto003;

import java.util.Scanner;

public class gallinas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
        boolean hayGallina = false;
        String control = "";
        int turno = 1;
        int gallinasCapturadas = 0;

        do {
            limpiarPantalla();
            for (int i = 0; i < 14; i++) {
                for (int j = 0; j < 22; j++) {
                    hayGallina = false;
                    for (int g = 0; g < gallinas.length; g++) {
                        int filaGallina = gallinas[g][0];
                        int colGallina = gallinas[g][1];
                        if (filaGallina == i && colGallina == j) {
                            hayGallina = true;
                            break;
                        }
                    }

                    int valorCasilla = mundo[i][j];

                    if (i == filaCampesino && j == columnaCampesino) {
                        System.out.print("_O_");

                    } else if (hayGallina) {
                        System.out.print(" G ");
                    } else {
                        System.out.print(mosaicos[valorCasilla]);
                    }

                }
                System.out.println();

            }
            System.out.println("Turno " + turno + " | Gallinas capturadas: " + gallinasCapturadas + "/5");

            System.out.print("WASD (Q para salir) > ");
            control = sc.nextLine();
            turno++;
            switch (control) {
                case "W":
                case "w":
                    if (casillaValida(mundo[filaCampesino - 1][columnaCampesino], 'c')) {
                        filaCampesino--;
                    }

                    break;
                case "A":
                case "a":
                    if (casillaValida(mundo[filaCampesino][columnaCampesino - 1], 'c')) {
                        columnaCampesino--;
                    }

                    break;
                case "S":
                case "s":
                    if (casillaValida(mundo[filaCampesino + 1][columnaCampesino], 'c')) {
                        filaCampesino++;
                    }
                    break;
                case "D":
                case "d":
                    if (casillaValida(mundo[filaCampesino][columnaCampesino + 1], 'c')) {
                        columnaCampesino++;
                    }
                    break;
            }
            for (int g = 0; g < gallinas.length; g++) {
                int filaGallina = gallinas[g][0];
                int colGallina = gallinas[g][1];
                if (filaGallina == filaCampesino && colGallina == columnaCampesino) {
                    // Captura de la gallina enviandola a la casilla -1,-1
                    gallinasCapturadas++;
                    gallinas[g][0] = -1;
                    gallinas[g][1] = -1;
                } else if (gallinas[g][0] != -1) {
                    // Mover las gallinas no capturadas
                    int movGallina = (int) (Math.random() * 5);

                    int[] campesino = { filaCampesino, columnaCampesino };
                    int[] casillaObjetivo = { filaGallina, colGallina };
                    int[] entradaTobogan = new int[2];
                    int[] salidaTobogan = new int[2];

                    switch (movGallina) {
                        case 1: // Se mueve a la derecha
                            casillaObjetivo[1]++;
                            if (casillaValida(mundo[filaGallina][colGallina + 1], 'g') &&
                                    casillaLibre(casillaObjetivo, gallinas, campesino)) {
                                gallinas[g][1]++;
                            }
                            break;
                        case 2: // Se mueve a la izquierda
                            casillaObjetivo[1]--;
                            if (casillaValida(mundo[filaGallina][colGallina - 1], 'g') &&
                                    casillaLibre(casillaObjetivo, gallinas, campesino)) {
                                if (mundo[filaGallina][colGallina - 1] == 4) {
                                    entradaTobogan[0] = filaGallina; entradaTobogan[1] = colGallina - 1;
                                    salidaTobogan = usarTobogan(entradaTobogan);
                                    if (casillaLibre(salidaTobogan, gallinas, campesino)){
                                        gallinas[g][0] = salidaTobogan[0];
                                        gallinas[g][1] = salidaTobogan[1];
                                    }
                                } else {
                                    gallinas[g][1]--;
                                }
                            }
                            break;

                        case 3: // Se mueve abajo
                            casillaObjetivo[0]++;
                            if (casillaValida(mundo[filaGallina + 1][colGallina], 'g') &&
                                    casillaLibre(casillaObjetivo, gallinas, campesino)) {
                                gallinas[g][0]++;
                            }
                            break;
                        case 4: // Se mueve arriba
                            casillaObjetivo[0]--;
                            if (casillaValida(mundo[filaGallina - 1][colGallina], 'g') &&
                                    casillaLibre(casillaObjetivo, gallinas, campesino)) {

                                gallinas[g][0]--;
                            }
                            break;
                    }

                }
            }

        } while (!control.equalsIgnoreCase("Q") && gallinasCapturadas < 5);
        limpiarPantalla();
        System.out.println("HAS GANADO!!!");

        System.out.println("Numero de turnos jugados: " + turno);

        sc.close();
    }

    static int[] usarTobogan(int[] entradaTobogan) {
        int[] entrada1 ={3,3};
        int[] entrada2 ={11,20};
        if(entradaTobogan[0] == entrada2[0]){
            return entrada1;
        } else {
            return entrada2;
        }
    }

    static boolean casillaLibre(int[] casillaObjetivo, int[][] posGallinas, int[] posCampesino) {
        for (int g = 0; g < posGallinas.length; g++) {
            if (casillaObjetivo[0] == posGallinas[g][0] && casillaObjetivo[1] == posGallinas[g][1]) {
                return false;
            }
        }
        if (casillaObjetivo[0] == posCampesino[0] && casillaObjetivo[1] == posCampesino[1]) {
            return false;
        }
        return true;
    }

    static boolean casillaValida(int valorCasilla, char personaje) {
        if (personaje == 'c' && (valorCasilla == 0 || valorCasilla == 4)) {
            return true;
        }
        if (personaje == 'g' && (valorCasilla == 0 || valorCasilla == 3 || valorCasilla == 4)) {
            return true;
        }

        return false;
    }

    static void limpiarPantalla() {
        System.out.println("\033[H\033[2J");
        System.out.flush();
    }
}