import java.util.Random;
public class Futbol extends DeporteDeBalon {
    Random random = new Random();

    public Futbol(){
        super("futbol");
    }

    @Override
            public void competir(String pais1,String pais2){
        presentarCompeticion(pais1,pais2);
        reiniciarMarcador();
        System.out.println("Empieza el partido");
        mostrarMarcador(pais1,pais2);

        for (int turno = 1 ; turno <= 4 ; turno++){
            int paisElegido;
            String elPais;

            if (random.nextBoolean()) {
                paisElegido = 1;
            } else {
                paisElegido = 2;
            }
            if (paisElegido ==1){
                elPais = pais1;
            }else {
                elPais = pais2;
            }
            int evento = random.nextInt(3) + 1;

            if (evento == 1){
                anotar(paisElegido,1);
                System.out.println("Ha marcado el equipo de " + elPais);
                mostrarMarcador(pais1,pais2);
            } else if (evento == 2 ) {
                System.out.println("El pase del equipo de " + elPais+" ha sido interceptado");
            } else
                System.out.println(elPais + " ha fallado un tiro a puerta");


        }
        System.out.println("Acaba la primera parte");
        mostrarMarcador(pais1,pais2);
        System.out.println("Empieza la segunda mitad");

        for (int turno = 1 ; turno <= 4 ; turno++){
            int paisElegido;
            String elPais;

            if (random.nextBoolean()) {
                paisElegido = 1;
            } else {
                paisElegido = 2;
            }
            if (paisElegido ==1){
                elPais = pais1;
            }else {
                elPais = pais2;
            }
            int evento = random.nextInt(3) + 1;

            if (evento == 1){
                anotar(paisElegido,1);
                System.out.println("Ha marcado el equipo de " + elPais);
                mostrarMarcador(pais1,pais2);
            } else if (evento == 2 ) {
                System.out.println("El pase del equipo de " + elPais+" ha sido interceptado");
            } else
                System.out.println(elPais + " ha fallado un tiro a puerta");


        }
        mostrarResultado(pais1,pais2);
    }

}
