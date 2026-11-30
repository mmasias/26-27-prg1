import java.util.Scanner;

public class Explorador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int INITIAL_ENERGY = 15;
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
        final int MATERIAL_ENERGY_GAIN = 2;
        final int VIEWPORT_SIZE = 2;
        int[][] map = new int[MAP_ROWS][MAP_COLUMNS];
        boolean won = false;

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
            }
            System.out.println();
        }
        map[INITIAL_ROW][INITIAL_COLUMN] = EMPTY_CELL;

        int energy = INITIAL_ENERGY;
        int minerals = 0;
        boolean isPlaying = true;
        int position[] = { INITIAL_ROW, INITIAL_COLUMN };

        int moveCounts[] = new int[4]; // 0: W, 1: A, 2: S, 3: D
        do {
            INITIAL_POSITION[ROW] = position[ROW];
            INITIAL_POSITION[COLUMN] = position[COLUMN];
            printMap(map, CELL_TYPES, position, VIEWPORT_SIZE);
            System.out.println("Type a letter to move (W/A/S/D) or Q to quit:");
            String input = sc.nextLine();

            int targetRow = position[ROW];
            int targetColumn = position[COLUMN];
            int direction = -1;

            boolean hasMoved = true;
            if (input.equalsIgnoreCase("w")) {
                targetRow--;
                direction = W;
            } else if (input.equalsIgnoreCase("a")) {
                targetColumn--;
                direction = A;
            } else if (input.equalsIgnoreCase("s")) {
                targetRow++;
                direction = S;
            } else if (input.equalsIgnoreCase("d")) {
                targetColumn++;
                direction = D;
            } else if (input.equalsIgnoreCase("q")) {
                hasMoved = false;
                isPlaying = false;
                energy = 1;
                System.out.println("Quitting the game. Thanks for playing!");
            } else {
                System.out.println("Invalid option. Please enter W, A, S, D or Q.");
                hasMoved = false;
            }

            if (isValidMove(map, targetRow, targetColumn, WALL_CELL)) {
                if (direction != -1) {
                    moveCounts[direction]++;
                }
                position[ROW] = targetRow;
                position[COLUMN] = targetColumn;
                energy -= ENERGY_LOSS_PER_MOVE;
                if (hasMoved && map[targetRow][targetColumn] == MINERAL_CELL) {
                    energy += MATERIAL_ENERGY_GAIN;
                    minerals++;
                    map[targetRow][targetColumn] = EMPTY_CELL;
                    System.out.println("---Collected a mineral!---");
                    System.out.println();
                    if (countRemainingminerals(map, MINERAL_CELL) == 0) {
                        System.out.println();
                        System.out.println("---All minerals collected!---");
                        System.out.println("Congratulations! You have collected all the minerals.");
                        System.out.println();
                        won = true;
                        isPlaying = false;
                    }
                }

                System.out.println("Current position: (" + position[ROW] + ", " + position[COLUMN] + ")");
                System.out.println("Remaining energy: " + energy);
                System.out.println("Minerals collected: " + minerals);
                countRemainingminerals(map, MINERAL_CELL);

                if (countRemainingminerals(map, MINERAL_CELL) > 0)
                    System.out.println("Nearest mineral distance: " + getNearestMineral(map, position, targetRow, targetColumn, MINERAL_CELL));
            } else {
                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                System.out.println("Invalid move. You hit a wall.");
                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            }
        } while (isPlaying && energy > 0);
        System.out.println("Final score: " + scoreCalculator(minerals, energy, won));

        String[] directions = { "W", "A", "S", "D" };
        for (int i = 0; i < moveCounts.length; i++) {
            System.out.println("Total moves in direction " + directions[i] + ": " + moveCounts[i]);
        }
        sc.close();

    }

    public static void printMap(int[][] map, String[] CELL_TYPES, int[] position, int VIEWPORT_SIZE) {

        for (int row = 0; row < map.length; row++) {
            for (int column = 0; column < map[row].length; column++) {
                if (row < 0 || row >= map.length || column < 0 || column >= map[row].length) {
                    System.out.print("xxx");
                } else if (row == position[0] && column == position[1]) {
                    System.out.print("_O_");
                } else if (Math.abs(row - position[0]) > VIEWPORT_SIZE
                        || Math.abs(column - position[1]) > VIEWPORT_SIZE) {
                    System.out.print(" ? ");
                } else {
                    System.out.print(CELL_TYPES[map[row][column]]);
                }
                continue;

            }
            System.out.println();
        }
    }

    public static int countRemainingminerals(int[][] map, int MATERIAL_CELL) {
        int count = 0;
        for (int row = 0; row < map.length; row++) {
            for (int column = 0; column < map[row].length; column++) {
                if (map[row][column] == MATERIAL_CELL) {
                    count++;
                }
            }
        }
        return count;
    }

    public static boolean isValidMove(int[][] map, int targetRow, int targetColumn, int WALL_CELL) {
        return targetRow >= 0 && targetRow < map.length &&
                targetColumn >= 0 && targetColumn < map[targetRow].length &&
                map[targetRow][targetColumn] != WALL_CELL;
    }

    public static int getNearestMineral(int[][] map, int[] position, int targetRow, int targetColumn,
            int MINERAL_CELL) {
        final int ROW = 0;
        final int COLUMN = 1;
        int minDistance = Integer.MAX_VALUE;
        for (int row = 0; row < map.length; row++) {
            for (int column = 0; column < map[row].length; column++) {
                if (map[row][column] == MINERAL_CELL) {
                    int distance = Math.abs(row - position[ROW]) + Math.abs(column - position[COLUMN]);
                    if (distance < minDistance) {
                        minDistance = distance;
                    }
                }
            }
        }
        return minDistance;
    }

    public static int scoreCalculator(int minerals, int energy, boolean won) {
        int normalScore = minerals * 100 + energy * 10;
        if (won) {
            normalScore += 500;
        }
        return normalScore;
    }
}