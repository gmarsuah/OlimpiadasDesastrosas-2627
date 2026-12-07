public class LuchaCanaria extends DeporteDeCombate {

    public LuchaCanaria() {
        super("Lucha Canaria");
    }

    @Override
    public void competir(String pais1, String pais2) {
        System.out.println("Lucha Canaria: " + pais1 + " contra " + pais2);
        reiniciarMarcador();
        mostrarMarcador(pais1, pais2);

        for (int i = 0; i < 8; i++) {
            int puntos = 0;
            int pais = (int) (Math.random() * 2) + 1;
            int acontecimiento = (int) (Math.random() * 3) + 1;

            System.out.println("Turno " + (i + 1));
            if (pais == 1) {
                System.out.println(pais1);
            } else {
                System.out.println(pais2);
            }

            switch (acontecimiento) {
                case 1:
                    System.out.println("Derribo (+2 puntos)");
                    puntos = 2;
                    break;
                case 2:
                    System.out.println("Agarre fallido (0 puntos)");
                    puntos = 0;
                    break;
                case 3:
                    System.out.println("Control del rival (+1 punto)");
                    puntos = 1;
                    break;
            }

            anotar(pais, puntos);
            mostrarMarcador(pais1, pais2);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        mostrarResultado(pais1, pais2);
    }
}
