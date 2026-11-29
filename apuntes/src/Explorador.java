import java.util.Scanner;

public class Explorador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int INITIAL_ENERGY = 10;
        final int ENERGY_LOSS_PER_MOVE = 1;
        final int INITIAL_ROW = 5;
        final int INITIAL_COLUMN = 5;
        final int ROW = 0;
        final int COLUMN = 1;
        final int W = 0;
        final int A = 1;
        final int S = 2;
        final int D = 3;
        final int MAP_ROWS = 12;
        final int MAP_COLUMNS = 12;
        final int EMPTY_CELL = 0;
        final int WALL_CELL = 1;
        final int MINERAL_CELL = 2;
        final int CHANCE_OF_EMPTY_CELL = 70;
        final int CHANCE_OF_WALL_CELL = 20;
        final String[] CELL_TYPES = { " ' ", " X ", " / " };
        final int[] INITIAL_POSITION = { INITIAL_ROW, INITIAL_COLUMN };
        int[][] map = new int[MAP_ROWS][MAP_COLUMNS];

        map[INITIAL_ROW][INITIAL_COLUMN] = EMPTY_CELL;

        for (int row = 0; row < map.length; row++) {
            for (int column = 0; column < map[row].length; column++) {
                int cellAllocationChance = (int) (Math.random() * 100);
                if (cellAllocationChance < CHANCE_OF_EMPTY_CELL) {
                    map[row][column] = EMPTY_CELL;
                } else if (cellAllocationChance < CHANCE_OF_WALL_CELL + CHANCE_OF_EMPTY_CELL) {
                    map[row][column] = WALL_CELL;
                } else {
                    map[row][column] = MINERAL_CELL;
                }
                System.out.print(CELL_TYPES[map[row][column]]);
            }
            System.out.println();
        }
        int energy = INITIAL_ENERGY;
        int minerals = 0;
        boolean isPlaying = true;
        int position[] = { INITIAL_ROW, INITIAL_COLUMN };


        int moveCounts[] = new int[4]; // 0: W, 1: A, 2: S, 3: D
        do {
            INITIAL_POSITION[ROW] = position[ROW];
            INITIAL_POSITION[COLUMN] = position[COLUMN];
            printMap(map, CELL_TYPES, position);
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
        String[] directions = { "W", "A", "S", "D" };
        for (int i = 0; i < moveCounts.length; i++) {
            System.out.println("Total moves in direction " + directions[i] + ": " + moveCounts[i]);

        }

    }

    public static void printMap(int[][] map, String[] CELL_TYPES, int[] position) {

        for (int row = 0; row < map.length; row++) {
            for (int column = 0; column < map[row].length; column++) {
                if (row == position[0] && column == position[1]) {
                    System.out.print("_O_");
                } else {
                    System.out.print(CELL_TYPES[map[row][column]]);
                }
            }
            System.out.println();
        }
    }
}

