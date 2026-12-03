import java.util.Random;
import java.util.Scanner;

public class RetoParcial2 {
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

        boolean[] vivas = { true, true, true, true, true };

        int capturadas = 0;
        int turno = 0;

        Scanner teclado = new Scanner(System.in);
        String orden = "";

        do {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas, vivas);

            System.out.println("Turno: " + turno);
            System.out.println("Gallinas capturadas: " + capturadas);
            System.out.println("Controles: W (arriba), A (izquierda), S (abajo), D (derecha), Q (salir)");
            System.out.print("Movimiento: ");
            orden = teclado.nextLine().toUpperCase();

            if (orden..length() > 0 && !orden.equals("Q")) {

                char tecla = orden.charAt(0);

                int nf = filaCampesino;
                int nc = columnaCampesino;

                if (tecla == 'W') {
                    nf--;
                } else if (tecla == 'S') {
                    nf++;
                } else if (tecla == 'A') {
                    nc--;
                } else if (tecla == 'D') {
                    nc++;
                }

               if (terreno == 0 || terreno == 4) {
                    if (terreno == 4) {
                        int[] salida = buscarOtraBoca(mundo, nf, nc);
                        nf = salida[0];
                        nc = salida[1];
                    }
                    filaCampesino = nf;
                    columnaCampesino = nc;

                    capturadas = capturarGallinas(filaCampesino, columnaCampesino, gallinas, vivas, capturadas);


                    moverGallinas(mundo, gallinas, vivas, filaCampesino, columnaCampesino);

                    turno++;

                }

            
                   
        


    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
