import java.util.Scanner;
public class EdadMetodo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int currentYear = 2025;

        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        
        for(int i = 0; i < 10; i++){
            System.out.println();;
        }

        int[] ages = new int[10];
        for(int i = 0; i < 10; i++){
            ages[i] = age + i;
            currentYear++;
            System.out.println("In " + currentYear + " you are " + ages[i] + " years old.");
        }
    }
}