public class constructor {

    public static void main(String[] args) {

        int[][] mundo = new int[15][30];

        String[] materiales = {"suelo", "pared", "agua", "arbol"};
        String[] dibujos = {" . ", "[#]", "~~~", "^Y^"};

        int fila = 7;
        int columna = 15;
        int material = 1;

        for (int i = 0; i < 15; i++) {

            for (int j = 0; j < 30; j++) {

                if (i == fila && j == columna) {
                    System.out.print("<O>");
                } else {
                    System.out.print(dibujos[mundo[i][j]]);
                }
            }

            System.out.println();
        }
    }
}
