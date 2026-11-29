import java.util.Scanner;
public class Explorador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int INITIAL_ENERGY = 10;
        final int ENERGY_LOSS_PER_MOVE = 1;
        final int INITIAL_ROW = 5;
        final int INITIAL_COLUMN = 5;

        int energy = INITIAL_ENERGY;
        int minerals = 0;
        int row = INITIAL_ROW;
        int column = INITIAL_COLUMN;
        boolean isPlaying = true;

        do {
        System.out.println("Type a letter to move (W/A/S/D) or Q to quit:");
        String input = sc.nextLine();


        boolean hasMoved = true;
        if (input.equalsIgnoreCase("w")) {
            row--;
        } else if (input.equalsIgnoreCase("a")) {
            column--;
        } else if (input.equalsIgnoreCase("s")) {
            row++;
        } else if (input.equalsIgnoreCase("d")) {
            column++;
        } else if (input.equalsIgnoreCase("q")) {
            hasMoved = false;
            isPlaying = false;
            System.out.println("Quitting the game. Thanks for playing!");
        } else {
            System.out.println("Invalid option. Please enter W, A, S, D or Q.");
            hasMoved = false;
        }
        if (hasMoved) {
            energy -= ENERGY_LOSS_PER_MOVE;
            System.out.println("Current position: (" + row + ", " + column + ")");
            System.out.println("Remaining energy: " + energy);
            System.out.println("Minerals collected: " + minerals);
            } 
        } while (isPlaying && energy > 0); 
    
    }
}
