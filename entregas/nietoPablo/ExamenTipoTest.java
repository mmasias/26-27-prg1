import java.util.Scanner;

public class ExamenTipoTest {

    static final double NOTA_MAXIMA = 10.0;
    static final double NOTA_APROBADO = 5.0;

    static final String[] PREGUNTAS = {
        "¿Qué componente ejecuta las instrucciones de un programa?",
        "¿Qué número decimal representa el binario 1010?",
        "¿Qué memoria pierde su contenido cuando se apaga el ordenador?",
        "¿Cuántos bits forman un byte?",
        "¿Qué dispositivo se utiliza para almacenar datos de forma permanente?",
        "¿Qué valor hexadecimal equivale al número decimal 15?",
        "¿Qué puerta lógica da 1 únicamente cuando sus dos entradas valen 1?",
        "¿Qué tipo de dato de Java permite guardar true o false?",
        "¿Qué símbolo representa el operador de resto en Java?",
        "¿Qué índice ocupa el último elemento de un array de cinco elementos?"
    };

    static final String[][] OPCIONES = {
        {"GPU", "CPU", "SSD", "RAM"},
        {"8", "12", "5", "10"},
        {"RAM", "SSD", "Disco duro", "Memoria USB"},
        {"4", "16", "8", "32"},
        {"Registro de CPU", "Memoria caché", "RAM", "SSD"},
        {"A", "E", "F", "B"},
        {"AND", "OR", "XOR", "NOT"},
        {"int", "boolean", "char", "double"},
        {"*", "/", "%", "+"},
        {"5", "4", "0", "6"}
    };

    static final int[] CORRECTAS = {2, 4, 1, 3, 4, 3, 1, 2, 3, 2};

    public static void main(String[] args) {
        System.out.println("===== EXAMEN DE INFORMÁTICA =====");
        System.out.println("10 preguntas, cada una con una única respuesta correcta.");
        System.out.println("Cada acierto suma un punto y los fallos no restan.");
        Scanner teclado = new Scanner(System.in);
        int[] respuestas = realizarExamen(teclado);
        mostrarResultado(contarAciertos(respuestas));
        mostrarCorreccion(respuestas);
        teclado.close();
    }

    static void mostrarPregunta(int numero) {
        System.out.println("\nPregunta " + (numero + 1) + " de " + PREGUNTAS.length);
        System.out.println(PREGUNTAS[numero]);
        for (int opcion = 0; opcion < OPCIONES[numero].length; opcion++) {
            System.out.println((opcion + 1) + ". " + OPCIONES[numero][opcion]);
        }
    }

    static int pedirRespuesta(Scanner teclado, int cantidadOpciones) {
        int respuesta = 0;
        do {
            System.out.print("Tu respuesta (1-" + cantidadOpciones + "): ");
            String texto = teclado.nextLine().trim();
            respuesta = 0;
            for (int opcion = 1; opcion <= cantidadOpciones; opcion++) {
                if (texto.equals(String.valueOf(opcion))) {
                    respuesta = opcion;
                }
            }
            if (respuesta < 1 || respuesta > cantidadOpciones) {
                System.out.println("Opción incorrecta. Introduce un número válido.");
            }
        } while (respuesta < 1 || respuesta > cantidadOpciones);
        return respuesta;
    }

    static int[] realizarExamen(Scanner teclado) {
        int[] respuestas = new int[PREGUNTAS.length];
        for (int i = 0; i < PREGUNTAS.length; i++) {
            mostrarPregunta(i);
            respuestas[i] = pedirRespuesta(teclado, OPCIONES[i].length);
        }
        return respuestas;
    }

    static int contarAciertos(int[] respuestas) {
        int aciertos = 0;
        for (int i = 0; i < respuestas.length; i++) {
            if (respuestas[i] == CORRECTAS[i]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    static void mostrarResultado(int aciertos) {
        double nota = aciertos * NOTA_MAXIMA / PREGUNTAS.length;
        String calificacion;
        if (nota >= 9) {
            calificacion = "Sobresaliente";
        } else if (nota >= 7) {
            calificacion = "Notable";
        } else if (nota >= NOTA_APROBADO) {
            calificacion = "Aprobado";
        } else {
            calificacion = "Suspenso";
        }

        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Aciertos: " + aciertos + "/" + PREGUNTAS.length);
        System.out.println("Fallos: " + (PREGUNTAS.length - aciertos));
        System.out.println("Nota: " + nota + "/10");
        if (nota >= NOTA_APROBADO) {
            System.out.println("Estado: APROBADO");
        } else {
            System.out.println("Estado: SUSPENSO");
        }
        System.out.println("Calificación: " + calificacion);
    }

    static void mostrarCorreccion(int[] respuestas) {
        System.out.println("\n===== CORRECCIÓN =====");
        for (int i = 0; i < respuestas.length; i++) {
            System.out.println("\n" + (i + 1) + ". " + PREGUNTAS[i]);
            System.out.println("Tu respuesta: " + OPCIONES[i][respuestas[i] - 1]);
            if (respuestas[i] == CORRECTAS[i]) {
                System.out.println("Correcta");
            } else {
                System.out.println("Incorrecta. Respuesta correcta: "
                        + OPCIONES[i][CORRECTAS[i] - 1]);
            }
        }
    }
}
