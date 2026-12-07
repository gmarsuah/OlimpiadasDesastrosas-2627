public class CienMetros extends DeporteDeAtletismo {
    public CienMetros() {
        super("100 metros lisos");
    }

    @Override
    public void competir(String pais1, String pais2) {
        // 1. Presentación de la competición.
        presentarCompeticion(pais1, pais2);
        System.out.println("Cada país corre una vez. Gana el tiempo más bajo.");
        // 2. Preparación: se borran las marcas anteriores.
        registrarMarca(1, 0);
        registrarMarca(2, 0);
        // 3. Simulación de las carreras y registro de las marcas.
        int marca1 = correr(pais1);
        registrarMarca(1, marca1);
        int marca2 = correr(pais2);
        registrarMarca(2, marca2);
        // 4. Resultado final: gana el tiempo más bajo (menorGana = true).
        mostrarResultado(pais1, pais2, "segundos", true);
    }

    // Simula la carrera de un país y devuelve su tiempo en segundos.
    private int correr(String pais) {
        System.out.println("\nTurno de " + pais + ":");
        int marca = random.nextInt(6) + 10;
        System.out.println("  Salida rápida: " + pais + " sale de los tacos.");
        pausa();
        System.out.println("  Aceleración: " + pais + " acelera en la recta.");
        pausa();
        System.out.println("  Llegada: " + pais + " cruza la meta en " + marca + " segundos.");
        pausa();
        return marca;
    }
}