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
}
