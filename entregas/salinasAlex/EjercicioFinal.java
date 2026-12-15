package entregas.salinasAlex;

import java.util.Scanner;

public class EjercicioFinal {

    static final String[] PREGUNTAS = {
            "¿Qué animal dice \"miau\"?",
            "Si tienes 3 galletas y te comes una, ¿cuántas te quedan?",
            "¿De qué color es el cielo en un día sin nubes?",
            "¿Qué necesitas para abrir una puerta cerrada con llave?",
            "¿Cuántas patas tiene una araña?",
            "¿Qué te pones en los pies antes de salir a la calle?",
            "¿Qué rico alimento fabrican las abejas?",
            "¿En qué estación del año es más fácil ver nieve?",
            "Si un día tiene 24 horas, ¿cuántas horas tienen dos días?",
            "¿Qué prepara un panadero cada mañana?"
    };

    static final String[][] OPCIONES = {
            { "El perro", "El gato", "La vaca", "El pato" },
            { "1", "2", "3", "4" },
            { "Verde", "Rojo", "Azul", "Amarillo" },
            { "Una cuchara", "Una llave", "Un lápiz", "Una toalla" },
            { "4", "6", "8", "10" },
            { "Guantes", "Un gorro", "Una bufanda", "Zapatos" },
            { "Leche", "Miel", "Pan", "Queso" },
            { "Verano", "Primavera", "Invierno", "Otoño" },
            { "24", "36", "48", "50" },
            { "Pan", "Muebles", "Ropa", "Coches" }
    };

    static final String[] RESPUESTAS_CORRECTAS = { "2", "2", "3", "2", "3", "4", "2", "3", "3", "1" };

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int aciertos = 0;

        for (int pregunta = 0; pregunta < PREGUNTAS.length; pregunta++) {
            mostrarPregunta(pregunta);
            String respuesta = pedirRespuesta(teclado);

            if (respuesta.equals(RESPUESTAS_CORRECTAS[pregunta])) {
                aciertos++;
            }
        }

        mostrarResultado(aciertos);
        teclado.close();
    }

    static void mostrarPregunta(int pregunta) {
        System.out.println();
        System.out.println("Pregunta " + (pregunta + 1));
        System.out.println(PREGUNTAS[pregunta]);

        for (int opcion = 0; opcion < OPCIONES[pregunta].length; opcion++) {
            System.out.println((opcion + 1) + ") " + OPCIONES[pregunta][opcion]);
        }
    }

    static String pedirRespuesta(Scanner teclado) {
        System.out.print("Tu respuesta: ");
        String respuesta = teclado.nextLine().trim();

        while (!esOpcionValida(respuesta)) {
            System.out.println("Opción no válida. Escribe 1, 2, 3 o 4.");
            System.out.print("Tu respuesta: ");
            respuesta = teclado.nextLine().trim();
        }

        return respuesta;
    }

    static boolean esOpcionValida(String respuesta) {
        return respuesta.equals("1") || respuesta.equals("2")
                || respuesta.equals("3") || respuesta.equals("4");
    }

    static double calcularNota(int aciertos) {
        return aciertos * 10.0 / PREGUNTAS.length;
    }

    static void mostrarResultado(int aciertos) {
        double nota = calcularNota(aciertos);

        System.out.println();
        System.out.println("Aciertos: " + aciertos + " de " + PREGUNTAS.length);
        System.out.println("Nota: " + nota + " / 10");

        if (nota >= 5) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Suspenso");
        }
    }
}
