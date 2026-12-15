import java.util.Scanner;
public class ejercicioFinal{
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        String[] preguntas = {
            "1. ¿Qué empresa desarrolla Fortnite?",
            "2. ¿En qué año salió Fortnite Battle Royale?",
            "3. ¿Cómo se llama la moneda del juego?",
            "4. ¿Cuántos jugadores empiezan una partida clásica de Battle Royale?",
            "5. ¿Qué herramienta se utiliza para conseguir materiales?",
            "6. ¿Cómo se llama el modo sin construcción?",
            "7. ¿Qué objeto permite recuperar escudo?",
            "8. ¿Qué significa quedar en Victory Royale?",
            "9. ¿Cómo se llama el mapa de una partida?",
            "10. ¿Qué tipo de juego es Fortnite?"
        };
        String[] opciones = {
            "A) Epic Games  B) Ubisoft  C) EA  D) Nintendo",
            "A) 2015  B) 2017  C) 2019  D) 2020",
            "A) V-Bucks  B) Pokecoins  C) Robux  D) FIFA Points",
            "A) 50  B) 75  C) 100  D) 150",
            "A) Pico  B) Espada  C) Escudo  D) Pistola",
            "A) Creativo  B) Cero construcción  C) Salvar el mundo  D) Arena",
            "A) Vendaje  B) Poción de escudo  C) Granada  D) Pico",
            "A) Perder la partida  B) Ganar la partida  C) Cambiar de equipo  D) Abandonar",
            "A) Isla  B) Ciudad  C) Mundo  D) Territorio",
            "A) Carreras  B) Battle Royale  C) Simulación  D) Deportes"
        };
        int aciertos = 0;

         String[] respuestasCorrectas = {
            "A", "B", "A", "C", "A",
            "B", "B", "B", "A", "B"
        };
        String[] respuestasUsuario = new String[preguntas.length];
        for (int i = 0; i < preguntas.length; i++) {

            System.out.println("\n" + preguntas[i]);
            System.out.println(opciones[i]);

            System.out.print("Tu respuesta: ");
            respuestasUsuario[i] = scanner.nextLine();
            if (respuestasUsuario[i].equals(respuestasCorrectas[i])) {
                aciertos = aciertos + 1;
            }
        }
        System.out.println("Número de aciertos: " + aciertos + " de " + preguntas.length);
    }
}