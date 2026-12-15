import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] preguntas = {
            "¿En qué año se descubrió América?",
            "¿Cuándo empezó la Primera Guerra Mundial?",
            "¿En qué año se invade Manchuria?",
            "¿En qué año se invade Polonia?",
            "¿En qué año se independizan los EE.UU?",
            "¿Cuándo empieza la Segunda Guerra Mundial?",
            "¿En qué año empieza la Guerra Civil Española?",
            "¿Cuándo llega Hitler al poder?",
            "¿Cuándo empieza el conflicto entre el ejército blanco y rojo (guerra civil rusa)?"
        };

        int[] respuestasCorrectas = {
            1492,
            1914,
            1937,
            1939,
            1776,
            1939,
            1936,
            1933,
            1919
        };

        int[] respuestasUsuario = new int[preguntas.length];
        double[] notaSalida = new double[1];

        int aciertos = 0;
        int fallos = 0;

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println((i + 1) + " " + preguntas[i]);
            System.out.print("Tu respuesta: ");
            respuestasUsuario[i] = sc.nextInt();

            if (respuestasUsuario[i] == respuestasCorrectas[i]) {
                aciertos++;
                System.out.println("Correcto");
            } else {
                fallos++;
                System.out.println("Incorrecto. La respuesta correcta era: " + respuestasCorrectas[i]);
            }
        }

        calcularNota(aciertos, fallos, preguntas.length, notaSalida);
        mostrarResumen(aciertos, fallos, preguntas.length, notaSalida[0]);

        sc.close();
    }

    public static void calcularNota(int aciertos, int fallos, int totalPreguntas, double[] notaSalida) {
        final double NOTA_MAXIMA = 10.0;
        final double PENALIZANTE = 0.5;
        double valorPorPregunta = NOTA_MAXIMA / totalPreguntas;
        double penalizacionPorFallo = valorPorPregunta * PENALIZANTE;

        double nota = (aciertos * valorPorPregunta) - (fallos * penalizacionPorFallo);

        if (nota < 0.0) {
            nota = 0.0;
        }

        notaSalida[0] = nota;
    }

    public static void mostrarResumen(int aciertos, int fallos, int totalPreguntas, double notaFinal) {
        double notaRedondeada = (notaFinal * 100.0) / 100.0;

        System.out.println("-----------------------------------------");
        System.out.println("Total de preguntas : " + totalPreguntas);
        System.out.println("Aciertos           : " + aciertos);
        System.out.println("Fallos             : " + fallos);
        System.out.println("Nota final         : " + notaRedondeada + " / 10.0");
        System.out.println("----------------------------------------------------");
    }
}