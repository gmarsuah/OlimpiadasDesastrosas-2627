
public class Esgrima extends DeporteDeCombate {
    public Esgrima() {
        super("Esgrima");
    }
    @Override
    public void competir(String pais1, String pais2) {
        System.out.println("\n=== ESGRIMA ===");
        System.out.println(pais1 + " contra " + pais2);
        reiniciarMarcador();
        for (int turno = 1; turno <= 8; turno++) {

            int participante = random.nextInt(2) + 1;
            int evento = random.nextInt(3);
            String pais;

            if (participante == 1) {
                pais = pais1;
            } else {
                pais = pais2;
            }
            System.out.println("\nTurno " + turno + ": " + pais);

            if (evento == 0) {
                System.out.println("Tocado: +1 punto");
                anotar(participante, 1);
            } else if (evento == 1) {
                System.out.println("Parada: 0 puntos");
            } else {
                System.out.println("Ataque fallido: 0 puntos");
            }
            mostrarMarcador(pais1, pais2);
            pausa();
        }
        mostrarResultado(pais1, pais2);
    }
}
