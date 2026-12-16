import java.util.Scanner;

public class examen {
    public static void main(String[] args) {
        int acertadas = 0;
        int[] mal = new int[10];
        final String[][] PREGUNTASYRESPUESTAS = {
            {"¿En qué isla española está el Teide? \n a) Gran Canaria, \n b) Tenerife, \n c) Mallorca, \n d) Lanzarote",
            "¿Cuál es la capital de España? \n a) Madrid, \n b) Barcelona, \n c) Sevilla, \n d) Valencia",
            "¿Cuál es el río más largo de España? \n a) Ebro, \n b) Tajo, \n c) Guadalquivir, \n d) Duero",
            "¿Cuál es la montaña más alta de España? \n a) Teide, \n b) Mulhacén, \n c) Aneto, \n d) Veleta",
            "¿Cuál es la ciudad más poblada de España? \n a) Madrid, \n b) Barcelona, \n c) Valencia, \n d) Sevilla",
            "¿Cuál es el idioma oficial de España? \n a) Catalán, \n b) Castellano, \n c) Gallego, \n d) Vasco",
            "¿Cuál es el plato típico de España? \n a) Paella, \n b) Gazpacho, \n c) Croquetas, \n d) Tortilla de patatas",
            "¿Cuál es el equipo de fútbol más exitoso de España? \n a) Real Madrid, \n b) Barcelona, \n c) Atlético de Madrid, \n d) Sevilla",
            "¿Cuál es la moneda oficial de España? \n a) Euro, \n b) Libra, \n c) Yen, \n d) Dólar",
            "¿Cuál es la fiesta más famosa de España? \n a) San Fermín, \n b) La Tomatina, \n c) Las Fallas, \n d) El Rastro"},
            {"b", "a", "b", "a", "a", "b", "a", "a", "a", "a"}
        };
        final int PREGUNTAS = 0;
        final int RESPUESTAS = 1;
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 0; i < PREGUNTASYRESPUESTAS[PREGUNTAS].length; i++) {
            System.out.println(PREGUNTASYRESPUESTAS[PREGUNTAS][i]);
            String respuesta = scanner.nextLine().trim();
            if (respuesta.equalsIgnoreCase(PREGUNTASYRESPUESTAS[RESPUESTAS][i])) {
                System.out.println("Correcto\n");
                acertadas++;
            } else {
                System.out.println("Incorrecto, la respuesta correcta es: " + PREGUNTASYRESPUESTAS[RESPUESTAS][i]);
                mal[i] = 1;
            }
        }
        System.out.println("Has acertado: " + acertadas);
        for (int i = 0; i < mal.length; i++) {
            if (mal[i] == 1) {
                System.out.println("Pregunta " + (i + 1) + " incorrecta, la respuesta correcta es: " + PREGUNTASYRESPUESTAS[RESPUESTAS][i]);
            }
        }
        scanner.close();
    }
}