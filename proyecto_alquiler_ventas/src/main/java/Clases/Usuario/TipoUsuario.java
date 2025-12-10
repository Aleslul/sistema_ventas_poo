package Clases.Usuario;

public enum TipoUsuario {
    ADMINISTRADOR(true),
    TRABAJADOR(false);
    
    private final boolean esConstruccion;

    private TipoUsuario(boolean esConstruccion) {
        this.esConstruccion = esConstruccion;
    }

    public boolean esConstruccion() {
        return this.esConstruccion;
    }
}
