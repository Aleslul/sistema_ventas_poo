/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases.Propiedad;

import Clases.Usuario.Cliente;
import Clases.Usuario.Trabajador;
import java.time.LocalDate;

/**
 *
 * @author atlas
 */
public abstract class Transaccion {
    private int idTransaccion;
    private Cliente cli;
    private Trabajador tra;
    private Propiedad pro;
    private LocalDate fechaContrato;

    public int getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(int idTransaccion) {
        this.idTransaccion = idTransaccion;
    }

    public Cliente getCli() {
        return cli;
    }

    public void setCli(Cliente cli) {
        this.cli = cli;
    }

    public Trabajador getTra() {
        return tra;
    }

    public void setTra(Trabajador tra) {
        this.tra = tra;
    }

    public Propiedad getPro() {
        return pro;
    }

    public void setPro(Propiedad pro) {
        this.pro = pro;
    }

    public LocalDate getFechaContrato() {
        return fechaContrato;
    }

    public void setFechaContrato(LocalDate fechaContrato) {
        this.fechaContrato = fechaContrato;
    }

    public Transaccion() {
    }

    public Transaccion(int idTransaccion, Cliente cli, Trabajador tra, Propiedad pro) {
        this.idTransaccion = idTransaccion;
        this.cli = cli;
        this.tra = tra;
        this.pro = pro;
    }
}
