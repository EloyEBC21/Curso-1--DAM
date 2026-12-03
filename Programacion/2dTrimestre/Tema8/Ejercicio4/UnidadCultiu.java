package Tema8.Ejercicio4;

public class UnidadCultiu extends Unidad{

    boolean estadoAgua;
    boolean genVegetal;
    int cantPlantas=0;
    double consumoPlant;
    static int consBase=100;
    int capMax=30;
    static int plantAct=0;

    /* Recordar hacer un comprobante para que no haya +30 plantAct */

    private UnidadCultiu(int Id, String Nombre , int anyo, boolean estado, boolean estadoAgua, boolean genVegetal){

        /* Constructor Vacio */
        super();
        this.estadoAgua=estadoAgua;
        this.genVegetal=genVegetal;
        plantAct++;

    }

    /* Getters y Setters */
    public boolean isEstadoAgua() {
        return estadoAgua;
    }

    public void setEstadoAgua(boolean estadoAgua) {
        this.estadoAgua = estadoAgua;
    }

    public boolean isGenVegetal() {
        return genVegetal;
    }

    public void setGenVegetal(boolean genVegetal) {
        this.genVegetal = genVegetal;
    }

    /* Metodos */
    
    public static int ConsumoTotal(){
        return consBase + (plantAct*10);
    }

}