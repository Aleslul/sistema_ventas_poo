package Clases.Propiedad;

// CLASE PADRE TIPO 02

public abstract class Propiedad {
    private TipoContrato contrato;
    private int ID;
    private String direccion, descripcción;
    private double precio, tamaño;
    private EstadoPropiedad estado;
    private TipoPropiedad tipo;

    public TipoContrato getContrato() {
        return contrato;
    }

    public void setContrato(TipoContrato contrato) {
        this.contrato = contrato;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDescripcción() {
        return descripcción;
    }

    public void setDescripcción(String descripcción) {
        this.descripcción = descripcción;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    public EstadoPropiedad getEstado() {
        return estado;
    }

    public void setEstado(EstadoPropiedad estado) {
        this.estado = estado;
    }

    public TipoPropiedad getTipo() {
        return tipo;
    }

    public void setTipo(TipoPropiedad tipo) {
        this.tipo = tipo;
    }

    public Propiedad() {
    }

    public Propiedad(TipoContrato contrato, int ID, String direccion, String descripcción, double precio, double tamaño, EstadoPropiedad estado, TipoPropiedad tipo) {
        this.contrato = contrato;
        this.ID = ID;
        this.direccion = direccion;
        this.descripcción = descripcción;
        this.precio = precio;
        this.tamaño = tamaño;
        this.estado = estado;
        this.tipo = tipo;
    }
    
    // FUNCIONES
    
    
}
