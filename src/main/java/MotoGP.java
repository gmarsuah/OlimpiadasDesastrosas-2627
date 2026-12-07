public class MotoGP extends DeportesDeMotor{

    public MotoGP (){
        super("MotoGP");
    }

    @Override
    public void competir(String pais1, String pais2){
        int accionNro = 0;
        presentarCompeticion(pais1, pais2);
        System.out.println("Ambos países compiten por llegar primero (el tiempo más corto gana).");
        System.out.println();

        for(int i = 0; accionNro < 3; i++){
            accionNro++;
            if(accionNro == 1){
                System.out.println(pais1 + " adelanta a " + pais2 + ".");
                System.out.println(pais2 + " adelanta a " + pais1 + ".");
            }

            if(accionNro == 2){
                System.out.println(pais1 + " derrapa.");
                System.out.println(pais2 + " también derrapa.");
            }

            if(accionNro == 3){
                System.out.println(pais1 + " realiza una curva limpia.");
                System.out.println(pais2 + " también realiza una curva limpia.");
            }
            pausa();
        }

        System.out.println();
        double marca1 = registrarMarca(pais1,95, 125);
        double marca2 = registrarMarca(pais2,95, 125);

        mostrarMarcas(pais1, pais2, "segundos", marca1, marca2);

        mostrarResultado(pais1, pais2, marca1, marca2, "segundos", true);
    }
}
