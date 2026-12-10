import java.util.Scanner;

public class Ejercicioclase {
    public static void main(String[] args) {
        String[] documento  = {
            "Linea 0", "Linea 1", "Linea 3","Linea 4", "Linea 5", "Linea 6"
        };

        int LineaActiva = 2;
        for(int i=0;i<documento.length;i++){
            if(i == LineaActiva){
                System.out.print(i+":*|");
            }
            else{
                System.out.print(i+": |");
            }
            System.out.println(documento[i]);
        }
        
    }
}