public class SaltoDeAltura extends DeporteDeAtletismo {

    public SaltoDeAltura() {
        super("Salto de altura");
    }

    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);

        realizarPrueba(pais1, 1);
        realizarPrueba(pais2, 2);

        mostrarResultado(pais1, pais2, "cm", false);
    }

    private void realizarPrueba(String pais, int numeroParticipante) {
        System.out.println("\nPrueba de " + pais + ":");

        System.out.println("- " + pais + " realiza la carrera de impulso.");
        pausa();

        System.out.println("- " + pais + " ejecuta el salto.");
        pausa();

        System.out.println("- " + pais + " completa la caída.");
        pausa();

        // Marca entera aleatoria entre 150 y 240 cm (ambos incluidos)
        int marcaObtenida = random.nextInt(91) + 150;
        registrarMarca(numeroParticipante, marcaObtenida);
        System.out.println(pais + " registra una marca de " + marcaObtenida + " cm.");
    }
}