import java.util.Scanner;
public class ExamenParcial2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Examen parcial PRG1");
        boolean edadvalida = false;
        int edad = 0;
        do{
        System.out.println("Introduzca su edad: ");
        edad = sc.nextInt();
        if (edad < 70 && edad > 0){
            edadvalida = true;
        }
        }while(!edadvalida);
            if(edad < 18){
                System.out.println("Eres menor de edad");
            }else{
                System.out.println("Eres mayor de edad");
        }
        System.out.println("En cuantas asignaturas te matriculas: ");
        boolean opcionvalida = false;
        int asignaturas;
        do{
        asignaturas = sc.nextInt();
            if (asignaturas < 10 && asignaturas > 0){
                opcionvalida = true;
            }
        }while(!opcionvalida);        
        double nota;
        double sumnotas = 0;
        int aprobadas = 0;
        int notaprob = 5;
        boolean notavalida = false;
        double notaalta = 0, notabaja = 10;
            for (int notas = 0; notas < asignaturas; notas++){
                do{
                    System.out.println("introduce la nota nº " + (notas + 1));
                    nota = sc.nextDouble();
                    if (nota < 10 && nota > 0){
                        notavalida = true; 
                    }
                }while(!notavalida);
                sumnotas = sumnotas + nota;
                if (nota < notabaja){
                    notabaja = nota;
                }
                if (nota > notaalta){
                    notaalta = nota;
                }
                if (notas > notaprob){
                    aprobadas++;
                }
               
               
            }
            System.out.println("La media es: " + (sumnotas / asignaturas));
            System.out.println("has aprobado " + aprobadas + " asignaturas");
            System.out.println("Has suspendido " + (asignaturas - aprobadas) + " asignaturas");
            System.out.println("La nota mas baja es" + notabaja);
            System.out.println("La nota mas alta es " + notaalta);
            if ((sumnotas/asignaturas) > notaprob){
                System.out.println("Promociona");
            }else{
                System.out.println("no promociona");
            }
        }
}
