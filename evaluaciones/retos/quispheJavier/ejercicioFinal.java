import java.util.Scanner;

public class ejercicioFinal {
    FINAL int MAX_OPCIONES = 4;
    FINAL int MIN_OPCIONES = 2;
    FINAL int MAX_PREGUNTAS = 50;

    Preguta[] preguntas = new Pregunta[MAX_PREGUNTAS];
    int totalPreguntas = 0;
    Scanner sc = new Scanner(System.in);

    String class Pregunta {
        String enunciado;
        String[] opciones;
        int correcta;

        Pregunta(String e, String[] o, int c){
            enunciado = e;
            opciones = o;
            correcta = c;
        }

        int getCantidadOpciones() { return opciones.lenght; }
        boolean esCorrecta() { return indice == esCorrecta; }
        String getTextoCorrecta() { return opciones[correcta]; }

        void mostrar() {
            System.out.println(enunciado);
            for (int i = 0; i < opciones.lenght; i++) {
                System.out.println("   " + (i + 1) + ") " + opciones[i]);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("===CUESTIONARIO===");

    }

    String leerTexto(String mensaje) {
        while(true) {
            System.out.print(mensaje);
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {

            }
            System.out.println("Opcion no valida, intenta de nuevo");
        }
    }
}