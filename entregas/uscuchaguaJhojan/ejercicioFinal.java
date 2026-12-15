import java.util.Scanner;

public class ejercicioFinal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[][][] PreguntasyRespuestas = {
            {{"¿Quién aparece en DoomsDay?"}, {"Tony Startk", "Peter Parker", "Stan Lee", "Mi mamá"}, {"Tony Stark"}},
            {{"¿Voy a aprobar programacion?"}, {"Sí", "No", "No sé", "Por favor"}, {"No sé"}},};

        int preguntasTotales = PreguntasyRespuestas.length;

        System.out.println(preguntasTotales);
        int respuestasCorrectasTotales = 0;

        for (int pregunta = 0; (pregunta < PreguntasyRespuestas.length); pregunta++) {
            System.out.println(PreguntasyRespuestas[pregunta][0][0]);

            System.out.print("Elije la respuesta: ");
            String opcionUsuario = sc.nextLine();

            String opcionCorrecta = PreguntasyRespuestas[pregunta][2][0];
            if (opcionUsuario.equalsIgnoreCase(opcionCorrecta)) {
                respuestasCorrectasTotales++;
            }

        }
        System.out.println(respuestasCorrectasTotales);
    }
}
