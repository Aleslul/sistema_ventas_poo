package Clases.Usuario;

// PRIMER HIJO TIPO 01

public abstract class Usuario extends Persona {
    private String password, username;
    private TipoUsuario estado;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public TipoUsuario getEstado() {
        return estado;
    }

    public void setEstado(TipoUsuario estado) {
        this.estado = estado;
    }

    public Usuario() {
    }

    public Usuario(String password, String username, TipoUsuario estado) {
        this.password = password;
        this.username = username;
        this.estado = estado;
    }

    public Usuario(String password, String username, TipoUsuario estado, String DNI, String nombre, String apellidos, String correo, int telefono) {
        super(DNI, nombre, apellidos, correo, telefono);
        this.password = password;
        this.username = username;
        this.estado = estado;
    }
}
