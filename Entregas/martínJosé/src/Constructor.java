import java.util.Scanner;

public class Constructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        int[] contadormaterial= {0, 0, 0, 0};
        int filas = 15;
        int columnas = 30;
        int[] contadormaterial = { filas * columnas, 0, 0, 0 };

        int filaCursor = 7;
        int columnaCursor = 15;
        boolean EstaModificando = true;
        int[][] mundo = new int[filas][columnas];
        do{
            DibujarMundo(filaCursor, columnaCursor, mosaicos, materiales, mundo, filas, columnas);
            MoverCursor(filaCursor,columnaCursor,filas,columnas);
            PedirMaterial(mundo, contadormaterial, filaCursor, columnaCursor);
        }while(EstaModificando);
        DibujarMundo(filaCursor, columnaCursor, mosaicos, materiales, mundo, filas, columnas);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    static void MoverCursor(int filaCursor, int columnaCursor, int filas, int columnas){
        Scanner sc = new Scanner(System.in);
        boolean MoverCursor = true;
        do{
            System.out.println("Donde quieres mover el cursor : WASD - Para cambiar de material: E - Para dibujar el mundo: Q");
            String MovimientoCursor = sc.nextLine();
            if (MovimientoCursor.equalsIgnoreCase("w") && filaCursor + 1 < filas){
                filaCursor++;
            }else if(MovimientoCursor.equalsIgnoreCase("a") && columnaCursor - 1 < filas){
                columnaCursor--;
            }else if(MovimientoCursor.equalsIgnoreCase("s") && filaCursor - 1 < filas){
                filaCursor--;
            }else if(MovimientoCursor.equalsIgnoreCase("d") && columnaCursor + 1 < filas){
                columnaCursor++;
            }else if(MovimientoCursor.equalsIgnoreCase("e")){
                MoverCursor = false;
            }
        }while(MoverCursor);
    }
    static void PedirMaterial(int[][] mundo, int[] contadormaterial, int filaCursor, int columnaCursor){
        Scanner sc = new Scanner(System.in);
        int MaterialElegido = sc.nextInt();
        System.out.println("Por que material quieres modificarlo 1. Suelo 2. Pared 3. Agua 4. Árbol");
        if (MaterialElegido <= 4 && MaterialElegido >= 1 && mundo[filaCursor][columnaCursor] == MaterialElegido){
            contadormaterial[MaterialElegido]++;
            mundo[filaCursor][columnaCursor] = MaterialElegido;
        }else if (mundo[filaCursor][columnaCursor] == MaterialElegido){
            System.out.println("Material ya elegido en esta casilla");
        }else{
            System.out.println("opcion no valida");
        }
    }
    static void DibujarMundo(int filacursor, int columnaCursor, String[] mosaicos, String[] materiales, int[][] mundo, int filas, int columnas){
        for(int i = 0; i < filas; i++){
            for(int j = 0; i < columnas; j++){
                System.out.print(mosaicos[mundo[i][j]]);
            }
            System.out.println();
        }
        System.out.print("Suelos: " + materiales[1] + " Paredes: " + materiales[2] + " Aguas: " + materiales[3] + " Arboles: " + materiales[4]);
    
    }
}