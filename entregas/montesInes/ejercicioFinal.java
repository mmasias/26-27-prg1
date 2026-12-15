import java.util.Scanner;

public class ejercicioFinal {

    public static void main(String[] args) {
   
        Scanner scanner = new Scanner(System.in);
   
        String [] preguntas = {
            
            "¿Cuál es el planeta más grande del sistema solar?",
            "¿Cuál es el planeta más cercano al Sol?",
            "¿Cómo se llama nuestra galaxia?",
            "¿Cuál es el satélite natural de la Tierra?",
            "¿Qué planeta es conocido como el 'planeta rojo'?",
            "¿Qué estrella se encuentra en el centro de nuestro sistema solar?",
            "¿Cuál es el planeta famoso por sus grandes anillos visibles?",
            "¿Qué planeta tiene la temperatura superficial más alta?",
            "¿Cuántos planetas hay actualmente en nuestro sistema solar?",
            "¿Qué fenómeno ocurre cuando la Luna bloquea la luz del Sol?"
            
        };

        String [][] opcionesPosibles ={

            {"1) Marte", "2) Júpiter", "3) Saturno", "4) Neptuno"},
            {"1) Venus", "2) Tierra", "3) Mercurio", "4) Marte"},
            {"1) Andrómeda", "2) Vía Láctea", "3) Sombrero", "4) Triángulo"},
            {"1) Fobos", "2) Europa", "3) Titán", "4) La Luna"},
            {"1) Marte", "2) Júpiter", "3) Mercurio", "4) Venus"},
            {"1) Alfa Centauri", "2) Sirio", "3) El Sol", "4) Betelgeuse"},
            {"1) Urano", "2) Neptuno", "3) Saturno", "4) Júpiter"},
            {"1) Mercurio", "2) Venus", "3) Marte", "4) Tierra"},
            {"1) 7", "2) 8", "3) 9", "4) 10"},
            {"1) Eclipse lunar", "2) Lluvia de estrellas", "3) Eclipse solar", "4) Aurora boreal"}

        };

        int [] respuestasCorrectas= {2, 3, 2, 4, 1, 3, 3, 2, 2, 3};
        int aciertos =0;

        for (int numeroDePregunta = 0; numeroDePregunta < preguntas.length; numeroDePregunta++) {

            enseñarPregunta ( numeroDePregunta + 1,  preguntas [numeroDePregunta], opcionesPosibles [numeroDePregunta] );
            
            System.out.print("Elije el numero de tu respuesta: ");
            int respuestasUsuario = scanner.nextInt();


            if (respuestasUsuario == respuestasCorrectas[numeroDePregunta]) {
                aciertos++;
            }
        };

        System.out.println("Examen finalizado. Has acertado " + aciertos + " de " + preguntas.length + " preguntas.");
    }

    public static void enseñarPregunta(int numero, String preguntas, String[] opcionesPosibles) {
       
        System.out.println("Pregunta " + numero);

        System.out.println(preguntas);

        System.out.println();


        for (int opcion = 0; opcion < opcionesPosibles.length; opcion++) {
            System.out.println(opcionesPosibles[opcion]);
        }
        System.out.println();

    }

}