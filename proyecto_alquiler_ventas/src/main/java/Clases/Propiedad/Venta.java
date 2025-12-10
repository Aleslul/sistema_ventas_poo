package Clases.Propiedad;

import Clases.Usuario.Cliente;
import Clases.Usuario.Trabajador;
import java.time.LocalDate;

public class Venta extends Contrato{
    private double impuestoAlCabala;
    private boolean entregaInmediata;

    public double getImpuestoAlCabala() {
        return impuestoAlCabala;
    }

    public void setImpuestoAlCabala(double impuestoAlCabala) {
        this.impuestoAlCabala = impuestoAlCabala;
    }

    public boolean isEntregaInmediata() {
        return entregaInmediata;
    }

    public void setEntregaInmediata(boolean entregaInmediata) {
        this.entregaInmediata = entregaInmediata;
    }

    public Venta() {
    }

    public Venta(double impuestoAlCabala, boolean entregaInmediata) {
        this.impuestoAlCabala = impuestoAlCabala;
        this.entregaInmediata = entregaInmediata;
    }

    public Venta(double impuestoAlCabala, boolean entregaInmediata, String idContrado, LocalDate fechaContrato, Cliente comprador, Trabajador vendedor, Propiedad propiedad, double montoPactado) {
        super(idContrado, fechaContrato, comprador, vendedor, propiedad, montoPactado);
        this.impuestoAlCabala = impuestoAlCabala;
        this.entregaInmediata = entregaInmediata;
    }
}
