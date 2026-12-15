import java.util.Scanner;
public class examen {
    public static void main(String[] args) {
        int nota = 0;
        String[] preguntas = {
            "¿En qué isla española está el Teide?",
            "¿Cuál es la capital de España?",
            "¿Cuál es el río más largo de España?",
            "¿Cuál es la montaña más alta de España?",
            "¿Cuál es la ciudad más poblada de España?",
            "¿Cuál es el idioma oficial de España?",
            "¿Cuál es el plato típico de España?",
            "¿Cuál es el equipo de fútbol más exitoso de España?",
            "¿Cuál es la moneda oficial de España?",
            "¿Cuál es la fiesta más famosa de España?"
        };
        String[][] respuestas = {
            {"a) Gran Canaria", "b) Tenerife", "c) Mallorca", "d) Lanzarote"},
            {"a) 1939", "b) 1941", "c) 1945", "d) 1950"},
            {"a) Miguel Ángel", "b) Sandro Botticelli", "c) Rafael Sanzio", "d) Leonardo da Vinci"},
            {"a) Homero", "b) Sófocles", "c) Virgilio", "d) Eurípides"},
            {"a) Húmero", "b) Fémur", "c) Tibia", "d) Peroné"},
            {"a) Índico", "b) Atlántico", "c) Ártico", "d) Pacífico"},
            {"a) 0", "b) 1", "c) 2", "d) 3"},
            {"a) 313 d. C.", "b) 476 d. C.", "c) 800 d. C.", "d) 1453 d. C."},
            {"a) Copenhague", "b) Oslo", "c) Estocolmo", "d) Helsinki"},
            {"a) Un átomo", "b) Una célula", "c) Miden exactamente lo mismo", "d) Depende de la temperatura"}
        };
        String[] correccion = {"b", "a", "b", "d", "a", "b", "c", "b", "c", "b"};
        for (int i = 0; i < preguntas.length; i++) {
            System.out.println(preguntas[i]);
            for (int j = 0; j < respuestas[i].length; j++) {
                System.out.println(respuestas[i][j]);
            }
            Scanner scanner = new Scanner(System.in);
            String respuesta = scanner.nextLine();
            if (respuesta.equalsIgnoreCase(correccion[i])){
                System.out.println("Correcto");
                nota++;
            }else{
                System.out.println("Incorrecto, la respuesta correcta es: " + correccion[i]);
            }
        }
        System.out.println("Tu nota es: " + nota);
    }
}