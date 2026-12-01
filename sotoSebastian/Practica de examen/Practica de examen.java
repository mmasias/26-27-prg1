import java.util.Scanner;


public class PracticaDeExamen {
    public static void main(String[] args) { 
        System.out.println("Examen parcial PRG1");
    
    final int MAYORIA_EDAD = 18; 
    final int EDAD_MINIMA = 17; 

    final int EDAD_MAXIMA = 70; 
    
    final int MIN_ASIGNATURAS = 1;
    final int MAX_ASIGNATURAS = 10; 
    final int NOTA_MINIMA = 0; 
    final int NOTA_MAXIMA = 10;
    final int NOTA_APROBADO = 5;
    final int NOTA_MINIMA_PROMOCION = 4;    
        Scanner teclado = new Scanner (System.in); 

        System.out.println("ExamenParcial PRG1"); 
        int edad; 
        boolean edadValida;
        do {
            System.out.print ("Edad del alumno: ");
            edad = teclado.nextInt();
            edadValida = edad >= EDAD_MINIMA && edad <= EDAD_MAXIMA;     
        } while (!edadValida); 
        if (edad >= MAYORIA_EDAD) {
            System.out.println("El alumno es mayor de edad"); 
        } else {
            System.out.println("Es menor de edad"); 
        }
        int numAsignaturas; 
        boolean asignaturasValidas; 
        do {
            System.out.println ("Número de asignaturas: ");
            numAsignaturas = teclado.nextInt();
            asignaturasValidas = numAsignaturas >= MIN_ASIGNATURAS && numAsignaturas <= MAX_ASIGNATURAS && numAsignaturas <= MAX_ASIGNATURAS; }
     while (!asignaturasValidas); 

     int sumaNotas = 0; 
     int aprobadas = 0; 
     int notaMasAlta = NOTA_MINIMA;
     int notaMasBaja = NOTA_MAXIMA;

     for (int i = 1; i <= numAsignaturas; i++) {
        int nota; 
        boolean notaValida; 
        do {
            System.out.println("Nota de la asignatura: " + i + ": ");
            nota = teclado.nextInt(); 
            notaValida = nota >= NOTA_MINIMA && nota <= NOTA_MAXIMA;
        } while (!notaValida); 

        sumaNotas = sumaNotas + nota;
        if (nota>= NOTA_APROBADO) {
            aprobadas = aprobadas + 1; 
        } 
        if (nota > notaMasAlta) {
            notaMasAlta = nota; 
        }
        if (nota < notaMasBaja) {
            notaMasBaja = nota;}

     }
        


    double media = (double) sumaNotas / numAsignaturas; 
    System.out.println("Media: " + media); 

    System.out.println("Número de asignaturas aprobadas: " + aprobadas);
    int suspensas = numAsignaturas - aprobadas; 
    System.out.println("Asignaturas suspensas: " + suspensas); 
    System.out.println("Nota más alta: " + notaMasAlta); 
    System.out.println("Nota más baja: " + notaMasBaja);

    boolean promociona = media >= NOTA_APROBADO && notaMasBaja >= NOTA_MINIMA_PROMOCION;
    if (promociona) {
        System.out.println("Promociona el curso");
    } else {
        System.out.println("Recupera"); 
    }
    teclado.close();

}
}