import java.util.Random;

public abstract class DeporteDeBalon extends Deporte {

    protected Random random = new Random();

    //Puntuaciones países
    protected int marcador1;
    protected int marcador2;

    public DeporteDeBalon(String nombre) {
        super(nombre);
    }

    protected void reiniciarMarcador(){
        marcador1 = 0;
        marcador2 = 0;
    }

    //Participantes: 1-> pais1 | 2-> pais2
    protected void anotar(int participante, int puntos){
        if (participante == 1){
            marcador1 += puntos;
        }else {
            marcador2 += puntos;
        }
    }

    protected void mostrarMarcador(String pais1, String pais2){
        System.out.println("Marcador: " + pais1 + " " + marcador1 + " - " + pais2 + " " + marcador2);
    }

    protected void mostrarResultado(String pais1, String pais2){
        System.out.println("----------------------------------------");
        System.out.println("RESULTADO FINAL");
        System.out.println(pais1 + " " + marcador1 + " - " + pais2 + " " + marcador2);

        if(marcador1 > marcador2){
            System.out.println("¡" + pais1 + " es el Ganador!");
        }else if (marcador2 > marcador1){
            System.out.println("¡" + pais2 + " es el Ganador!");
        }else{
            System.out.println("¡Empate entre: " + pais1 + " y " + pais2 + "!");
        }
        System.out.println("----------------------------------------");
    }
}
