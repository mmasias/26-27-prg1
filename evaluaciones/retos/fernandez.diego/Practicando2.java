import java.util.Scanner;
public class Practicando2{
    public static void main (String [] args){
        Scanner scanner = new Scanner (System.in);
        int edad;
        do{
        System.out.print("Dime tu edad: ");
        edad = scanner.nextInt();
        }while(edad<0 || edad>110);
        
    }
}

    

