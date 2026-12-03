import java.util.Scanner;

public class RetoParcial2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int[][] mundo = new int[filas][columnas];
        for(int i = 0; i<filas ;i++){
            for(int j = 0; j<columnas ; j++){
                mundo[i][j]= 0;
            }
        }
        for(int i=0; i<filas; i++){
            for(int j=0; j<columnas; j++){
                if (i == filaCursor && j==columnaCursor){
                    System.out.print("<0>");
                }else{
                System.out.print(mosaicos[mundo[i][j]]);
                }
            }
        }
        int MaterialElegido = 1;
        System.out.println("El material elegido es: "+ materiales[MaterialElegido]);

        boolean salir = false;
        while(!salir) {
            limpiarPantalla();
            for(int i=0; i<filas; i++){
                for(int j=0; j<columnas; j++){
                    if (i == filaCursor && j==columnaCursor){
                        System.out.print("<0>");
                    }else{
                    System.out.print(mosaicos[mundo[i][j]]);
                    }
                }
            }
        }
        System.out.println("Introduce una tecla: ");
        String tecla = scanner.nextLine().toUpperCase();
        switch (tecla) {
            case "W":
                if (filaCursor > 0) filaCursor--;
                break;
    
            case "A":
                if (columnaCursor > 0) columnaCursor--;
                break;
    
            case "S":
                if (filaCursor < filas - 1) filaCursor++;
                break;
    
            case "D":
                if (columnaCursor < columnas - 1) columnaCursor++;
                break;
        }



    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}