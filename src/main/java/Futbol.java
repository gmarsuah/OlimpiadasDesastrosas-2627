import java.util.Random;
public class Futbol extends DeporteDeBalon {
    Random random = new Random();

    public Futbol(){
        super("futbol",0,0);
    }
    @Override
            public void competir(String pais1,String pais2){
        presentarCompeticion(pais1,pais2);
        reiniciarMarcador();
        System.out.println("Empieza el partido");
        mostrarMarcador(pais1,pais2);

        for (int turno = 1 ; turno <= 4 ; turno++){
            String paisElegido;

            if (random.nextBoolean()) {
                paisElegido = pais1;
            } else {
                paisElegido = pais2;
            }
            int evento = random.nextInt(3) + 1;

            if (evento == 1){
                anotar(paisElegido,1,pais1);
                System.out.println("Ha marcado el equipo de " + paisElegido);
                mostrarMarcador(pais1,pais2);
            } else if (evento == 2 ) {
                System.out.println("El pase del equipo de " + paisElegido+" ha sido interceptado");
            } else
                System.out.println(paisElegido + " ha fallado un tiro a puerta");


        }
        System.out.println("Acaba la primera parte");
        mostrarMarcador(pais1,pais2);
        System.out.println("Empieza la segunda mitad");
        for (int turno = 1 ; turno <= 4 ; turno++){
            String paisElegido;

            if (random.nextBoolean()) {
                paisElegido = pais1;
            } else {
                paisElegido = pais2;
            }
            int evento = random.nextInt(3) + 1;

            if (evento == 1){
                anotar(paisElegido,1,pais1);
                System.out.println("Ha marcado el equipo de " + paisElegido);
                mostrarMarcador(pais1,pais2);
            } else if (evento == 2 ) {
                System.out.println("El pase del equipo de " + paisElegido+" ha sido interceptado");
            } else
                System.out.println(paisElegido + " ha fallado un tiro a puerta");


        }
        mostrarResultado(pais1,pais2);
    }

}
