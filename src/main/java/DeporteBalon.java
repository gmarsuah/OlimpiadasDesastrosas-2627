public abstract class DeporteBalon extends Deporte {
    protected int marcador1;
    protected int marcador2;

    public DeporteBalon(String nombre,int marcador1,int marcador2 ){
        super(nombre);
        this.marcador1 = marcador1;
        this.marcador2 = marcador2;

    }

    //logica compartida

    protected void reiniciarMarcador(){
        this.marcador1 = 0;
        this.marcador2 = 0;
    }
    protected void anotar(String pais,int puntuacion,String pais1){
        if (pais.equalsIgnoreCase(pais1)){
            this.marcador1 += puntuacion;
        }else{
            this.marcador2 += puntuacion;
        }
    }

    protected void mostrarMarcador(String pais1,String pais2){
        System.out.println(pais1 +": " + this.marcador1 +" - "+pais2 + ": " + this.marcador2);
    }
    protected void mostrarResultado(String pais1,String pais2){
        System.out.println("Fin del partido");
        if (this.marcador1 > marcador2 ){
            System.out.println("Ganador: " +pais1);
        } else if (this.marcador1 < marcador2 ) {
            System.out.println("Ganador: " + pais2);
        }else {
            System.out.println("Ha sido un empate");
        }

    }





}
