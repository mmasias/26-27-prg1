import java.util.Scanner;

public class constructor {
    public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

String[] mosaicos = { " .", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        
        int[][] mapa = new int[filas][columnas];

        boolean jugando = true;
        while (jugando) {
            limpiarPantalla();

            
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    if (i == filaCursor && j == columnaCursor) {
                        
                        System.out.print("<0>"); 
                    } else {
                        int tipoMosaico = mapa[i][j];
                        System.out.print(mosaicos[tipoMosaico]);
                    }
                }
                System.out.println(); 
            }

            int indiceActual = mapa[filaCursor][columnaCursor];
            System.out.println("\nPosición: [" + filaCursor + ", " + columnaCursor + "] | Material actual: " + materiales[indiceActual] + " (" + mosaicos[indiceActual] + ")");
            System.out.println("Controles: [W/A/S/D] Mover | [E] Cambiar mosaico | [Q] Salir");
            System.out.print("Acción: ");

            String entrada = scanner.nextLine().toUpperCase();

            if (entrada.isEmpty()) continue;
            char tecla = entrada.charAt(0);

            if (tecla == 'W') {
                if (filaCursor > 0) filaCursor--;
            } else if (tecla == 'S') {
                if (filaCursor < filas - 1) filaCursor++;
            } else if (tecla == 'A') {
                if (columnaCursor > 0) columnaCursor--;
            } else if (tecla == 'D') {
                if (columnaCursor < columnas - 1) columnaCursor++;
            } else if (tecla == 'E') {
                mapa[filaCursor][columnaCursor] = (mapa[filaCursor][columnaCursor] + 1) % mosaicos.length;
            } else if (tecla == 'Q') {
                jugando = false;
            }

            
            

            
            

    
        
            
        }

        scanner.close();
        System.out.println("Programa finalizado.");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}