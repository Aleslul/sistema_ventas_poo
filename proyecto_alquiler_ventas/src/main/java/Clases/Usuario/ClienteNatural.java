package Clases.Usuario;

import Clases.Propiedad.TipoPropiedad;
import java.time.LocalDate;

public class ClienteNatural extends Cliente {
    private Persona datosPersonales;
    private String ocupacion, estadoCivil;
    private int cargaFamiliar;
    private double ingresosMensuales;

    public Persona getDatosPersonales() {
        return datosPersonales;
    }

    public void setDatosPersonales(Persona datosPersonales) {
        this.datosPersonales = datosPersonales;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public int getCargaFamiliar() {
        return cargaFamiliar;
    }

    public void setCargaFamiliar(int cargaFamiliar) {
        this.cargaFamiliar = cargaFamiliar;
    }

    public double getIngresosMensuales() {
        return ingresosMensuales;
    }

    public void setIngresosMensuales(double ingresosMensuales) {
        this.ingresosMensuales = ingresosMensuales;
    }

    public ClienteNatural() {
    }

    public ClienteNatural(Persona datosPersonales, String ocupacion, String estadoCivil, int cargaFamiliar, double ingresosMensuales) {
        this.datosPersonales = datosPersonales;
        this.ocupacion = ocupacion;
        this.estadoCivil = estadoCivil;
        this.cargaFamiliar = cargaFamiliar;
        this.ingresosMensuales = ingresosMensuales;
    }

    public ClienteNatural(Persona datosPersonales, String ocupacion, String estadoCivil, int cargaFamiliar, double ingresosMensuales, String direccionDomicilio, String zonaInteres, double presupuestoMax, TipoPropiedad tipoInteres, TipoIntencion intencion, LocalDate fechaRegistro) {
        super(direccionDomicilio, zonaInteres, presupuestoMax, tipoInteres, intencion, fechaRegistro);
        this.datosPersonales = datosPersonales;
        this.ocupacion = ocupacion;
        this.estadoCivil = estadoCivil;
        this.cargaFamiliar = cargaFamiliar;
        this.ingresosMensuales = ingresosMensuales;
    }
}
