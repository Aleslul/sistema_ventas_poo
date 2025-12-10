package Clases.Usuario;

public class Trabajador extends Usuario {
    private String codigoEmpleado;
    private double porcentajeComision, totalVendido;

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        this.porcentajeComision = porcentajeComision;
    }

    public double getTotalVendido() {
        return totalVendido;
    }

    public void setTotalVendido(double totalVendido) {
        this.totalVendido = totalVendido;
    }

    public Trabajador() {
    }

    public Trabajador(String codigoEmpleado, double porcentajeComision, double totalVendido) {
        this.codigoEmpleado = codigoEmpleado;
        this.porcentajeComision = porcentajeComision;
        this.totalVendido = 0.0;
    }

    public Trabajador(String codigoEmpleado, double porcentajeComision, double totalVendido, String password, String username, TipoUsuario estado) {
        super(password, username, estado);
        this.codigoEmpleado = codigoEmpleado;
        this.porcentajeComision = porcentajeComision;
        this.totalVendido = 0.0;
    }

    public Trabajador(String codigoEmpleado, double porcentajeComision, double totalVendido, String password, String username, TipoUsuario estado, String DNI, String nombre, String apellidos, String correo, int telefono) {
        super(password, username, estado, DNI, nombre, apellidos, correo, telefono);
        this.codigoEmpleado = codigoEmpleado;
        this.porcentajeComision = porcentajeComision;
        this.totalVendido = 0.0;
    }
}
