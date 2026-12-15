

public class ExamenTipoTest { 

	public static void main(String[] args) {
		String[] preguntas = {
			"¿Cuántos jugadores tiene un equipo en el campo?",
			"¿Cuánto dura un partido, sin contar el descuento?",
			"¿Qué país ganó el Mundial de 2010?",
			"¿Cómo se llama el torneo europeo de selecciones?",
			"¿Quién es conocido como 'La Pulga'?",
			"¿Cuántos puntos vale una victoria en la liga?",
			"¿Qué jugador puede tocar el balón con las manos en su área?",
			"¿Cómo se llama el lugar desde donde se lanza un penalti?",
			"¿Cuántas partes tiene un partido de fútbol?",
			"¿Qué tarjeta indica la expulsión de un jugador?"
		};
		String[][] respuestas = {
			{"9", "10", "11", "12"},
			{"80 minutos", "90 minutos", "100 minutos", "120 minutos"},
			{"Brasil", "Alemania", "Argentina", "España"},
			{"Copa América", "Eurocopa", "Copa África", "Mundial"},
			{"Lionel Messi", "Cristiano Ronaldo", "Neymar", "Kylian Mbappé"},
			{"1", "2", "3", "4"},
			{"El portero", "El delantero", "El árbitro asistente", "El entrenador"},
			{"El córner", "El centro del campo", "El punto de penalti", "La banda"},
			{"1", "2", "3", "4"},
			{"La amarilla", "La azul", "La verde", "La roja"}
		};
		int[] correctas = {3, 2, 4, 2, 1, 3, 1, 3, 2, 4};
		try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
			int puntos = 0;

			for (int i = 0; i < preguntas.length; i++) {
				System.out.println("\n" + (i + 1) + ". " + preguntas[i]);
				for (int j = 0; j < 4; j++) {
					System.out.println((j + 1) + ". " + respuestas[i][j]);
				}
				System.out.print("Elige una respuesta (1-4): ");
				int respuesta = scanner.nextInt();
				if (respuesta == correctas[i]) {
					puntos++;
					System.out.println("Has respondido bien.");
				} else {
					System.out.println("Has respondido mal.");
				}
			}

			System.out.println("Resultado = " + puntos + "/" + preguntas.length);
		}
	}
}
