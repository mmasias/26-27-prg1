
import java.util.Scanner;

public class Examen {

    private static final int MAX_CHINCHETAS = 5;

    private static final int RADIO_VISTA = 5;

    private static Chincheta[] chinchetas =
            new Chincheta[MAX_CHINCHETAS];

    private static int numeroChinchetas = 0;

    private static int siguienteChincheta = 0;

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        boolean salir = false;

        while (!salir) {

            limpiarPantalla();

            dibujarVista();

            mostrarEstado();

            System.out.print(
                "WASD mover · P chincheta · N siguiente · Q salir > "
            );

            String entrada = teclado.nextLine().toUpperCase();

            if (entrada.length() == 1) {

                char tecla = entrada.charAt(0);

                switch (tecla) {

                    case 'W':
                        moverCursor(-1, 0);
                        break;

                    case 'A':
                        moverCursor(0, -1);
                        break;

                    case 'S':
                        moverCursor(1, 0);
                        break;

                    case 'D':
                        moverCursor(0, 1);
                        break;

                    case 'P':
                        gestionarChincheta();
                        break;

                    case 'N':
                        irSiguienteChincheta();
                        break;

                    case 'Q':
                        salir = true;
                        break;

                    default:
                        break;
                }
            }
        }

        teclado.close();
    }
    private static void moverCursor(int desplazamientoFila,
                                    int desplazamientoColumna) {

        int nuevaFila = filaCursor + desplazamientoFila;

        int nuevaColumna = columnaCursor
                           + desplazamientoColumna;

        if (nuevaFila >= 5 && nuevaFila <= 34
                && nuevaColumna >= 5 && nuevaColumna <= 74) {

            filaCursor = nuevaFila;

            columnaCursor = nuevaColumna;
        }
    }
    private static void dibujarVista() {

        for (int fila = filaCursor - RADIO_VISTA;
             fila <= filaCursor + RADIO_VISTA;
             fila++) {

            for (int columna = columnaCursor - RADIO_VISTA;
                 columna <= columnaCursor + RADIO_VISTA;
                 columna++) {

                if (fila == filaCursor
                        && columna == columnaCursor) {

                    System.out.print("<O>");

                } else if (buscarChincheta(fila, columna) != -1) {

                    System.out.print("(P)");

                } else {

                    int terreno = mundo[fila][columna];

                    System.out.print(mosaicos[terreno]);
                }
            }

            System.out.println();
        }
    }
    private static int buscarChincheta(int fila, int columna) {

        for (int i = 0; i < numeroChinchetas; i++) {

            if (chinchetas[i].estaEn(fila, columna)) {

                return i;
            }
        }

        return -1;
    }
    private static void gestionarChincheta() {

        int posicion = buscarChincheta(
                filaCursor, columnaCursor);

        if (posicion != -1) {

            eliminarChincheta(posicion);

        } else if (numeroChinchetas < MAX_CHINCHETAS) {

            chinchetas[numeroChinchetas] =
                    new Chincheta(filaCursor, columnaCursor);

            numeroChinchetas++;
        }
    }
    private static void eliminarChincheta(int posicion) {

        for (int i = posicion;
             i < numeroChinchetas - 1;
             i++) {

            chinchetas[i] = chinchetas[i + 1];
        }

        numeroChinchetas--;

        chinchetas[numeroChinchetas] = null;

        siguienteChincheta = 0;
    }
    private static void irSiguienteChincheta() {

        if (numeroChinchetas > 0) {

            filaCursor =
                    chinchetas[siguienteChincheta].getFila();

            columnaCursor =
                    chinchetas[siguienteChincheta].getColumna();

            siguienteChincheta =
                    (siguienteChincheta + 1) % numeroChinchetas;
        }
    }
    private static boolean estaEnVista(Chincheta chincheta) {

        return Math.abs(chincheta.getFila() - filaCursor)
                    <= RADIO_VISTA
                && Math.abs(chincheta.getColumna() - columnaCursor)
                    <= RADIO_VISTA;
    }
    private static int contarChinchetasFuera() {

        int fuera = 0;

        for (int i = 0; i < numeroChinchetas; i++) {

            if (!estaEnVista(chinchetas[i])) {

                fuera++;
            }
        }

        return fuera;
    }
    private static void mostrarEstado() {

        System.out.println(
            "Posición (" + filaCursor + ", "
            + columnaCursor + ")"
            + " | Chinchetas: " + numeroChinchetas
            + "/" + MAX_CHINCHETAS
            + " | Fuera de la vista: "
            + contarChinchetasFuera()
        );
    }
}
