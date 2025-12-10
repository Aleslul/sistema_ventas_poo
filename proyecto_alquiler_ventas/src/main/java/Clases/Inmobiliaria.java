package Clases;

import Clases.Propiedad.*;
import Clases.Usuario.Administrador;
import Clases.Usuario.ListaEnlazadaClientes;
import Clases.Usuario.Trabajador;
import Clases.Usuario.Usuario;
import java.util.ArrayList;

public class Inmobiliaria {
    private ArrayList<Usuario> listaU;
    private ArrayList<Contrato> listaCo;
    private ListaEnlazadaPropiedades listaP;
    private ListaEnlazadaClientes listaC;

    public ArrayList<Usuario> getListaU() {
        return listaU;
    }

    public void setListaU(ArrayList<Usuario> listaU) {
        this.listaU = listaU;
    }

    public ArrayList<Contrato> getListaCo() {
        return listaCo;
    }

    public void setListaCo(ArrayList<Contrato> listaCo) {
        this.listaCo = listaCo;
    }

    public ListaEnlazadaPropiedades getListaP() {
        return listaP;
    }

    public void setListaP(ListaEnlazadaPropiedades listaP) {
        this.listaP = listaP;
    }

    public ListaEnlazadaClientes getListaC() {
        return listaC;
    }

    public void setListaC(ListaEnlazadaClientes listaC) {
        this.listaC = listaC;
    }

    public Inmobiliaria() {
    }

    public Inmobiliaria(ArrayList<Usuario> listaU, ArrayList<Contrato> listaCo, ListaEnlazadaPropiedades listaP, ListaEnlazadaClientes listaC) {
        this.listaU = listaU;
        this.listaCo = listaCo;
        this.listaP = listaP;
        this.listaC = listaC;
    }
    
    // FUNCIONES
    public void agregarUsuario(Usuario u) {
        // Validación: Evitar duplicados (Opcional pero recomendado)
        if (buscarUsuario(u.getDNI()) != null) {
            System.out.println("Error: Ya existe un usuario con ese DNI.");     //modificar para gui
            return;
        }
        listaU.add(u);
        System.out.println("Usuario registrado con éxito.");        //modificar para gui
    }
    
    public Usuario buscarUsuario(String dniBuscado) {
        for (Usuario u : listaU) {
            if (u.getDNI().equals(dniBuscado)) {
                return u;
            }
        }
        return null; 
    }

    public void eliminarUsuario(String dniEliminar) {
        Usuario usuarioAEliminar = buscarUsuario(dniEliminar);

        if (usuarioAEliminar == null) {
            System.out.println("No se puede eliminar: El usuario no existe.");      //modificar para gui
            return;
        }
        listaU.remove(usuarioAEliminar);
        System.out.println("Usuario eliminado del sistema.");       //modificar para gui
    }
    
    public Object[][] listarUsuariosParaTabla() {
        int numeroColumnas = 5; 

        int numeroFilas = this.listaU.size();

        Object[][] matrizDatos = new Object[numeroFilas][numeroColumnas];

        for (int i = 0; i < numeroFilas; i++) {
            Usuario u = this.listaU.get(i); 

            matrizDatos[i][0] = u.getDNI();  
            matrizDatos[i][1] = u.getNombre();  
            matrizDatos[i][2] = u.getUsername(); 

            if (u instanceof Trabajador) {
                Trabajador t = (Trabajador) u;
                matrizDatos[i][3] = "TRABAJADOR"; 
                matrizDatos[i][4] = "Comisión: " + (t.getPorcentajeComision() * 100) + "%";

            } else if (u instanceof Administrador) {
                Administrador a = (Administrador) u;
                matrizDatos[i][3] = "ADMINISTRADOR";
                matrizDatos[i][4] = "Área: " + a.getAreaEncargada();
            }
        }
        return matrizDatos;
    }
    
    /*
    FUNCION Q SE PUEDE USAR EN EL GUI PARA CONSTRUIR LA TABLA CON LA MATRIZ DE OBJETOS DE LA FUNCION
    ANTERIOR:
    
    private void cargarTablaUsuarios() {
        // 1. Títulos de las columnas
        String[] titulos = {"DNI", "Nombre", "Usuario", "Rol", "Información Extra"};

        // 2. Pedimos la matriz al sistema
        Object[][] datos = sistema.listarUsuariosParaTabla();

        // 3. Creamos el modelo y lo ponemos en la tabla
        DefaultTableModel modelo = new DefaultTableModel(datos, titulos);
        tblUsuarios.setModel(modelo);
    }
    */
    
    public Contrato buscarContrato(String idBuscado) {
        for (Contrato c : this.listaCo) {
            if (c.getIdContrato().equalsIgnoreCase(idBuscado)) {
                return c; 
            }
        }
        return null; 
    }
    
    public void agregarContrato(Contrato nuevoContrato) {
        if (buscarContrato(nuevoContrato.getIdContrato()) != null) {
            System.out.println("Error: Ya existe un contrato con el ID " + nuevoContrato.getIdContrato());      // modifficar para GUI
            return;
        }
        this.listaCo.add(nuevoContrato);
        
        if (nuevoContrato instanceof Venta) {
            nuevoContrato.getPropiedad().setEstado(EstadoPropiedad.VENDIDO);
        } else if (nuevoContrato instanceof Alquiler) {
            nuevoContrato.getPropiedad().setEstado(EstadoPropiedad.ALQUILADO);
        }

        // Sumamos la venta al trabajador para su comisión
        // nuevoContrato.getVendedor().sumarVenta(nuevoContrato.calcularMontoTotal());
        
        System.out.println("Contrato registrado y propiedad actualizada.");     // arreglar para GUI
    }
    
    public void eliminarContrato(String idEliminar) {
        // Reutilizamos el buscar
        Contrato contratoAEliminar = buscarContrato(idEliminar);

        if (contratoAEliminar == null) {
            System.out.println("No se encontró el contrato " + idEliminar);     // modificar par GUI
            return;
        }
        
        contratoAEliminar.getPropiedad().setEstado(EstadoPropiedad.DISPONIBLE);

        // Borramos de la lista
        this.listaCo.remove(contratoAEliminar);
        System.out.println("Contrato eliminado y propiedad liberada.");     // modificar para GUI
    }
}
