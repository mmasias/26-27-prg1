public class Arrra01 {
    public static void main(String[] args) {
        int[] matriz = new int[5];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < matriz.length; i++) {
            System.out.println("Introduzca el numero " + (i + 1));
            matriz[i] = sc.nextInt();
        }

        // Mostrar el contenido del array
        for (int i = 0; i < matriz.length; i++) {
            System.out.println(matriz[i]);
            for (int j = 0; j < matriz.length; j++) {
                if (matriz[i] == matriz[j] && i != j) {
                    System.out.println("El numero " + matriz[i] + " se repite en la posicion " + j);
                }
            }
        }
    }
}