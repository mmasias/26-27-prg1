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

        void agregarPregunta() {
        if (totalPreguntas == MAX_PREGUNTAS) {
            System.out.println("\nSe alcanzó el máximo de " + MAX_PREGUNTAS + " preguntas.");
            return;
        }

        System.out.println("\n--- Nueva pregunta ---");
        String enunciado = leerTexto("Enunciado: ");
        int cantidad = leerEntero("¿Cuántas opciones tendrá? (" + MIN_OPCIONES
                + "-" + MAX_OPCIONES + "): ", MIN_OPCIONES, MAX_OPCIONES);

        String[] opciones = new String[cantidad];
        for (int i = 0; i < cantidad; i++) {
            opciones[i] = leerTexto("Opción " + (i + 1) + ": ");
        }

        int correcta = leerEntero("¿Cuál es la opción correcta? (1-" + cantidad + "): ", 1, cantidad);

        preguntas[totalPreguntas] = new Pregunta(enunciado, opciones, correcta - 1);
        totalPreguntas++;
        System.out.println("Pregunta agregada.");
    }

    void verPreguntas() {
        if (totalPreguntas == 0) {
            System.out.println("\nNo hay preguntas todavía.");
            return;
        }
        System.out.println("\n--- Preguntas ---");
        for (int i = 0; i < totalPreguntas; i++) {
            System.out.print((i + 1) + ". ");
            preguntas[i].mostrar();
            System.out.println("   Correcta: " + preguntas[i].getTextoCorrecta());
        }
    }

        void eliminarPregunta() {
        if (totalPreguntas == 0) {
            System.out.println("\nNo hay preguntas para eliminar.");
            return;
        }
        verPreguntas();
        int n = leerEntero("Número de la pregunta a eliminar: ", 1, totalPreguntas);

        for (int i = n - 1; i < totalPreguntas - 1; i++) {
            preguntas[i] = preguntas[i + 1];
        }
        totalPreguntas--;
        preguntas[totalPreguntas] = null;
        System.out.println("Pregunta eliminada.");
    }

        void resolver() {
        if (totalPreguntas == 0) {
            System.out.println("\nPrimero debes agregar al menos una pregunta.");
            return;
        }

        System.out.println("\n=== CUESTIONARIO ===\n");
        int aciertos = 0;

        for (int i = 0; i < totalPreguntas; i++) {
            Pregunta p = preguntas[i];
            System.out.print((i + 1) + ". ");
            p.mostrar();

            int eleccion = leerEntero("Tu respuesta (1-" + p.getCantidadOpciones() + "): ",
                    1, p.getCantidadOpciones());

            if (p.esCorrecta(eleccion - 1)) {
                System.out.println("¡Correcto!\n");
                aciertos++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta era: "
                        + p.getTextoCorrecta() + "\n");
            }
        }

        System.out.println("=== RESULTADO ===");
        System.out.println("Aciertos: " + aciertos + " de " + totalPreguntas);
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