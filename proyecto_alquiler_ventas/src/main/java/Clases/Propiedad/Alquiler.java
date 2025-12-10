package Clases.Propiedad;

import Clases.Usuario.Cliente;
import Clases.Usuario.Trabajador;
import java.time.LocalDate;

public class Alquiler extends Contrato {
    private int mesesContrato, diaVencimiento;
    private double montoGarantia, moraDiaria;
    private boolean permiteMascotas;

    public int getMesesContrato() {
        return mesesContrato;
    }

    public void setMesesContrato(int mesesContrato) {
        this.mesesContrato = mesesContrato;
    }

    public int getDiaVencimiento() {
        return diaVencimiento;
    }

    public void setDiaVencimiento(int diaVencimiento) {
        this.diaVencimiento = diaVencimiento;
    }

    public double getMontoGarantia() {
        return montoGarantia;
    }

    public void setMontoGarantia(double montoGarantia) {
        this.montoGarantia = montoGarantia;
    }

    public double getMoraDiaria() {
        return moraDiaria;
    }

    public void setMoraDiaria(double moraDiaria) {
        this.moraDiaria = moraDiaria;
    }

    public boolean isPermiteMascotas() {
        return permiteMascotas;
    }

    public void setPermiteMascotas(boolean permiteMascotas) {
        this.permiteMascotas = permiteMascotas;
    }

    public Alquiler() {
    }

    public Alquiler(int mesesContrato, int diaVencimiento, double montoGarantia, double moraDiaria, boolean permiteMascotas) {
        this.mesesContrato = mesesContrato;
        this.diaVencimiento = diaVencimiento;
        this.montoGarantia = montoGarantia;
        this.moraDiaria = moraDiaria;
        this.permiteMascotas = permiteMascotas;
    }

    public Alquiler(int mesesContrato, int diaVencimiento, double montoGarantia, double moraDiaria, boolean permiteMascotas, String idContrado, LocalDate fechaContrato, Cliente comprador, Trabajador vendedor, Propiedad propiedad, double montoPactado) {
        super(idContrado, fechaContrato, comprador, vendedor, propiedad, montoPactado);
        this.mesesContrato = mesesContrato;
        this.diaVencimiento = diaVencimiento;
        this.montoGarantia = montoGarantia;
        this.moraDiaria = moraDiaria;
        this.permiteMascotas = permiteMascotas;
    }
}
