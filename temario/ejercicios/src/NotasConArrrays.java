import java.util.Scanner;
class NotasConArrrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el número de notas: ");
        int NumNotas;
        boolean NotasValidas = false;

        do{
        NumNotas = sc.nextInt();
        if(NumNotas <= 0){
            System.out.println("numero de notas no valido");
        } else {
            NotasValidas = true;
        }
        }while(!NotasValidas);
        double[] Notas = new double[NumNotas];
        for(int i = 0; i < NumNotas; i++ ){
            System.out.print("Introduce la nota número " + (i + 1) + ": ");
            Notas[i] = sc.nextDouble();
        }
        int Aprobados = 0;
        double SumNotas = 0;
        for(int j = 0; j < Notas.length; j++){
            if (Notas[j] > 5){
                Aprobados++;
            }
            SumNotas = SumNotas+ Notas[j];
        }   
        System.out.println("Tu media es: " + (SumNotas / Notas.length ));
        System.out.println("Has aprobado " + Aprobados + " asignaturas, has suspendido " + (Notas.length - Aprobados) + " asignaturas");
    
    }
}
