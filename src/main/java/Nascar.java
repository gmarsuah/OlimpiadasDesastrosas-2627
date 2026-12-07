public class Nascar extends DeportesDeMotor{

    public Nascar (){
        super("NASCAR");
    }

    @Override
    public void competir(String pais1, String pais2){
    presentarCompeticion(pais1, pais2);
    System.out.println("Cada país realiza su prueba (el tiempo más corto gana).");
    System.out.println();

    for(int accionNro = 1; accionNro <= 3; accionNro++){
    if(accionNro == 1){
    System.out.println(pais1 + " realiza un adelantamiento por el exterior.");
    System.out.println(pais2 + " realiza un adelantamiento y casi se lleva la valla.");
}

if(accionNro == 2){
    System.out.println(pais1 + " entra a boxes.");
    System.out.println(pais2 + " entra a boxes y un mecánico se queda con una rueda de recuerdo pal choso");
}

if(accionNro == 3){
    System.out.println(pais1 + " completa una vuelta limpia.");
    System.out.println(pais2 + " también completa una vuelta limpia. Agüita.");
}
pausa();
}

System.out.println();
double marca1 = registrarMarca(pais1, 30, 50);
double marca2 = registrarMarca(pais2, 30, 50);

mostrarMarcas(pais1, pais2, "segundos", marca1, marca2);

mostrarResultado(pais1, pais2, marca1, marca2, "segundos", true);
}
}
