package evaluaciones.retos.cuevasRuben.reto003;
import java.util.Scanner;
class ConstructorMundo{
    public static void main(String[] args) {
        int[][] mundo = new int[15][30];
        int f = 7, c = 15;
        int mat = 0;

        String[] nombres = {"suelo", "pared", "agua", "arbol"};
        String[] mosaicos = {" . ", " # ", " ~ ", " ^ "};

        Scanner sc = new Scanner(System.in);
        char tecla = ' ';

        while (tecla != 'q') {
            int[] cont = new int[4];
            System.out.println();

            for (int i = 0; i < 15; i++) {
                for (int j = 0; j < 30; j++) {
                    cont[mundo[i][j]]++;
                    if (i == f && j == c) {
                        System.out.print("<O>");
                    } else {
                        System.out.print(mosaicos[mundo[i][j]]);
                    }
                }
                System.out.println();
            }

            System.out.println("Material: " + nombres[mat]);
            System.out.println("suelo: " + cont[0] + " | pared: " + cont[1] +
                               " | agua: " + cont[2] + " | arbol: " + cont[3]);
            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");

            String s = sc.nextLine().trim().toLowerCase();
            if (s.length() > 0) {
                tecla = s.charAt(0);
                if (tecla == 'w' && f > 0) f--;
                else if (tecla == 's' && f < 14) f++;
                else if (tecla == 'a' && c > 0) c--;
                else if (tecla == 'd' && c < 29) c++;
                else if (tecla >= '0' && tecla <= '3') mat = tecla - '0';
                else if (tecla == 'e') mundo[f][c] = mat;
            }
        }

        System.out.println("\nint[][] mundo = {");
        for (int i = 0; i < 15; i++) {
            System.out.print(" { ");
            for (int j = 0; j < 30; j++) {
                System.out.print(mundo[i][j]);
                if (j < 29) System.out.print(", ");
            }
            if (i < 14) System.out.println(" },");
            else System.out.println(" }");
        }
        System.out.println("};");

        sc.close();
    }
}

        

