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
        for (int i = 0; i < PREGUNTAS.length; i++) {
            mostrarPregunta(i);
        }
    }

    static void mostrarPregunta(int numero) {
        System.out.println("\nPregunta " + (numero + 1) + " de " + PREGUNTAS.length);
        System.out.println(PREGUNTAS[numero]);
        for (int opcion = 0; opcion < OPCIONES[numero].length; opcion++) {
            System.out.println((opcion + 1) + ". " + OPCIONES[numero][opcion]);
        }
    }
}
