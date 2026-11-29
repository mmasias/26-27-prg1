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
        boolean isPlaying = true;
        int position[] = {INITIAL_ROW, INITIAL_COLUMN};
        final int ROW = 0;
        final int COLUMN = 1;
        final int W = 0;
        final int A = 1;
        final int S = 2;
        final int D = 3;

        int moveCounts[] = new int[4]; // 0: W, 1: A, 2: S, 3: D
        do {

        System.out.println("Type a letter to move (W/A/S/D) or Q to quit:");
        String input = sc.nextLine();


        boolean hasMoved = true;
        if (input.equalsIgnoreCase("w")) {
            position[ROW]--;
            moveCounts[W]++;
        } else if (input.equalsIgnoreCase("a")) {
            position[COLUMN]--;
            moveCounts[A]++;
        } else if (input.equalsIgnoreCase("s")) {
            position[ROW]++;
            moveCounts[S]++;
        } else if (input.equalsIgnoreCase("d")) {
            position[COLUMN]++;
            moveCounts[D]++;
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
            System.out.println("Current position: (" + position[ROW] + ", " + position[COLUMN] + ")");
            System.out.println("Remaining energy: " + energy);
            System.out.println("Minerals collected: " + minerals);
        } 
        System.out.println("--------------------------------------------------");
        } while (isPlaying && energy > 0); 
        String[] directions = {"W", "A", "S", "D"};
        for(int i = 0; i < moveCounts.length; i++) {
            System.out.println("Total moves in direction " + directions[i] + ": " + moveCounts[i]);

        }
    
    }
}
