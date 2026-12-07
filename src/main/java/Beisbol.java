import java.util.Random;

public class Beisbol extends DeporteDeBalon{

    private Random random = new Random();

    public Beisbol(){
        super("Beísbol");
    }

    @Override
    public void competir(String pais1, String pais2){
        presentarCompeticion(pais1, pais2);
        reiniciarMarcador();
        mostrarMarcador(pais1, pais2);

        for (int turno = 1; turno <= 8; turno++){
            int participante = random.nextInt(2) + 1;
            String pais = (participante == 1) ? pais1 : pais2;
            int suceso = random.nextInt(3);

            System.out.println("Turno " + turno);
            if (suceso == 0){
                System.out.println(pais + " batea y completa una carrera. ¡+1!");
                anotar(participante, 1);
            } else if (suceso == 1) {
                System.out.println(pais + " hace un bateo fallido... ¡el bate solo mueve el aire!");
            }else {
                System.out.println(pais + " batea, pero ¡la pelota es atrapada!");
            }
            mostrarMarcador(pais1, pais2);
            pausa();
        }
        mostrarResultado(pais1, pais2);
    }

}
