package Clases.Propiedad;

public class Vivienda extends Propiedad {
    private int numHabitaciones, numBanios, numPisos, añoConstruccion;

    public int getNumHabitaciones() {
        return numHabitaciones;
    }

    public void setNumHabitaciones(int numHabitaciones) {
        this.numHabitaciones = numHabitaciones;
    }

    public int getNumBanios() {
        return numBanios;
    }

    public void setNumBanios(int numBanios) {
        this.numBanios = numBanios;
    }

    public int getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(int numPisos) {
        this.numPisos = numPisos;
    }

    public int getAñoConstruccion() {
        return añoConstruccion;
    }

    public void setAñoConstruccion(int añoConstruccion) {
        this.añoConstruccion = añoConstruccion;
    }

    public Vivienda() {
    }

    public Vivienda(int numHabitaciones, int numBanios, int numPisos, int añoConstruccion) {
        this.numHabitaciones = numHabitaciones;
        this.numBanios = numBanios;
        this.numPisos = numPisos;
        this.añoConstruccion = añoConstruccion;
    }

    public Vivienda(int numHabitaciones, int numBanios, int numPisos, int añoConstruccion, TipoContrato contrato, int ID, String direccion, String descripcción, double precio, double tamaño, EstadoPropiedad estado, TipoPropiedad tipo) {
        super(contrato, ID, direccion, descripcción, precio, tamaño, estado, tipo);
        
        if (!tipo.esConstruccion()) {
            throw new IllegalArgumentException("El tipo " + tipo + " no es una edificacicion valida.");
        }
        this.numHabitaciones = numHabitaciones;
        this.numBanios = numBanios;
        this.numPisos = numPisos;
        this.añoConstruccion = añoConstruccion;
    }    
}
