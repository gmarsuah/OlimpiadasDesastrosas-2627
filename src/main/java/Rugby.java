import java.util.Random;

public class Rugby extends DeporteDeBalon {

    private Random random = new Random();

    public Rugby() { super("Rugby"); }

    @Override
    public void competir(String pais1, String pais2) {

        String paisAtaca;

        presentarCompeticion(pais1, pais2);
        reiniciarMarcador();

        for(int turno = 1; turno <=8; turno++) {

            int participante = random.nextInt(2) + 1;

            if(participante == 1) {
                paisAtaca = pais1;
            } else {
                paisAtaca = pais2;
            }

            int acontecimiento = random.nextInt(3);

            mostrarDatos(turno, paisAtaca);
            if (acontecimiento == 0) {
                System.out.println("Resultado del Ataque: Ensayo (+5 puntos)");
                anotar(participante, 5);
            } else if (acontecimiento == 1) {
                System.out.println("Resultado del Ataque: Avance Detenido (0 puntos)");
            } else {
                System.out.println("Resultado del Ataque: Pérdida del Balón (0 puntos)");
            }

        mostrarMarcador(pais1, pais2);
        pausa();
        }

        mostrarResultado(pais1, pais2);
    }

        private void mostrarDatos(int turno, String paisAtaca) {
            System.out.println("");
            System.out.println("Turno: " + turno);
            System.out.println("Equipo Atacante: " + paisAtaca);
        }

}