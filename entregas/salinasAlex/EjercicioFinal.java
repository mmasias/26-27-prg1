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

        for (int opcion = 0; opcion < 4; opcion++) {
            System.out.println((opcion + 1) + ") " + OPCIONES[pregunta][opcion]);
        }
    }

    static String pedirRespuesta(Scanner teclado) {
        String respuesta;

        do {
            System.out.print("Tu respuesta (1-4): ");
            respuesta = teclado.nextLine();
        } while (!esOpcionValida(respuesta));

        return respuesta;
    }

    static boolean esOpcionValida(String respuesta) {
        return respuesta.equals("1") || respuesta.equals("2") || respuesta.equals("3") || respuesta.equals("4");
    }

    static void mostrarResultado(int aciertos) {
        System.out.println();
        System.out.println("Has acertado " + aciertos + " de " + PREGUNTAS.length + " preguntas.");
    }
}
