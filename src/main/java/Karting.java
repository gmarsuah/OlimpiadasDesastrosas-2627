public class Karting extends DeportesDeMotor {

    public Karting() {
        super("Karting");
    }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        System.out.println("Cada pais realiza tres acciones y obtiene una marca entera entre 40 y 65 segundos.");

        System.out.println("\n--- Prueba de " + pais1 + " ---");
        System.out.println(pais1 + " realiza un adelantamiento.");
        pausa();
        System.out.println(pais1 + " toma una curva cerrada.");
        pausa();
        System.out.println(pais1 + " ejecuta una salida rápida.");
        pausa();
        double marca1 = Math.floor(registrarMarca(pais1, 40, 66));

        System.out.println("\n--- Prueba de " + pais2 + " ---");
        System.out.println(pais2 + " realiza un adelantamiento.");
        pausa();
        System.out.println(pais2 + " toma una curva cerrada.");
        pausa();
        System.out.println(pais2 + " ejecuta una salida rápida.");
        pausa();
        double marca2 = Math.floor(registrarMarca(pais2, 40, 66));
        System.out.println();
        mostrarMarcas(pais1, pais2, "segundos", marca1, marca2);
        mostrarResultado(pais1, pais2, marca1, marca2, "segundos", true);
    }
    public static void main(String[] args) {
        Deporte prueba = new Karting();
        prueba.competir("España", "Japón");
    }
}
