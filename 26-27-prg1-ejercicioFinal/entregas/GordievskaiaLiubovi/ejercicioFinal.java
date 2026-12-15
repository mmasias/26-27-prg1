import java.util.Scanner;
public class ejercicioFinal{
public static void main(String args[]) {
    Scanner sc = new Scanner (System.in);
    String[] preguntas {
        "¿Cuál es el planeta más cercano al Sol?", 
        "¿Cuánto es 5+7?", 
        "¿Cuál es el órgano principal del sistema circulatorio?", 
        "¿Cuántos días tiene una semana?", 
        "¿Qué animal es conocido como el rey de la selva?"
    };
    String [][] respuestas = {

       {"Venus", "Marte", "Mercurio", "Júpiter"};
       {"10", "11", "12", "13"};
       {"Pulmón", "Corazón", "Estómago", "Cerebro"};
       {"Cinco", "Seis", "Siete", "Ocho"};
       {"Tigre", "León", "Elefante", "Oso"};
    };
    int[] respuestascorrectas = {3, 3, 2, 3, 2};
    String[] letras = {"a", "b", "c", "d"};
    String respuestasDatos = new String[preguntas.lenght];
    int puntaje = 0;
    for int i = 0; i < preguntas.length; i++ {
        System.out.println("\nPregunta " + (i + 1) + ":");
            System.out.println(preguntas[i]);

            for (int j = 0; j < respuestas[i].length; j++) {
                System.out.println(letras[j] + ") " + respuestas[i][j]);
            }

            System.out.print("Elige tu respuesta ");
            String respuestaUsuario = sc.nextLine().toLowerCase();

            int opcionElegida = -1;

            for (int j = 0; j < letras.length; j++) {
                if (respuestaUsuario.equals(letras[j])) {
                    opcionElegida = j;
                    break;
                }
            }

            if (opcionElegida == respuestasCorrectas[i]) {
                puntaje++;
            } 
            }
        }

        System.out.println("\nTu puntaje final es: "
                + puntaje + " de " + preguntas.length);

        sc.close();
    }
