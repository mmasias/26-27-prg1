
import java.io.Closeable;
import java.util.Scanner;

class ExamenTipoTest {

    public static void main(String[] args) {

        final int TOTAL_PREGUNTAS = 10;
        2

        String[] enunciados = {
            "1. ¿Cuánto es 5 + 2?",
            "2. ¿Cuál es la capital de España?",
            "3. ¿Qué tipo de dato guarda números enteros en Java?",
            "4. ¿Cuántos lados tiene un hexágono?",
            "5. ¿Qué palabra clave se usa para definir una constante en Java?",
            "6. ¿Cuál es el resultado de 9 * 3?",
            "7. ¿Cuánto 70/2?",
            "8. ¿Qué planeta es conocido como el planeta rojo?",
            "9. ¿Cuánto es 10*2?",
            "10. ¿Cuántos bits tiene un byte?"
        };

        String[][] opciones = {
            {"1) 8", "2) 7", "3) 1", "4) 6"},
            {"1) Sevilla", "2) Barcelona", "3) Madrid", "4) Valencia"},
            {"1) double", "2) String", "3) boolean", "4) int"},
            {"1) 5", "2) 6", "3) 7", "4) 8"},
            {"1) const", "2) static", "3) final", "4) void"},
            {"1) 18", "2) 21", "3) 27", "4) 36"},
            {"1) 40", "2) 35", "3) -7", "4) 20"},
            {"1) Venus", "2) Júpiter", "3) Saturno", "4) Marte"},
            {"1) 20", "2) 1", "3) 10", "4) 0"},
            {"1) 4", "2) 8", "3) 16", "4) 32"}
        };

        int[] respuestasCorrectas = {2, 3, 4, 2, 3, 3, 2, 4, 1, 2};

        int aciertos = realizarExamen(enunciados, opciones, respuestasCorrectas);
        mostrarResultado(aciertos, TOTAL_PREGUNTAS);
    }

    static int realizarExamen(String[] enunciados, String[][] opciones, int[] respuestasCorrectas) {

        Scanner entrada = new Scanner(System.in);
        int aciertos = 0;

        entrada.close();
        return aciertos;
    }

    for (int i = 0;
    i< enunciados.length ;
    i
        

    ++) {
        imprimirPregunta(enunciados[i], opciones[i]);
        int respuestaUsuario = entrada.nextInt();

        
    }
   

    static void imprimirPregunta(String enunciado, String[] opcionesPregunta) {
        System.out.println(enunciado);
        for (int i = 0; i < opcionesPregunta.length; i++) {
            System.out.println(opcionesPregunta[i]);
        }
    }

    static void mostrarResultado(int aciertos, int totalPreguntas) {
        double notaFinal = (aciertos * 10.0) / totalPreguntas;

        System.out.println("Nota final: " + notaFinal);
    }
}
