package entregas.iniguezAsier;

import java.util.Scanner;

public class Gallinas {
	private static final int FILAS = 14;
	private static final int COLUMNAS = 22;
	private static final int[][] mundo = new int[FILAS][COLUMNAS];
	private static final int[][] gallinas = {
		{2, 4}, {3, 17}, {7, 9}, {10, 5}, {11, 18}
	};
	private static final boolean[] gallinaLibre = {true, true, true, true, true};
	private static int filaCampesino = 1;
	private static int columnaCampesino = 1;
	private static int capturadas;
	private static int turno;

	public static void main(String[] args) {
		prepararMundo();
		Scanner entrada = new Scanner(System.in);
		boolean abandonada = false;

		while (capturadas < gallinas.length) {
			dibujar();
			String linea = entrada.nextLine();
			char tecla = linea.isEmpty() ? '\0' : Character.toUpperCase(linea.charAt(0));
			if (tecla == 'Q') {
				abandonada = true;
				break;
			}
			moverCampesino(tecla);
			turno++;
			if (capturadas < gallinas.length) {
				moverGallinas();
			}
		}

		dibujar();
		if (abandonada) {
			System.out.println("Partida abandonada.");
		} else {
			System.out.println("Todas las gallinas capturadas en " + turno + " turnos.");
		}
	}

	private static void prepararMundo() {
		for (int fila = 0; fila < FILAS; fila++) {
			for (int columna = 0; columna < COLUMNAS; columna++) {
				if (fila == 0 || fila == FILAS - 1 || columna == 0 || columna == COLUMNAS - 1) {
					mundo[fila][columna] = 1;
				}
			}
		}
		mundo[4][4] = 2;
		mundo[4][5] = 2;
		mundo[8][14] = 3;
		mundo[8][15] = 3;
		mundo[2][10] = 4;
		mundo[11][10] = 4;
	}

	private static void dibujar() {
		String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};
		for (int fila = 0; fila < FILAS; fila++) {
			for (int columna = 0; columna < COLUMNAS; columna++) {
				if (fila == filaCampesino && columna == columnaCampesino) {
					System.out.print("_O_");
				} else if (gallinaEn(fila, columna) != -1) {
					System.out.print(" G ");
				} else {
					System.out.print(mosaicos[mundo[fila][columna]]);
				}
			}
			System.out.println();
		}
		System.out.println("Turno " + turno + " | Gallinas capturadas: " + capturadas + "/5");
	}

	private static void moverCampesino(char tecla) {
		int nuevaFila = filaCampesino;
		int nuevaColumna = columnaCampesino;
		switch (tecla) {
			case 'W': nuevaFila--; break;
			case 'A': nuevaColumna--; break;
			case 'S': nuevaFila++; break;
			case 'D': nuevaColumna++; break;
			default: return;
		}

		if (mundo[nuevaFila][nuevaColumna] == 0 || mundo[nuevaFila][nuevaColumna] == 4) {
			filaCampesino = nuevaFila;
			columnaCampesino = nuevaColumna;
			int gallina = gallinaEn(filaCampesino, columnaCampesino);
			if (gallina != -1) {
				gallinaLibre[gallina] = false;
				capturadas++;
			}
		}
	}

	private static void moverGallinas() {
		int[] cambioFila = {-1, 1, 0, 0, 0};
		int[] cambioColumna = {0, 0, -1, 1, 0};
		int[] bocas = buscarBocas();

		for (int i = 0; i < gallinas.length; i++) {
			if (!gallinaLibre[i]) {
				continue;
			}

			int opcion = (int) (Math.random() * 5);
			int nuevaFila = gallinas[i][0] + cambioFila[opcion];
			int nuevaColumna = gallinas[i][1] + cambioColumna[opcion];
			int terreno = mundo[nuevaFila][nuevaColumna];
			if (terreno != 0 && terreno != 3 && terreno != 4) {
				continue;
			}
			if (nuevaFila == filaCampesino && nuevaColumna == columnaCampesino) {
				continue;
			}
			if (gallinaEn(nuevaFila, nuevaColumna, i) != -1) {
				continue;
			}

			if (terreno == 4) {
				int otraFila = nuevaFila == bocas[0] && nuevaColumna == bocas[1] ? bocas[2] : bocas[0];
				int otraColumna = nuevaFila == bocas[0] && nuevaColumna == bocas[1] ? bocas[3] : bocas[1];
				if (!(otraFila == filaCampesino && otraColumna == columnaCampesino)
						&& gallinaEn(otraFila, otraColumna, i) == -1) {
					nuevaFila = otraFila;
					nuevaColumna = otraColumna;
				}
			}
			gallinas[i][0] = nuevaFila;
			gallinas[i][1] = nuevaColumna;
		}
	}

	private static int[] buscarBocas() {
		int[] bocas = new int[4];
		int encontradas = 0;
		for (int fila = 0; fila < FILAS; fila++) {
			for (int columna = 0; columna < COLUMNAS; columna++) {
				if (mundo[fila][columna] == 4) {
					bocas[encontradas * 2] = fila;
					bocas[encontradas * 2 + 1] = columna;
					encontradas++;
				}
			}
		}
		return bocas;
	}

	private static int gallinaEn(int fila, int columna) {
		return gallinaEn(fila, columna, -1);
	}

	private static int gallinaEn(int fila, int columna, int ignorar) {
		for (int i = 0; i < gallinas.length; i++) {
			if (i != ignorar && gallinaLibre[i]
					&& gallinas[i][0] == fila && gallinas[i][1] == columna) {
				return i;
			}
		}
		return -1;
	}
}