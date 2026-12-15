import java.util.Scanner;

public class examen {

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        String[] preguntas = {
            "¿Cuál es la capital de Australia?",
            "¿En qué continente se encuentra Egipto?",
            "¿Quién pintó La Gioconda?",
            "¿Cuál es el planeta más grande del sistema solar?",
            "¿En qué año llegó el ser humano a la Luna?",
            "¿Cuál es el océano más grande del mundo?",
            "¿Quién escribió Don Quijote de la Mancha?",
            "¿Cuántos lados tiene un hexágono?",
            "¿Cuál es el elemento químico cuyo símbolo es Au?",
            "¿En qué país se encuentra la Torre de Pisa?"
        };    


        String[][] respuestas = {
            {"A) Sídney", "B) Melbourne", "C) Canberra", "D) Brisbane"},
            {"A) Asia", "B) África", "C) Europa", "D) América"},
            {"A) Picasso", "B) Van Gogh", "C) Miguel Ángel", "D) Leonardo da Vinci"},
            {"A) Saturno", "B) Júpiter", "C) Neptuno", "D) Marte"},
            {"A) 1965", "B) 1972", "C) 1969", "D) 1959"},
            {"A) Atlántico", "B) Índico", "C) Ártico", "D) Pacífico"},
            {"A) Federico García Lorca", "B) Miguel de Cervantes", "C) Lope de Vega", "D) Quevedo"},
            {"A) Cinco", "B) Siete", "C) Seis", "D) Ocho"},
            {"A) Plata", "B) Oro", "C) Hierro", "D) Cobre"},
            {"A) Grecia", "B) Francia", "C) Italia", "D) Portugal"}
        };

        String[] soluciones = {
            "C", "B", "D", "B", "C",
            "D", "B", "C", "B", "C"
        };

        int aciertos = 0;
        String respuesta;
