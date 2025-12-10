package Clases.Propiedad;

import Clases.Usuario.Cliente;
import Clases.Usuario.Trabajador;
import java.time.LocalDate;


public abstract class Contrato {
    private String idContrato;
    private LocalDate fechaContrato;
    private Cliente comprador;
    private Trabajador vendedor;
    private Propiedad propiedad;
    private double montoPactado;

    public String getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(String idContrato) {
        this.idContrato = idContrato;
    }

    public LocalDate getFechaContrato() {
        return fechaContrato;
    }

    public void setFechaContrato(LocalDate fechaContrato) {
        this.fechaContrato = fechaContrato;
    }

    public Cliente getComprador() {
        return comprador;
    }

    public void setComprador(Cliente comprador) {
        this.comprador = comprador;
    }

    public Trabajador getVendedor() {
        return vendedor;
    }

    public void setVendedor(Trabajador vendedor) {
        this.vendedor = vendedor;
    }

    public Propiedad getPropiedad() {
        return propiedad;
    }

    public void setPropiedad(Propiedad propiedad) {
        this.propiedad = propiedad;
    }

    public double getMontoPactado() {
        return montoPactado;
    }

    public void setMontoPactado(double montoPactado) {
        this.montoPactado = montoPactado;
    }

    public Contrato() {
    }

    public Contrato(String idContrato, LocalDate fechaContrato, Cliente comprador, Trabajador vendedor, Propiedad propiedad, double montoPactado) {
        this.idContrato = idContrato;
        this.fechaContrato = fechaContrato;
        this.comprador = comprador;
        this.vendedor = vendedor;
        this.propiedad = propiedad;
        this.montoPactado = montoPactado;
    }
}
