import java.util.Scanner;
public class Practicando3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int dia=2;
        String mensaje;
        switch(dia){
            case 1:
                mensaje="Lunes";
            case 2:
                mensaje="Martes";
                break;
            default:
                mensaje="Otro dia";
        }
        System.out.println(mensaje);



        }
    }
    

