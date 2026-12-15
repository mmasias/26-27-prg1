import java.util.Scanner;

public class EjercicioFinal {

    static class Pregunta {
        String enunciado;
        String[] opciones;
        int correcta;

        Pregunta(String enunciado, String[] opciones, int correcta) {
            this.enunciado = enunciado;
            this.opciones = opciones;
            this.correcta = correcta;
        }

        void mostrar() {
            System.out.println(enunciado);
            char letra = 'A';
            for (int i = 0; i < opciones.length; i++) {
                System.out.println("  " + letra + ") " + opciones[i]);
                letra++;
            }
        }

        boolean esCorrecta(int respuesta) {
            return respuesta == correcta;
        }
    }

    static Pregunta[] crearPreguntas() {
        return new Pregunta[] {
            new Pregunta("¿Quién lidera la invasión chitauri en Los Vengadores (2012)?",
                new String[] {"Thanos", "Loki", "Ultron", "Doom"}, 1),
            new Pregunta("¿Qué Gema del Infinito tiene Visión en la frente?",
                new String[] {"Gema de gemas", "Gema del Tiempo", "Gema de la Mente", "Gema del Poder"}, 2),
            new Pregunta("¿De qué planeta procede Thanos?",
                new String[] {"Titán", "Xandar", "Vormir", "Marte"}, 0),
            new Pregunta("¿A quién sacrifica Thanos en Infinity War para conseguir la Gema del Alma?",
                new String[] {"Nébula", "Gamora", "Ojo de Halcón", "Thanos"}, 1),
            new Pregunta("¿Quiénes crean a Ultron en La Era de Ultron?",
                new String[] {"Tony Stark y Bruce Banner", "Steve Rogers y Bucky", "Thor y Loki", "Nick Fury y Maria Hill"}, 0),
            new Pregunta("¿En qué país ficticio transcurre el clímax de La Era de Ultron?",
                new String[] {"Wakanda", "Latveria", "Sokovia", "Los Angeles"}, 2),
            new Pregunta("¿Quién consigue levantar el martillo Mjolnir en La Era de Ultron?",
                new String[] {"Visión", "Hulk", "Tony Stark", "Ojo de Halcón"}, 0),
            new Pregunta("¿Quién se sacrifica en Vormir en Endgame para obtener la Gema del Alma?",
                new String[] {"Clint Barton", "Tony Stark", "Natasha Romanoff", "Thanos"}, 2),
            new Pregunta("¿Cuál es el verdadero nombre del Soldado de Invierno?",
                new String[] {"Sam Wilson", "Bucky Barnes", "Peter Quill", "Tony Stark"}, 1),
            new Pregunta("¿Qué lugar es la base de los Vengadores en Endgame donde se libra la batalla final?",
                new String[] {"Torre Stark", "Torre Fantastica", "Complejo de los Vengadores", "La Sanctum Sanctorum"}, 2)
        };
    }

    static int leerRespuesta(Scanner sc) {
        while (true) {
            System.out.print("Tu respuesta (A-D): ");
            String texto = sc.nextLine().trim().toUpperCase();
            if (texto.length() == 1 && texto.charAt(0) >= 'A' && texto.charAt(0) <= 'D') {
                return texto.charAt(0) - 'A';
            }
            System.out.println("Respuesta no valida. Escribe A, B, C o D.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pregunta[] preguntas = crearPreguntas();
        int aciertos = 0;

        System.out.println("=== QUIZ DE LOS VENGADORES ===\n");

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("Pregunta " + (i + 1) + "/" + preguntas.length);
            preguntas[i].mostrar();
            int respuesta = leerRespuesta(sc);

            if (preguntas[i].esCorrecta(respuesta)) {
                System.out.println("¡Correcto!\n");
                aciertos++;
            } else {
                char letraCorrecta = (char) ('A' + preguntas[i].correcta);
                System.out.println("Incorrecto. La respuesta era " + letraCorrecta + ") "
                        + preguntas[i].opciones[preguntas[i].correcta] + "\n");
            }
        }

        System.out.println("=== RESULTADO ===");
        System.out.println("Has acertado " + aciertos + " de " + preguntas.length);

        sc.close();
    }
}