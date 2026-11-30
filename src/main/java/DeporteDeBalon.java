public abstract class DeporteDeBalon extends Deporte {

    private int marcador1;
    private int marcador2;

    public DeporteDeBalon(String nombre) {
        super(nombre);
        marcador1 = 0;
        marcador2 = 0;
    }

    protected void reiniciarMarcador() {
        marcador1 = 0;
        marcador2 = 0;
    }

    protected void anotar(int participante, int puntos) {
        if (participante == 1) {
            marcador1 += puntos;
        } else if (participante == 2) {
            marcador2 += puntos;
        }
    }

    protected void mostrarMarcador(String pais1, String pais2) {
        System.out.println("Marcador: " + pais1 + " " + marcador1 + " - " + marcador2 + " " + pais2);
    }

    protected void mostrarResultado(String pais1, String pais2) {
        System.out.println("\n----------------------------------------");
        System.out.println("RESULTADO FINAL");
        System.out.println(pais1 + " " + marcador1 + " - " + marcador2 + " " + pais2);

        if (marcador1 > marcador2) {
            System.out.println("\n¡" + pais1 + " gana la competición!");
        } else if (marcador2 > marcador1) {
            System.out.println("\n¡" + pais2 + " gana la competición!");
        } else {
            System.out.println("\n¡Empate!");
        }
        System.out.println("========================================");
    }
}
