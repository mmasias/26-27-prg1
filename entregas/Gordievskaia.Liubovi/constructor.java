import java.util.Scanner;

public class Constructor {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "ground", "wall", "water", "tree" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int[][] world = new int[filas][columnas];
        int material = 1;

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            limpiarPantalla();

            int[] counts = new int[materiales.length];

            for (int r = 0; r < filas; r++) {
                for (int c = 0; c < columnas; c++) {
                    int cellValue = world[r][c];
                    counts[cellValue]++;

                    if (r == filaCursor && c == columnaCursor) {
                        System.out.print("<O>");
                    } else {
                        System.out.print(mosaicos[cellValue]);
                    }
                }
                System.out.println();
            }

            System.out.println("Material: " + materiales[material]);
            System.out.println("ground: " + counts[0] + " | wall: " + counts[1] 
                             + " | water: " + counts[2] + " | tree: " + counts[3]);

            System.out.print("WASD move · 0-3 material · E place · Q quit > ");
            String input = sc.nextLine();

            if (input.isEmpty()) {
                continue;
            }

            char key = Character.toUpperCase(input.charAt(0));

            switch (key) {
                case 'W':
                    if (filaCursor > 0) filaCursor--;
                    break;
                case 'A':
                    if (columnaCursor > 0) columnaCursor--;
                    break;
                case 'S':
                    if (filaCursor < filas - 1) filaCursor++;
                    break;
                case 'D':
                    if (columnaCursor < columnas - 1) columnaCursor++;
                    break;
                case '0':
                case '1':
                case '2':
                case '3':
                    material = key - '0';
                    break;
                case 'E':
                    world[filaCursor][columnaCursor] = material;
                    break;
                case 'Q':
                    exit = true;
                    break;
                default:
                    break;
            }
        }

        System.out.println("int[][] world = {");
        for (int r = 0; r < filas; r++) {
            System.out.print("        { ");
            for (int c = 0; c < columnas; c++) {
                System.out.print(world[r][c]);
                if (c < columnas - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print(" }");
            if (r < filas - 1) {
                System.out.print(",");
            }
            System.out.println();
        }
        System.out.println("};");

        sc.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}