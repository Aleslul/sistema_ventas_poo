    package Clases.Usuario;

public class Administrador extends Usuario {
    private String codigoAdmin, areaEncargada, claveMaestra;

    public String getCodigoAdmin() {
        return codigoAdmin;
    }

    public void setCodigoAdmin(String codigoAdmin) {
        this.codigoAdmin = codigoAdmin;
    }

    public String getAreaEncargada() {
        return areaEncargada;
    }

    public void setAreaEncargada(String areaEncargada) {
        this.areaEncargada = areaEncargada;
    }

    public String getClaveMaestra() {
        return claveMaestra;
    }

    public void setClaveMaestra(String claveMaestra) {
        this.claveMaestra = claveMaestra;
    }

    public Administrador() {
    }

    public Administrador(String codigoAdmin, String areaEncargada, String claveMaestra) {
        this.codigoAdmin = codigoAdmin;
        this.areaEncargada = areaEncargada;
        this.claveMaestra = claveMaestra;
    }

    public Administrador(String codigoAdmin, String areaEncargada, String claveMaestra, String password, String username, TipoUsuario estado) {
        super(password, username, estado);
        this.codigoAdmin = codigoAdmin;
        this.areaEncargada = areaEncargada;
        this.claveMaestra = claveMaestra;
    }

    public Administrador(String codigoAdmin, String areaEncargada, String claveMaestra, String password, String username, TipoUsuario estado, String DNI, String nombre, String apellidos, String correo, int telefono) {
        super(password, username, estado, DNI, nombre, apellidos, correo, telefono);
        this.codigoAdmin = codigoAdmin;
        this.areaEncargada = areaEncargada;
        this.claveMaestra = claveMaestra;
    }
}
