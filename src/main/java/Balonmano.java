public class Balonmano extends DeporteDeBalon {

    public Balonmano() {
        super("Balonmano");
    }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        reiniciarMarcador();
        mostrarMarcador(pais1, pais2);

        for (int turno = 1; turno <= 8; turno++) {
            int participante = random.nextInt(2) + 1;
            String pais = (participante == 1) ? pais1 : pais2;
            int suceso = random.nextInt(3);

            System.out.println("Turno " + turno);
            if (suceso == 0) {
                System.out.println(pais + " lanza a porteria y... ¡¡GOOOOOL!!");
                anotar(participante, 1);
            } else if (suceso == 1) {
                System.out.println(pais + " lanza a porteria y... ¡¡El portero la para!!");
            } else {
                System.out.println(pais + " intenta un pase... ¡interceptado!");
            }
            mostrarMarcador(pais1, pais2);
            pausa();
        }
        mostrarResultado(pais1, pais2);
    }
}
