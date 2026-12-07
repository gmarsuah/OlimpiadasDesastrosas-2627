import java.util.Locale;

public class Formula1 extends DeportesDeMotor{

    public Formula1(){super("Fórmula 1");}



    @Override
    public void competir(String pais1, String pais2){

        int numeroVueltas = 5;
        double tiempoTotal1 = 0;
        double tiempoTotal2 = 0;
        int liderAnterior = 0; // 0 = empate/inicio, 1 = pais1, 2 = pais2


        presentarCompeticion(pais1, pais2);

        System.out.println("\nSe realizarán " + numeroVueltas + " vueltas a la pista.\n" +
                "Gana el equipo que llegue antes a la meta al finalizar. \n");

        for(int i=1; i <= numeroVueltas; i++){

            System.out.println("\n---RECORRIDO " + i + "---\n");

            double marca1 = registrarMarca(pais1, 90, 120);
            double marca2 = registrarMarca(pais2, 90, 120);

            mostrarMarcas(pais1, pais2, "segundos", marca1, marca2);

            tiempoTotal1 += marca1;
            tiempoTotal2 += marca2;

            int liderActual; // 0 = empate/inicio, 1 = pais1, 2 = pais2

            if(tiempoTotal1 < tiempoTotal2){
                liderActual = 1;

            }else if (tiempoTotal1 > tiempoTotal2){
                liderActual = 2;

            }else{
                liderActual = 0;
            }

            //Vemos si hubo adelantamiento
            if(i > 1 && liderActual != 0  && liderAnterior != 0 && liderActual != liderAnterior){

                String quienAdelanta = (liderActual == 1)? pais1 : pais2;

                System.out.println("¡ADELANTAMIENTOOO " + quienAdelanta + " adelanta a su rival\n");
            }

            // Mostramos estado actual de la carrera

            if(liderActual == 0){
                System.out.println("Tras el recorrido " + i + " van empatados");
            }else {
                String nombreLider;
                if(liderActual == 1){
                    nombreLider = pais1;
                    System.out.println("Tras el recorrido " + i + " va delante " + nombreLider);
                }else{
                    nombreLider = pais2;
                    System.out.println("Tras el recorrido " + i + " va delante " + nombreLider);
                }
            }

            liderActual = liderAnterior;

            pausa();

        }

        // Redondeamos los totales a 2 decimales para limpiar la suma de doubles
        tiempoTotal1 = Double.parseDouble(String.format(Locale.US, "%.2f", tiempoTotal1));
        tiempoTotal2 = Double.parseDouble(String.format(Locale.US, "%.2f", tiempoTotal2));

        pausa();
        pausa();

        mostrarResultado(pais1, pais2, tiempoTotal1, tiempoTotal2, "segundos", true);
    }
}

