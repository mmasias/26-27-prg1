package entregas;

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
