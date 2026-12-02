import java.util.concurrent.ThreadLocalRandom;
import java.util.Locale;

public abstract class DeportesDeMotor extends Deporte {

    public DeportesDeMotor(String nombre) {
        super(nombre);
    }

    protected double registrarMarca(String pais, int tiempoMinimo, int tiempoMaximo) {
                                                                    //tiempoMinimo/tiempoMaximo = tiempo mínimo/máximo
                                                                    // aleatorio (en segundos) que le toma al
                                                                    // país recibido aleatoreamente completar cada prueba.

        double marca = Double.parseDouble(String.format(Locale.US, "%.2f", ThreadLocalRandom.current().nextDouble(tiempoMinimo, tiempoMaximo)));

        return marca;
    }

    protected void mostrarMarcas(String pais1, String pais2, String unidad, double marca1, double marca2) {
        System.out.println(pais1 + " ha hecho una marca de " + marca1 + " " + unidad + ".");
        System.out.println(pais2 + " ha hecho una marca de " + marca2 + " " + unidad + ".");
    }

    protected void mostrarResultado(String pais1, String pais2, double marca1, double marca2, String unidad, boolean menorGana) {
        System.out.println("\nRESULTADO: " + pais1 + " " + marca1 + " " + unidad + " - " + pais2 + " " + marca2 + " " + unidad);

        if(menorGana){
            if(marca1<marca2){
                System.out.println("\nHa ganado " + pais1 + ".");
            }else if (marca1 > marca2){
                System.out.println("\nHa ganado " + pais2 + ".");
            }else {
                System.out.println("\nEMPATE");
            }
        }else if (marca1>marca2){
            System.out.println("Ha ganado " + pais1 + ".");
        }else if (marca1 < marca2){
            System.out.println("Ha ganado " + pais2 + ".");
        }else {
            System.out.println("Empate entre " + pais1 + " y " + pais2);
        }
    }
}
