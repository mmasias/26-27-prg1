import java.util.Scanner;
import java.util.Random;

public class ejercicioFinal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] preguntas = {
            "¿Cual es el planeta mas grande del sistema solar?",
            "¿En que videojuego aparece el personaje Mario?",
            "¿Cual es el nombre real de Spider-Man?",
            "¿Cuantos dias tiene una semana?",
            "¿Que instrumento tiene teclas y cuerdas internas?",
            "¿En cual de estos juegos aparece Pikachu?",
            "¿Que alimento se usa normalmente para hacer pan?",
            "¿Como se llama el martillo de Thor?",
            "¿Que continente tiene Egipto?",
            "¿Que bebida se obtiene de los granos de cafe?",
            "¿Como se llama al personaje principal azul de Sonic?",
            "¿Cuantos huesos tiene aproximadamente el cuerpo humano adulto?",
            "¿En que pais se encuentra la Torre Eiffel?",
            "¿Que superhéroe es conocido como el Hombre de Hierro?",
            "¿Que consola fabrica Nintendo?",
            "¿Que gas necesitan las plantas para hacer la fotosintesis?"
        };

        String[][] opciones = {
            {"1. Tierra", "2. Saturno", "3. Jupiter", "4. Marte"},
            {"1. Super Mario Bros.", "2. Zelda", "3. Minecraft", "4. FIFA"},
            {"1. Peter Parker", "2. Bruce Wayne", "3. Clark Kent", "4. Steve Rogers"},
            {"1. 5", "2. 6", "3. 7", "4. 8"},
            {"1. Violin", "2. Piano", "3. Trompeta", "4. Tambor"},
            {"1. Pokemon", "2. Fortnite", "3. Roblox", "4. Pac-Man"},
            {"1. Harina", "2. Miel", "3. Chocolate", "4. Queso"},
            {"1. Mjolnir", "2. Stormbreaker", "3. Escudo", "4. Lanza"},
            {"1. America", "2. Europa", "3. Africa", "4. Oceania"},
            {"1. Cafe", "2. Refresco", "3. Zumo", "4. Agua"},
            {"1. Sonic", "2. Crash", "3. Link", "4. Pikachu"},
            {"1. 106", "2. 150", "3. 206", "4. 300"},
            {"1. Italia", "2. Francia", "3. España", "4. Alemania"},
            {"1. Iron Man", "2. Hulk", "3. Thor", "4. Hawkeye"},
            {"1. Switch", "2. Xbox", "3. PlayStation", "4. Mega Drive"},
            {"1. Oxigeno", "2. Nitrogeno", "3. Dioxido de carbono", "4. Helio"}
        };
        int[] respuestasCorrectas = {3, 1, 1, 3, 2, 1, 1, 1, 3, 1, 1, 3, 2, 1, 1, 3};
        int[] indices = new int[preguntas.length];
        

        

        
