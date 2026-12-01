class ViajeDeMarcoBase {
    public static void main(String[] args) {
     final int VELOCIDAD_MAX = 15;
        final int VELOCIDAD_MIN = 10;
        final int HORAS_MAX = 10;
        final int HORAS_MIN = 8;    
    final double PROBABILIDAD_LLUVIA_FUERTE = 0.10;
    final double PROBABILIDAD_LLUVIA_NORMAL = 0.30;
    final double REDUCCION_VELOCIDAD_LLUVIA_FUERTE = 0.75;
    final double REDUCCION_VELOCIDAD_LLUVIA_NORMAL = 0.25;
    final double PROBABILIDAD_MONO_CANSADO = 0.25;
    final double PROBABILIDAD_MONO_ESCAPA = 0.15;
    final double REDUCCION_VELOCIDAD_MONO_CANSADO = 0.
10;
    final double REDUCCION_TIEMPO_MONO_ESCAPA = 2.0;
    final int DISTANCIA_INICIO = 350;
    final int AVANCE_MADRE_DIA = 80;

    double distanciaFalta = DISTANCIA_INICIO;
    int dia = 0;

    System.out.println("DIARIO DEL VIAJE DE MARCO");
    System.out.println("=============================");

    while (distanciaFalta > 0) {
        System.out.println("Día " + dia);

        double velocidadDia = Math.random() * (VELOCIDAD_MAX - VELOCIDAD_MIN) + VELOCIDAD_MIN;
        double tiempoDia = Math.random() * (HORAS_MAX - HORAS_MIN) + HORAS_MIN;

        boolean monoEscapa;
        if (monoEscapa = Math.random() < PROBABILIDAD_MONO_ESCAPA) {
            tiempoDia -= REDUCCION_TIEMPO_MONO_ESCAPA;
            System.out.println("¡¡Amedio se ha escapado!!");
        }

        double reduccionCulpaMono = 0;