package Clases.Propiedad;

public enum TipoPropiedad {
    TERRENO(false),    // EXCLUSIVO PARA TERRENO
    
    // SOLO PARA VIVIENDA:
    CASA(true),
    DEPARTAMENTO(true),
    PISO(true),
    EDIFICIO(true),
    LOCAL_COMERCIAL(true),
    CUARTO(true),
    DUPLEX(true),
    PENTHOUSE(true);
    
    private final boolean esConstruccion;

    private TipoPropiedad(boolean esConstruccion) {
        this.esConstruccion = esConstruccion;
    }

    public boolean esConstruccion() {
        return this.esConstruccion;
    }
    
}
