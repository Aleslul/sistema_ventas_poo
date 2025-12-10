package Clases.Usuario;

public class NodoCliente {
    private Cliente datosC;
    private NodoCliente sgte;

    public Cliente getDatosC() {
        return datosC;
    }

    public void setDatosC(Cliente datosC) {
        this.datosC = datosC;
    }

    public NodoCliente getSgte() {
        return sgte;
    }

    public void setSgte(NodoCliente sgte) {
        this.sgte = sgte;
    }

    public NodoCliente() {
    }

    public NodoCliente(Cliente datosC, NodoCliente sgte) {
        this.datosC = datosC;
        this.sgte = sgte;
    }
}
