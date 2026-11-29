import java.util.Random;

public class Rally extends DeportesDeMotor {

    private Random random = new Random();

    public Rally() {
        super("Rally");
    }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        System.out.println("Cada país realiza una prueba cronometrada. Gana el tiempo más bajo.");

        double marca1 = realizarPrueba(pais1);
        double marca2 = realizarPrueba(pais2);

        // Métodos heredados de DeportesDeMotor
        System.out.println();
        mostrarMarcas(pais1, pais2, "segundos", marca1, marca2);
        mostrarResultado(pais1, pais2, marca1, marca2, "segundos", true);
    }

    // Un país recorre el tramo y obtiene un tiempo entero entre 180 y 240 segundos
    private int realizarPrueba(String pais) {
        System.out.println("\nPrueba de " + pais + ":");

        curvaCerrada(pais);
        tramoDeGrava(pais);
        rectaRapida(pais);

        int tiempo = random.nextInt(61) + 180;   // de 180 a 240, ambos incluidos
        System.out.println("Tiempo de " + pais + ": " + tiempo + " segundos");
        return tiempo;
    }

    // Las acciones son narrativas: no modifican la marca

    private void curvaCerrada(String pais) {
        if (random.nextBoolean()) {
            System.out.println("  Curva cerrada: " + pais + " traza la curva al milímetro.");
        } else {
            System.out.println("  Curva cerrada: " + pais + " se come la cuneta... ¡y un arbusto!");
        }
        pausa();
    }

    private void tramoDeGrava(String pais) {
        if (random.nextBoolean()) {
            System.out.println("  Tramo de grava: " + pais + " derrapa con estilo entre una nube de polvo.");
        } else {
            System.out.println("  Tramo de grava: " + pais + " llena de piedras al público de la primera fila.");
        }
        pausa();
    }

    private void rectaRapida(String pais) {
        if (random.nextBoolean()) {
            System.out.println("  Recta rápida: " + pais + " pisa a fondo. ¡El motor ruge!");
        } else {
            System.out.println("  Recta rápida: " + pais + " pisa a fondo... con el freno de mano puesto.");
        }
        pausa();
    }
}