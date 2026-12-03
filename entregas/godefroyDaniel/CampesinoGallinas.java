package entregas.godefroyDaniel;

import java.util.Scanner;

public class CampesinoGallinas {

    // ===================== ESQUELETO (dado) =====================

    static int[][] mundo = {
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
        {1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1},
        {1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1},
        {1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1},
        {1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1},
        {1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1},
        {1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1},
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };

    static String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};

    static int[] campesino = {7, 11};

    static int[][] gallinas = {
        {1, 19},
        {3, 4},
        {9, 15},
        {10, 2},
        {12, 15}
    };

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // ===================== SOLUCIÓN =====================

    static final int HIERBA = 0, VALLA = 1, ARBOL = 2, AGUA = 3, TOBOGAN = 4;

    // Desplazamientos: arriba, abajo, izquierda, derecha, quieto
    static final int[] DF = {-1, 1, 0, 0, 0};
    static final int[] DC = {0, 0, -1, 1, 0};

    static boolean[] capturada = new boolean[gallinas.length];
    static int capturadas = 0;
    static int turno = 0;
    static int[][] bocas = new int[2][2];

    public static void main(String[] args) {
        localizarBocas();
        Scanner sc = new Scanner(System.in);
        boolean abandonada = false;

        while (capturadas < gallinas.length) {
            dibujar();
            System.out.print("WASD (Q para salir) > ");
            if (!sc.hasNextLine()) { abandonada = true; break; }
            String linea = sc.nextLine().trim().toUpperCase();
            char tecla = linea.isEmpty() ? ' ' : linea.charAt(0);

            if (tecla == 'Q') { abandonada = true; break; }

            moverCampesino(tecla);
            comprobarCaptura();
            moverGallinas();
            turno++;
        }

        dibujar();
        if (abandonada) {
            System.out.println("Partida abandonada.");
        } else {
            System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
        }
    }

    // Busca en la matriz las dos casillas con valor 4.
    static void localizarBocas() {
        int n = 0;
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (mundo[f][c] == TOBOGAN && n < 2) {
                    bocas[n][0] = f;
                    bocas[n][1] = c;
                    n++;
                }
            }
        }
    }

    static void dibujar() {
        limpiarPantalla();
        StringBuilder sb = new StringBuilder();
        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {
                if (f == campesino[0] && c == campesino[1]) {
                    sb.append("_O_");
                } else if (gallinaEn(f, c) != -1) {
                    sb.append(" G ");
                } else {
                    sb.append(mosaicos[mundo[f][c]]);
                }
            }
            sb.append('\n');
        }
        sb.append("Turno ").append(turno)
          .append(" | Gallinas capturadas: ").append(capturadas)
          .append('/').append(gallinas.length).append('\n');
        System.out.print(sb);
    }

    // Índice de la gallina libre en (f, c), o -1 si no hay ninguna.
    static int gallinaEn(int f, int c) {
        for (int i = 0; i < gallinas.length; i++) {
            if (!capturada[i] && gallinas[i][0] == f && gallinas[i][1] == c) {
                return i;
            }
        }
        return -1;
    }

    static boolean campesinoPuedePisar(int terreno) {
        return terreno == HIERBA || terreno == TOBOGAN;
    }

    static boolean gallinaPuedePisar(int terreno) {
        return terreno == HIERBA || terreno == AGUA || terreno == TOBOGAN;
    }

    static boolean ocupada(int f, int c) {
        return (campesino[0] == f && campesino[1] == c) || gallinaEn(f, c) != -1;
    }

    static void moverCampesino(char tecla) {
        int df = 0, dc = 0;
        switch (tecla) {
            case 'W': df = -1; break;
            case 'S': df = 1;  break;
            case 'A': dc = -1; break;
            case 'D': dc = 1;  break;
            default: return; // cualquier otra tecla: no se mueve
        }
        int nf = campesino[0] + df;
        int nc = campesino[1] + dc;
        if (campesinoPuedePisar(mundo[nf][nc])) {
            campesino[0] = nf;
            campesino[1] = nc;
        }
    }

    static void comprobarCaptura() {
        int g = gallinaEn(campesino[0], campesino[1]);
        if (g != -1) {
            capturada[g] = true;
            capturadas++;
        }
    }

    static void moverGallinas() {
        for (int i = 0; i < gallinas.length; i++) {
            if (capturada[i]) continue;

            int numero = (int) (Math.random() * 5);
            if (numero == 4) continue; // se queda quieta (no usa el tobogán)

            int nf = gallinas[i][0] + DF[numero];
            int nc = gallinas[i][1] + DC[numero];

            if (!gallinaPuedePisar(mundo[nf][nc]) || ocupada(nf, nc)) continue;

            gallinas[i][0] = nf;
            gallinas[i][1] = nc;

            if (mundo[nf][nc] == TOBOGAN) {
                int otra = (bocas[0][0] == nf && bocas[0][1] == nc) ? 1 : 0;
                int of = bocas[otra][0];
                int oc = bocas[otra][1];
                if (!ocupada(of, oc)) {
                    gallinas[i][0] = of;
                    gallinas[i][1] = oc;
                }
            }
        }
    }
}