import java.util.Scanner;
    class IntentoMundo {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int[][] mundo = {
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
                    {0,0,0,0,0,0,0,0,0,0,0,2,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,2,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,2,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,2,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,2,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,2,0,0,0,0,0},
            };
            final String[] mosaicos = {" 0 ", " | ", " - ", " :) "};
            int[] posicion = {0 , 5}; 
            boolean EstaJugando = true;
            final int FILA = 0, COLUMNA = 1;
            do{
                for (int fila = 0; fila < mundo.length; fila++){
                    for (int columna = 0; columna < mundo[fila].length; columna++ ){
                        if(fila == posicion[FILA] && columna == posicion[COLUMNA]) {
                            System.out.print(mosaicos[3]);
                        }else{
                        System.out.print(mosaicos[mundo[fila][columna]]);
                        }
                        
                    }
                    System.out.println();
                }

                System.out.println("Donde quieres moverte: wasd (para salir: q)");
                String opcion = scanner.nextLine();
                if (opcion.equalsIgnoreCase("w") && posicion[FILA] > 0){
                    posicion[FILA]--;
                }else if (opcion.equalsIgnoreCase("a") && posicion[COLUMNA] > 0) {
                    posicion[COLUMNA]--;
                }else if (opcion.equalsIgnoreCase("s") && posicion[FILA] < mundo.length - 1) {
                    posicion[FILA]++;
                }else if (opcion.equalsIgnoreCase("d") && posicion[COLUMNA] < mundo[posicion[FILA]].length - 1) {
                    posicion[COLUMNA]++;
                }else if (opcion.equalsIgnoreCase("q")) {
                    EstaJugando = false;
                }
            }while (EstaJugando);
        }
    }