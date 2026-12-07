
import java.util.Scanner;

public class MundoAbierto {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Array bidimensional que representa el mundo
        char[][] mundo = {
            {'M','M','M','M','M','M','M','M','M','M'},
            {'M','.','.','B','.','.','.','.','P','M'},
            {'M','.','B','B','B','.','.','.','.','M'},
            {'M','.','.','.','.','~','~','.','.','M'},
            {'M','.','.','.','.','~','~','.','.','M'},
            {'M','.','.','.','.','.','.','T','.','M'},
            {'M','.','.','B','B','B','.','.','.','M'},
            {'M','M','M','M','M','M','M','M','M','M'}
        };

        // Posicion inicial del jugador
        int fila = 4;
        int columna = 2;

        int monedas = 0;
        boolean jugando = true;

        System.out.println("Bienvenido al reino de Hyrule");

        while (jugando) {

            // Mostrar el mapa
            for (int i = 0; i < mundo.length; i++) {
                for (int j = 0; j < mundo[i].length; j++) {

                    if (i == fila && j == columna) {
                        System.out.print("J ");
                    } else {
                        System.out.print(mundo[i][j] + " ");
                    }
                }
                System.out.println();
            }

            System.out.println("Monedas: " + monedas);
            System.out.println("W A S D para moverte. Q para salir.");

            String movimiento = teclado.nextLine().toLowerCase();

            int nuevaFila = fila;
            int nuevaColumna = columna;

            // Movimiento del jugador
            switch (movimiento) {
                case "w":
                    nuevaFila--;
                    break;
                case "s":
                    nuevaFila++;
                    break;
                case "a":
                    nuevaColumna--;
                    break;
                case "d":
                    nuevaColumna++;
                    break;
                case "q":
                    jugando = false;
                    continue;
                default:
                    System.out.println("Movimiento incorrecto.");
                    continue;
            }

            // Comprobar los limites del mapa
            if (nuevaFila < 0 || nuevaFila >= mundo.length ||
                nuevaColumna < 0 ||
                nuevaColumna >= mundo[nuevaFila].length) {
                continue;
            }

            char terreno = mundo[nuevaFila][nuevaColumna];

            // Obstaculos
            if (terreno == 'M' || terreno == '~') {
                System.out.println("No puedes pasar por aqui.");
            } else {

                fila = nuevaFila;
                columna = nuevaColumna;

                if (terreno == 'B') {
                    System.out.println("Has entrado en un bosque.");
                }

                if (terreno == 'P') {
                    System.out.println("Bienvenido al pueblo.");
                }

                if (terreno == 'T') {
                    monedas += 50;
                    mundo[fila][columna] = '.';
                    System.out.println("Has encontrado 50 monedas!");
                }
            }
        }

        System.out.println("Fin de la aventura.");
        teclado.close();
    }
}
