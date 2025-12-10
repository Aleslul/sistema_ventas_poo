package Clases.Propiedad;

public class Terreno extends Propiedad {
    private double metrajeFondo, metrajeFrente;
    private TipoSuelo tipoSuelo;

    public double getMetrajeFondo() {
        return metrajeFondo;
    }

    public void setMetrajeFondo(double metrajeFondo) {
        this.metrajeFondo = metrajeFondo;
    }

    public double getMetrajeFrente() {
        return metrajeFrente;
    }

    public void setMetrajeFrente(double metrajeFrente) {
        this.metrajeFrente = metrajeFrente;
    }

    public TipoSuelo getTipoSuelo() {
        return tipoSuelo;
    }

    public void setTipoSuelo(TipoSuelo tipoSuelo) {
        this.tipoSuelo = tipoSuelo;
    }

    public Terreno() {
    }   

    public Terreno(double metrajeFondo, double metrajeFrente, TipoSuelo tipoSuelo) {
        this.metrajeFondo = metrajeFondo;
        this.metrajeFrente = metrajeFrente;
        this.tipoSuelo = tipoSuelo;
    }

    public Terreno(double metrajeFondo, double metrajeFrente, TipoSuelo tipoSuelo, TipoContrato contrato, int ID, String direccion, String descripcción, double precio, double tamaño, EstadoPropiedad estado, TipoPropiedad tipo) {
        super(contrato, ID, direccion, descripcción, precio, tamaño, estado, TipoPropiedad.TERRENO);
        this.metrajeFondo = metrajeFondo;
        this.metrajeFrente = metrajeFrente;
        this.tipoSuelo = tipoSuelo;
    }

    
}
