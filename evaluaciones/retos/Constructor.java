
public class Constructor {
    public static void main(String[] args) {
        String[] mosaico = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "arbol"};

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int ColumnaCursor = 15;

        int[][]  mundo = new int[filas][columnas];
        int materialElegido = 1;
    }

    static void limpiarPantalla() {
        System.out.println("\033[H\033[2J");
        System.out.flush();
    }
}