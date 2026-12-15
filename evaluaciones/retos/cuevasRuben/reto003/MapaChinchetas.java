package evaluaciones.retos.cuevasRuben.reto003;
import java.util.Scanner;
public class MapaChinchetas {
    public static void main(String[] args) {
        int[][] mundo = new int[40][80];
        int[] chF = new int[5];
        int[] chC = new int[5];
        int numCh = 0, sig = 0;
        int f = 20, c = 40;

        for (int i = 0; i < 40; i++) {
            for (int j = 0; j < 80; j++) {
                mundo[i][j] = (i + j) % 6;
            }
        }

        char[] sim = {'.', '~', '#', '^', 'H', '='};
        Scanner sc = new Scanner(System.in);
        char tecla = ' ';

        while (tecla != 'q') {
            int f1 = f - 5, f2 = f + 5, c1 = c - 5, c2 = c + 5;
            System.out.println();

            for (int i = f1; i <= f2; i++) {
                for (int j = c1; j <= c2; j++) {
                    boolean hayCh = false;
                    for (int k = 0; k < numCh; k++) {
                        if (chF[k] == i && chC[k] == j) hayCh = true;
                    }
                    if (i == f && j == c) System.out.print("@ ");
                    else if (hayCh) System.out.print("* ");
                    else System.out.print(sim[mundo[i][j]] + " ");
                }
                System.out.println();
            }

            int fuera = 0;
            for (int k = 0; k < numCh; k++) {
                if (chF[k] < f1 || chF[k] > f2 || chC[k] < c1 || chC[k] > c2) fuera++;
            }
            System.out.println("Pos (" + f + ", " + c + ") | Chinchetas: " + numCh + "/5 | Fuera: " + fuera);

            System.out.print("Tecla: ");
            String s = sc.nextLine().trim().toLowerCase();
            if (s.length() > 0) {
                tecla = s.charAt(0);
                if (tecla == 'w' && f > 5) f--;
                else if (tecla == 's' && f < 34) f++;
                else if (tecla == 'a' && c > 5) c--;
                else if (tecla == 'd' && c < 74) c++;
                else if (tecla == 'p') {
                    int pos = -1;
                    for (int k = 0; k < numCh; k++) {
                        if (chF[k] == f && chC[k] == c) pos = k;
                    }
                    if (pos != -1) {
                        for (int k = pos; k < numCh - 1; k++) {
                            chF[k] = chF[k + 1];
                            chC[k] = chC[k + 1];
                        }
                        numCh--;
                        if (numCh == 0) sig = 0;
                        else sig %= numCh;
                    } else if (numCh < 5) {
                        chF[numCh] = f;
                        chC[numCh] = c;
                        numCh++;
                    }
                } else if (tecla == 'n' && numCh > 0) {
                    sig %= numCh;
                    f = chF[sig];
                    c = chC[sig];
                    sig = (sig + 1) % numCh;
                }
            }
        }
        sc.close();
    }
}
