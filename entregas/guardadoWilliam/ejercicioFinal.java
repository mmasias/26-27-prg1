import java.util.Scanner;

public class ejercicioFinal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] preguntas = {
            "El código compila a la primera. ¿Qué haces?\n\n1) Hacer commit y seguir\n2) Desconfiar y revisarlo todo\n3) Subirlo a producción un viernes\n4) Contárselo a todo el mundo",

            "¿Qué significa realmente \"en mi compu funciona\"?\n\n1) Que el código está bien\n2) Que el problema es de otro\n3) Que nadie lo ha probado en serio\n4) Que hay que enviar mi ordenador al cliente",

            "¿Cuál es la causa más probable de un error de compilación en Java?\n\n1) Un bug del propio Java\n2) Un punto y coma olvidado\n3) Que el ordenador es lento\n4) Mala suerte",

            "¿Qué hace un while (true) sin break?\n\n1) Se ejecuta una vez\n2) Da error de compilación\n3) No termina nunca\n4) Termina cuando Java se cansa",

            "Un bug que no da tiempo a arreglar se convierte en...\n\n1) Un problema del siguiente\n2) Una \"feature\"\n3) Un ticket que nadie abrirá\n4) Todas las anteriores",

            "¿Por qué los programadores confunden Halloween con Navidad?\n\n1) Porque no salen de casa\n2) Porque Oct 31 == Dec 25\n3) Porque las dos fiestas tienen luces\n4) Porque viven dentro de la consola",

            "¿Qué es lo primero que imprime casi todo programador?\n\n1) Su nombre\n2) \"Hola mundo\"\n3) Un NullPointerException\n4) El número 42",

            "¿Qué tiene más probabilidades de solucionar un bug?\n\n1) Reiniciar el ordenador\n2) Leer el mensaje de error\n3) Gritarle a la pantalla\n4) Cambiar de lenguaje",

            "¿Cuánto ocupa un \"cambio rápido\"?\n\n1) Una línea\n2) Diez líneas\n3) Nada, se queda en \"mañana lo hago\"\n4) Trescientas líneas y tres archivos rotos",

            "¿Cuál es el mejor momento para subir cambios a producción?\n\n1) Un viernes a las 18:00\n2) Justo antes de irte de vacaciones\n3) Un martes por la mañana, con pruebas hechas\n4) Cuando no mira nadie"
        };

        int[] correctas = {2, 3, 2, 3, 4, 2, 2, 2, 4, 3};

        int[] elegidas = new int[preguntas.length];
        int aciertos = 0;

        System.out.println("TEST DE PROGRAMACION\n");

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("Pregunta " + (i + 1) + " de " + preguntas.length);
            System.out.println(preguntas[i]);
            System.out.print("\nRespuesta: ");
            elegidas[i] = entrada.nextInt();
            System.out.println();
        }

        System.out.println("RESULTADOS\n");
        for (int i = 0; i < preguntas.length; i++) {
            if (elegidas[i] == correctas[i]) {
                System.out.println("Pregunta " + (i + 1) + ": Correcta");
                aciertos++;
            } else {
                System.out.println("Pregunta " + (i + 1) + ": Incorrecta (la correcta era la " + correctas[i] + ")");
            }
        }

        System.out.println("\nNota final: " + aciertos + "/" + preguntas.length);

        if (aciertos == preguntas.length) {
            System.out.println("Sin fallos, nada que añadir.");
        } else if (aciertos >= 5) {
            System.out.println("Aprobado, aunque hay margen de mejora.");
        } else {
            System.out.println("Reprobao. toca repasar.");
        }

        entrada.close();
    }
}
