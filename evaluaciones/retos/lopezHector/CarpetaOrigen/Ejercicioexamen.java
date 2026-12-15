import java.util.Scanner;

public class Ejercicioexamen {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int acertadas = 0 
        String[] preguntas = {"1. ¿Cómo se llama el martillo de Thor?", 
            "2. ¿En qué película aparece Thanos por primera vez?",
            "3. ¿Cómo se llama el padre de Tony Stark?",
            "4. ¿Dónde se sacrifica Natasha Romanoff para conseguir la Gema del Alma?",
            "5. ¿Cuál es el país de Black Panther?",
            "6. ¿Quiénes no forman parte del equipo original de los Vengadores de 2012?",
            "7. ¿Loki es el hermano biológico de Thor?",
            "8. ¿Qué frase dice Tony Stark al final de Vengadores: Endgame?",
            "9. ¿Quién mata a Loki en Infinity War?",
            "10. ¿Qué Gema del Infinito tiene Visión en la frente?" 
        };

       String[][] opciones = {
            {"1) Gungnir", "2) Mjölnir", "3) Stormbreaker", "4) Vanir"},
            {"1) Los Vengadores", "2) Guardianes de la Galaxia", "3) Vengadores: Infinity War", "4) Thor: El mundo oscuro"},
            {"1) Howard Stark", "2) Alexander Pierce", "3) Edwin Jarvis", "4) Obadiah Stane"},
            {"1) Titán", "2) Wakanda", "3) Vormir", "4) Asgard"},
            {"1) Genosha", "2) Sokovia", "3) Wakanda", "4) Latveria"},
            {"1) Hulk", "2) Ojo de Halcón", "3) Spider-Man", "4) Sentri"},
            {"1) Verdadero", "2) Falso"},
            {"1) Soy Iron Man", "2) Vengadores, reuníos", "3) Os quiero 3000", "4) Cueste lo que cueste"},
            {"1) Thor", "2) Thanos", "3) Hulk", "4) Iron Man"},
            {"1) Gema del Poder", "2) Gema del Tiempo", "3) Gema de la Mente", "4) Gema del Espacio"}
        };
        

        String[] respuestas = {"2", "1", "1", "3", "3", "4", "2", "1", "2", "3"};

        

        scanner.close();
    }
}
