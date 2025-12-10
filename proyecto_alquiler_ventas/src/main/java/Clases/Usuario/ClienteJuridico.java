package Clases.Usuario;

import Clases.Propiedad.TipoPropiedad;
import java.time.LocalDate;

public class ClienteJuridico extends Cliente {
    private String RUC, razonSocial, rubro, sitioWeb;
    private Persona representanteLegal;

    public String getRUC() {
        return RUC;
    }

    public void setRUC(String RUC) {
        this.RUC = RUC;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }

    public Persona getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(Persona representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public ClienteJuridico() {
    }

    public ClienteJuridico(String RUC, String razonSocial, String rubro, String sitioWeb, Persona representanteLegal) {
        this.RUC = RUC;
        this.razonSocial = razonSocial;
        this.rubro = rubro;
        this.sitioWeb = sitioWeb;
        this.representanteLegal = representanteLegal;
    }

    public ClienteJuridico(String RUC, String razonSocial, String rubro, String sitioWeb, Persona representanteLegal, String direccionDomicilio, String zonaInteres, double presupuestoMax, TipoPropiedad tipoInteres, TipoIntencion intencion, LocalDate fechaRegistro) {
        super(direccionDomicilio, zonaInteres, presupuestoMax, tipoInteres, intencion, fechaRegistro);
        this.RUC = RUC;
        this.razonSocial = razonSocial;
        this.rubro = rubro;
        this.sitioWeb = sitioWeb;
        this.representanteLegal = representanteLegal;
    }
}
