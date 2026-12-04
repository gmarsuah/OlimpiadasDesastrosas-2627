public class Maraton extends DeporteDeAtletismo {

    public Maraton() {
        super("Maratón");
    }

    @Override
    // Este método es heredado de DeporteDeAtletismo, pero no se usa en Maraton
    protected String describirIntento(int puntos) {
        return "";
    }

    private void correrMaraton(String pais) {

        System.out.println(pais + " empieza a correr. Por delante le esperan 42,195 Km...");
        pausa();
        System.out.println(pais + " pasa por el punto de avituallamiento para hidratarse");
        pausa();
        System.out.println(pais + " realiza un sorprendente cambio de ritmo");
        pausa();
        System.out.println(pais + " cruza la meta, después de haber realizado una carrera increíble");

    }

    @Override
    public void competir(String pais1, String pais2) {

        // Generación aleatoria de las marcas para ambos países
        int marca1 = random.nextInt(61) + 120;
        int marca2 = random.nextInt(61) + 120;

        // 1.- Presentación de la Maratón
        presentarCompeticion(pais1, pais2);

        // 2.- Simulación
        correrMaraton (pais1);
        correrMaraton (pais2);

        // 3.- Registrar marcas
        registrarMarca(1, marca1);
        registrarMarca(2, marca2);

        // 4.- Comparación de las dos marcas: gana el mejor tiempo
        mostrarResultado(pais1, pais2, "minutos", true);

    }

}
