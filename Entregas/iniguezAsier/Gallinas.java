package entregas.iniguezAsier;

import java.util.Scanner;

public class Gallinas {

	public static void main(String[] args) {
		int[][] mundo = {
				{ 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
				{ 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
				{ 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
				{ 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
				{ 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
				{ 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
				{ 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
				{ 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
				{ 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
				{ 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
				{ 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
				{ 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
				{ 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
				{ 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
		};

		String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };
		int filaCampesino = 7;
		int columnaCampesino = 11;
		int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };
		boolean[] libres = { true, true, true, true, true };
		int turnos = 0;
		boolean abandonada = false;

		int[][] bocas = encontrarBocas(mundo);
		Scanner entrada = new Scanner(System.in);

		while (contarLibres(libres) > 0) {
			dibujar(mundo, mosaicos, filaCampesino, columnaCampesino, gallinas, libres, turnos);
			System.out.print("Movimiento (W/A/S/D, Q para salir): ");
			String linea = entrada.nextLine();
			char tecla = linea.isEmpty() ? '\0' : Character.toLowerCase(linea.charAt(0));

			if (tecla == 'q') {
				abandonada = true;
				break;
			}

			int nuevaFila = filaCampesino;
			int nuevaColumna = columnaCampesino;
			switch (tecla) {
				case 'w': nuevaFila--; break;
				case 'a': nuevaColumna--; break;
				case 's': nuevaFila++; break;
				case 'd': nuevaColumna++; break;
				default: break;
			}

			if (mundo[nuevaFila][nuevaColumna] == 0 || mundo[nuevaFila][nuevaColumna] == 4) {
				filaCampesino = nuevaFila;
				columnaCampesino = nuevaColumna;
				for (int i = 0; i < gallinas.length; i++) {
					if (libres[i] && gallinas[i][0] == filaCampesino && gallinas[i][1] == columnaCampesino) {
						libres[i] = false;
					}
				}
			}

			turnos++;
			for (int i = 0; i < gallinas.length; i++) {
				if (!libres[i]) {
					continue;
				}

				int movimiento = (int) (Math.random() * 5);
				int filaDestino = gallinas[i][0];
				int columnaDestino = gallinas[i][1];
				switch (movimiento) {
					case 0: filaDestino--; break;
					case 1: filaDestino++; break;
					case 2: columnaDestino--; break;
					case 3: columnaDestino++; break;
					default: break;
				}

				int terreno = mundo[filaDestino][columnaDestino];
				if (terreno != 0 && terreno != 3 && terreno != 4) {
					continue;
				}
				if ((filaDestino == filaCampesino && columnaDestino == columnaCampesino)
						|| hayGallina(gallinas, libres, i, filaDestino, columnaDestino)) {
					continue;
				}

				if (terreno == 4) {
                }
            }
        }
    }