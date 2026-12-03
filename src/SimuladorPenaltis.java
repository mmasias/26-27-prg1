import java.util.Scanner;

public class SimuladorPenaltis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int goles = 0;
        int paradas = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.println("PENALTI " + i);

            // TODO 1:
            // Pedir dirección al jugador (1-3)
            int PosicionTiro = sc();

            // TODO 2:
            // Generar dirección aleatoria
            // del portero entre 1 y 3

            // TODO 3:
            // Comprobar si hay gol o parada

            // TODO 4:
            // Actualizar los contadores

            // TODO 5:
            // Mostrar el resultado usando
            // un operador ternario
        }

        // TODO 6:
        // Calcular la efectividad

        // TODO 7:
        // Mostrar el resumen final

        sc.close();
    }
}