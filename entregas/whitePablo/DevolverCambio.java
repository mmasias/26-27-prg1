import java.util.Scanner;

class DevolverCambio {
    public static void main(String[] args) {

        final int BILLETE_CIEN = 100;
        final int BILLETE_CINCUENTA = 50;
        final int BILLETE_VEINTE = 20;
        final int BILLETE_DIEZ = 10;
        final int BILLETE_CINCO = 5;
        final int MONEDA_DOS = 2;
        final int MONEDA_UNO = 1;

        Scanner entrada = new Scanner(System.in);

        System.out.println("¿Cuántos euros debe pagar?");
        int importe = entrada.nextInt();
        System.out.println();

        System.out.println("¿Con cuántos euros paga?");
        int pagado = entrada.nextInt();
        System.out.println();

        int pendiente = pagado - importe;

        int billetesDeCien = pendiente / BILLETE_CIEN;
        pendiente = pendiente % BILLETE_CIEN;

        int billetesDeCincuenta = pendiente / BILLETE_CINCUENTA;
        pendiente = pendiente % BILLETE_CINCUENTA;

        int billetesDeVeinte = pendiente / BILLETE_VEINTE;
        pendiente = pendiente % BILLETE_VEINTE;

        int billetesDeDiez = pendiente / BILLETE_DIEZ;
        pendiente = pendiente % BILLETE_DIEZ;

        int billetesDeCinco = pendiente / BILLETE_CINCO;
        pendiente = pendiente % BILLETE_CINCO;

        int monedasDeDos = pendiente / MONEDA_DOS;
        pendiente = pendiente % MONEDA_DOS;

        int monedasDeUno = pendiente / MONEDA_UNO;

        System.out.println(billetesDeCien + " billete(s) de " + BILLETE_CIEN + " €");
        System.out.println(billetesDeCincuenta + " billete(s) de " + BILLETE_CINCUENTA + " €");
        System.out.println(billetesDeVeinte + " billete(s) de " + BILLETE_VEINTE + " €");
        System.out.println(billetesDeDiez + " billete(s) de " + BILLETE_DIEZ + " €");
        System.out.println(billetesDeCinco + " billete(s) de " + BILLETE_CINCO + " €");
        System.out.println(monedasDeDos + " moneda(s) de " + MONEDA_DOS + " €");
        System.out.println(monedasDeUno + " moneda(s) de " + MONEDA_UNO + " €");

        entrada.close();
    }
}