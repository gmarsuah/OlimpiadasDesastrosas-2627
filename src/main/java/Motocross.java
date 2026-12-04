import java.util.Random;

public class Motocross extends DeportesDeMotor {

    private Random random = new Random();

    public Motocross() {
        super("Motocross");
    }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        System.out.println("Cada país da una vuelta al circuito. Gana el que tarde menos.");

        double marca1 = hacerPrueba(pais1);
        double marca2 = hacerPrueba(pais2);

        // Métodos heredados de DeportesDeMotor. Gana la marca menor (true).
        System.out.println();
        mostrarMarcas(pais1, pais2, "segundos", marca1, marca2);
        mostrarResultado(pais1, pais2, marca1, marca2, "segundos", true);
    }

    // Muestra las tres acciones de un país y devuelve su marca.
    private double hacerPrueba(String pais) {
        System.out.println("\nTurno de " + pais + ":");
        salto(pais);
        pausa();
        pasoPorBarro(pais);
        pausa();
        adelantamiento(pais);
        pausa();

        // Marca entera entre 110 y 150 segundos.
        double marca = Math.floor(registrarMarca(pais, 110, 150));
        System.out.println(pais + " cruza la meta en " + marca + " segundos.");
        return marca;
    }

    // Las acciones solo cuentan lo que pasa: no cambian la marca.

    private void salto(String pais) {
        switch (random.nextInt(3)) {
            case 0:
                System.out.println("  Salto: " + pais + " salta tanto que impacta con una paloma. ¡Continúa la " +
                        "carrera mientras se sacude las plumas!");
                break;
            case 1:
                System.out.println("  Salto: " + pais + " salta tan poco que nadie diría que lo ha hecho.");
                break;
            case 2:
                System.out.println("  Salto: " + pais + " aterriza de espaldas, pero nadie se ha dado cuenta y " +
                        "continúa.");
                break;
        }
    }

    private void pasoPorBarro(String pais) {
        switch (random.nextInt(3)) {
            case 0:
                System.out.println("  Barro: " + pais + " cruza el barrizal sin despeinarse.");
                break;
            case 1:
                System.out.println("  Barro: " + pais + " se queda atascado y tiene que pedir ayuda para empujar " +
                        "la moto.");
                break;
            case 2:
                System.out.println("  Barro: " + pais + " sale del barro sin saber de qué color era su moto.");
                break;
        }
    }

    private void adelantamiento(String pais) {
        switch (random.nextInt(3)) {
            case 0:
                System.out.println("  Adelantamiento: " + pais + " adelanta a su contrincante en la última curva.");
                break;
            case 1:
                System.out.println("  Adelantamiento: " + pais + " intenta adelantar, pero se queda solo en un intento.");
                break;
            case 2:
                System.out.println("  Adelantamiento: " + pais + " intenta adelantar... y es adelantado por un anciano " +
                        "con taca-taca.");
                break;
        }
    }
}
