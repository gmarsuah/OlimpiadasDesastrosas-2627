import java.util.Random;

public class HockeySobreHierba extends DeporteDeBalon {

    private static final int TURNOS = 8;
    private Random random;

    public HockeySobreHierba() {
        super("Hockey sobre hierba");
        random = new Random();
    }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        reiniciarMarcador();
        mostrarMarcador(pais1, pais2);

        for (int turno = 1; turno <= TURNOS; turno++) {
            System.out.println("\nTurno " + turno);
            int participante = random.nextInt(2) + 1;
            String pais = (participante == 1) ? pais1 : pais2;
            String rival = (participante == 1) ? pais2 : pais1;

            jugarAcontecimiento(participante, pais, rival, pais1, pais2);
            pausa();
        }

        mostrarResultado(pais1, pais2);
    }

    private void jugarAcontecimiento(int participante, String pais, String rival,
                                     String pais1, String pais2) {
        int acontecimiento = random.nextInt(3);
        switch (acontecimiento) {
            case 0:
                System.out.println(pais + " dispara con el stick... ¡GOL!");
                anotar(participante, 1);
                mostrarMarcador(pais1, pais2);
                break;
            case 1:
                System.out.println(pais + " dispara con el stick... ¡desviado! La bola acaba en el campo de al lado.");
                break;
            default:
                System.out.println(pais + " ataca, pero " + rival + " intercepta la bola.");
                break;
        }
    }
}
