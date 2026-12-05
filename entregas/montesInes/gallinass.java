package entregas.montesInes;

import java.util.Scanner;

public class gallinass {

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

        int[][] posicionGallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        int turno = 0;
        int capturadas = 0;

        Scanner sc = new Scanner(System.in);
        boolean[] gCapturadas = new boolean[5];
        int turnos = 0;
        int numGaCapturadas = 0;
        boolean partidaAbandonada = false;

        while (numGaCapturadas < posicionGallinas.length && !partidaAbandonada) {

            turno++;

            for (int fila = 0; fila < mundo.length; fila++) {

                for (int columna = 0; columna < mundo[fila].length; columna++) {

                    boolean hayGallina = false;

                    for (int i = 0; i < posicionGallinas.length; i++) {
                        if (!gCapturadas[i] && fila == posicionGallinas[i][0] && columna == posicionGallinas[i][1]) {

                            hayGallina = true;
                        }
                    }

                    if (fila == filaCampesino && columna == columnaCampesino) {

                        System.out.print("_O_");

                    } else if (hayGallina) {

                        System.out.print(" G ");

                    } else {
                        System.out.print(mosaicos[mundo[fila][columna]]);
                    }
                }
                System.out.println();
            }

            String respuesta;

            System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/" + posicionGallinas.length);

            System.out.println("Usa WASD para moverte, Q para salir");
            respuesta = sc.nextLine();
            int nuevaFilaCampesino = filaCampesino;
            int nuevaColumnaCampesino = columnaCampesino;

            if (respuesta.equalsIgnoreCase("w")) {
                nuevaFilaCampesino--;
            } else if (respuesta.equalsIgnoreCase("s")) {
                nuevaFilaCampesino++;
            } else if (respuesta.equalsIgnoreCase("d")) {
                nuevaColumnaCampesino++;
            } else if (respuesta.equalsIgnoreCase("a")) {
                nuevaColumnaCampesino--;

            } else if (respuesta.equalsIgnoreCase("q")) {
                partidaAbandonada = true;
            }

            if (mundo[nuevaFilaCampesino][nuevaColumnaCampesino] == 0
                    || mundo[nuevaFilaCampesino][nuevaColumnaCampesino] == 4) {
                filaCampesino = nuevaFilaCampesino;
                columnaCampesino = nuevaColumnaCampesino;
                
                for (int i = 0; i < posicionGallinas.length; i++) {
                    if (!gCapturadas[i] && posicionGallinas[i][0] == filaCampesino && posicionGallinas[i][1] == columnaCampesino) {
                        gCapturadas[i] = true; 
                        
                        capturadas++;
                    }
                }
            } else {

    

                boolean seguir = true;

                limpiarPantalla();

            }

        }

    }

    // Puedo hacer método para pintar el mundo

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
