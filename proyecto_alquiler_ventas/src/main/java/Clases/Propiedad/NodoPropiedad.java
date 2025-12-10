package Clases.Propiedad;

public class NodoPropiedad {
    private Propiedad info;
    private NodoPropiedad ant;
    private NodoPropiedad sgte;

    public Propiedad getInfo() {
        return info;
    }

    public void setInfo(Propiedad info) {
        this.info = info;
    }

    public NodoPropiedad getAnt() {
        return ant;
    }

    public void setAnt(NodoPropiedad ant) {
        this.ant = ant;
    }

    public NodoPropiedad getSgte() {
        return sgte;
    }

    public void setSgte(NodoPropiedad sgte) {
        this.sgte = sgte;
    }

    public NodoPropiedad() {
    }

    public NodoPropiedad(Propiedad info, NodoPropiedad ant, NodoPropiedad sgte) {
        this.info = info;
        this.ant = ant;
    }
}
