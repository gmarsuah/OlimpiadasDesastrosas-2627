
public class LanzamientoDePeso extends DeporteDeAtletismo {
    public LanzamientoDePeso() {
        super("lanzamiento De Peso");
    }


    @Override
    public void competir(String pais1, String pais2) {
        presentarCompeticion(pais1, pais2);
        System.out.println("Cada pais realiza un lanzamiento gana la marca de mayor distancia ");
        realizarPrueba(pais1, 1);
        realizarPrueba(pais2, 2);
        mostrarResultado(pais1, pais2, "metros", false);

    }

    private void realizarPrueba(String pais, int participante) {
        System.out.println(" Turno de pais " + pais);
        pausa();
        System.out.println(pais + " El lanzador se  prepara en el circulo...");
        pausa();
        System.out.println(pais + " EL LANZADOR EMPIEZA A GIRAR \n el lanzador es una maldita peonza!! ");
        pausa();
        System.out.println(pais + " El peso es lanzado\n el peso esta en el aire! ");
        pausa();
        int marca = random.nextInt(14) + 10;
        System.out.println( pais + "llega...  " + marca + " Metros ");
        registrarMarca(participante, marca);


    }


}

