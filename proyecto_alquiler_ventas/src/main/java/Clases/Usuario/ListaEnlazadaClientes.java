package Clases.Usuario;



public class ListaEnlazadaClientes {
    private NodoCliente cabeza;
    private int contador;

    public NodoCliente getCabeza() {
        return cabeza;
    }

    public void setCabeza(NodoCliente cabeza) {
        this.cabeza = cabeza;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public ListaEnlazadaClientes() {
        this.cabeza = null;
        this.contador = 0;
    }

    public ListaEnlazadaClientes(NodoCliente cabeza, int contador) {
        this.cabeza = cabeza;
        this.contador = contador;
    }
    
    // FUNCIONES
    public void agregarCliente(Cliente c) {
        NodoCliente temp = new NodoCliente();
        temp.setDatosC(c);
        temp.setSgte(null);

        if (this.getCabeza() == null) {
            this.setCabeza(temp);
        } else {
            NodoCliente aux = this.getCabeza();

            while (aux.getSgte() != null) {
                aux = aux.getSgte();
            }

            aux.setSgte(temp);
        }

        this.contador++;
    }
    
    public NodoCliente buscarNodoCliente(String codigo, String tipoDoc) {       // tipoDoc vendrá del ComboBox "DNI" o "RUC"
        NodoCliente actual = this.cabeza;

        while (actual != null) {
            Cliente c = actual.getDatosC(); // Sacamos al cliente genérico

            // OPCIÓN 1: El usuario seleccionó "DNI" en el ComboBox
            if (tipoDoc.equalsIgnoreCase("DNI")) {
                if (c instanceof ClienteNatural) {
                    ClienteNatural natural = (ClienteNatural) c;
                    if (natural.getDatosPersonales().getDNI().equals(codigo)) {
                        return actual; // ¡Encontrado!
                    }
                }
            }

            // OPCIÓN 2: El usuario seleccionó "RUC" en el ComboBox
            else if (tipoDoc.equalsIgnoreCase("RUC")) {
                if (c instanceof ClienteJuridico) {
                    ClienteJuridico empresa = (ClienteJuridico) c;
                    if (empresa.getRUC().equals(codigo)) {
                        return actual;
                    }
                }
            }

            actual = actual.getSgte();
        }

        return null;
    }
    
    public void eliminarCliente(String codigo, String tipoDoc) {
        NodoCliente nodoAEliminar = buscarNodoCliente(codigo, tipoDoc);

        if (nodoAEliminar == null) {
            System.out.println("No se encontró ningún " + tipoDoc + " con el número: " + codigo);   // cambiara para gui
            return;
        }
        if (this.cabeza == nodoAEliminar) {
            this.cabeza = this.cabeza.getSgte();
        } else {
            NodoCliente anterior = this.cabeza;
            while (anterior.getSgte() != nodoAEliminar) {
                anterior = anterior.getSgte();
            }
            anterior.setSgte(nodoAEliminar.getSgte());
        }

        this.contador--;
        System.out.println("Cliente eliminado correctamente.");     // cambiar para gui
    }
    
    
    
}
