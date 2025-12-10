package Clases.Usuario;

import Clases.Propiedad.TipoPropiedad;
import java.time.LocalDate;

public abstract class Cliente{
    private String direccionDomicilio, zonaInteres;
    private double presupuestoMax;
    private TipoPropiedad tipoInteres;
    private TipoIntencion intencion;
    private LocalDate fechaRegistro;

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }

    public String getZonaInteres() {
        return zonaInteres;
    }

    public void setZonaInteres(String zonaInteres) {
        this.zonaInteres = zonaInteres;
    }

    public double getPresupuestoMax() {
        return presupuestoMax;
    }

    public void setPresupuestoMax(double presupuestoMax) {
        this.presupuestoMax = presupuestoMax;
    }

    public TipoPropiedad getTipoInteres() {
        return tipoInteres;
    }

    public void setTipoInteres(TipoPropiedad tipoInteres) {
        this.tipoInteres = tipoInteres;
    }

    public TipoIntencion getIntencion() {
        return intencion;
    }

    public void setIntencion(TipoIntencion intencion) {
        this.intencion = intencion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Cliente() {
    }

    public Cliente(String direccionDomicilio, String zonaInteres, double presupuestoMax, TipoPropiedad tipoInteres, TipoIntencion intencion, LocalDate fechaRegistro) {
        this.direccionDomicilio = direccionDomicilio;
        this.zonaInteres = zonaInteres;
        this.presupuestoMax = presupuestoMax;
        this.tipoInteres = tipoInteres;
        this.intencion = intencion;
        this.fechaRegistro = fechaRegistro;
    }
}
