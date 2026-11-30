public class Baloncesto extends DeporteDeBalon {

    public Baloncesto() {
        super("Baloncesto");
    }

    @Override
    public void competir(String pais1, String pais2) {

        final int TURNOS = 8;

        // 1. Presentación de la competición
        presentarCompeticion(pais1, pais2);

        // 2. Preparación: el marcador empieza a cero
        reiniciarMarcador();
        mostrarMarcador(pais1, pais2);

        // 3. Simulación de los turnos
        for (int turno = 1; turno <= TURNOS; turno++) {
            System.out.println("\nTurno " + turno);
            jugarTurno(pais1, pais2);
            pausa();
        }

        // 4. Resultado final
        mostrarResultado(pais1, pais2);
    }

    private void jugarTurno(String pais1, String pais2) {

        int participante = (int) (Math.random() * 2) + 1;

        String pais;
        if (participante == 1) {
            pais = pais1;
        } else {
            pais = pais2;
        }

        // Lo mismo para los acontecimientos, pero con 3 posibilidades
        int acontecimiento = (int) (Math.random() * 3) + 1;

        switch (acontecimiento) {
            case 1:
                canasta(participante, pais, pais1, pais2);
                break;
            case 2:
                lanzamientoFallado(pais);
                break;
            case 3:
                perdidaDeBalon(pais);
                break;
        }
    }

    private void canasta(int participante, String pais, String pais1, String pais2) {
        System.out.println(pais + " consigue una canasta de 2 puntos.");
        anotar(participante, 2);
        mostrarMarcador(pais1, pais2);
    }

    private void lanzamientoFallado(String pais) {
        System.out.println(pais + " lanza a canasta... ¡y el balón sale rebotado hacia la grada!");
    }

    private void perdidaDeBalon(String pais) {
        System.out.println(pais + " pierde el balón, se le ha escapado de las manos.");
    }
}
