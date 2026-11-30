import java.util.Scanner;
public class SalaCine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] Sala = {" L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L ", " L "};

        
        String Reservada = " R ";
        String Libre = (" L ");
        boolean salir = false;
        do{
            for(int i = 0; i < Sala.length; i++){
                System.out.print(Sala[i]);
            }
            System.out.println();
            System.out.println("Que quieres hacer?");
            System.out.println("1. Reservar butaca");
            System.out.println("2. Cancelar reserva");
            System.out.println("3. Reservas varias butacas juntas");
            System.out.println("4. Salir");
            int Opcion = sc.nextInt();
            if (Opcion == 1){
                System.out.print("Que numero de butaca quieres reservar: ");
                int ButacaReserva = sc.nextInt();
                if (ButacaReserva <= Sala.length && ButacaReserva >= 1){
                    Sala[ButacaReserva - 1] = Reservada;
                }else{
                    System.out.println("Solo hay 20 butacas");
                }
            }else if(Opcion == 2){
                System.out.println("De que butaca quieres cancelar la reserva?");
                int ButacaCancelar = sc.nextInt();
                if (ButacaCancelar >= 1 && ButacaCancelar <= Sala.length && Sala[ButacaCancelar - 1].equals(Reservada)){
                    Sala[ButacaCancelar - 1] = Libre;
                }else if (ButacaCancelar < 1 || ButacaCancelar > Sala.length){
                    System.out.println("Solo hay 20 butacas (1-20)");
                }else{
                    System.out.println("Esta butaca no esta reservada");
                }
            }else if(Opcion == 3){
                System.out.println("Introduce la primera butaca que quieres reservar");
                int BInicial = sc.nextInt();
                System.out.println("Introduce la ultima butaca a reservar");
                int BFinal = sc.nextInt();
                if (BInicial <= Sala.length && BInicial >= 1 && BFinal <= Sala.length && BFinal >= 1){
                    for(int j = BInicial; j < BFinal + 1; j++){
                        Sala[j - 1] = Reservada;
                    }
                }else{
                    System.out.println("Solo hay 20 butacas (1-20)");
                }
            }else if (Opcion == 4){
                salir = true;
            }
        }while(!salir);
    }
}
