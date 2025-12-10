package Clases.Propiedad;

public class ListaEnlazadaPropiedades {
    private NodoPropiedad cabeza;
    private int contador;

    public NodoPropiedad getCabeza() {
        return cabeza;
    }

    public void setCabeza(NodoPropiedad cabeza) {
        this.cabeza = cabeza;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public ListaEnlazadaPropiedades() {
        this.cabeza = null;
        this.contador = 0;
    }

    public ListaEnlazadaPropiedades(NodoPropiedad cabeza, int contador) {
        this.cabeza = cabeza;
        this.contador = contador;
    }
    
    //FUNCIONES
    public void agregarPropiedad(Propiedad p) {
        NodoPropiedad aux;
        NodoPropiedad temp = new NodoPropiedad();

        temp.setInfo(p);
        temp.setSgte(null);
        temp.setAnt(null);

        if (this.getCabeza() == null) {
            // Lista vacía → temp es la cabeza
            this.setCabeza(temp);
        } else {
            aux = this.getCabeza();
            while (aux.getSgte() != null) {
                aux = aux.getSgte();
            }
            // Insertar al final
            aux.setSgte(temp);
            temp.setAnt(aux);
        }
        this.contador++;
    }
    
    public NodoPropiedad buscarPropiedad(int IDBuscar){
        NodoPropiedad temp = this.cabeza;
        
        while(temp != null){
            if (temp.getInfo().getID() == IDBuscar) {
                return temp;
            }
            temp = temp.getSgte();
        }
        return null;
    }
    

    public void eliminarPropiedad(int idEliminar) {
        NodoPropiedad nodoAEliminar = buscarPropiedad(idEliminar);
        
        if (nodoAEliminar == null) {
            System.out.println("Propiedad con ID " + idEliminar + " no encontrada.");
            return;
        }
        
        if (nodoAEliminar == this.cabeza) {
            this.cabeza = nodoAEliminar.getSgte(); // La cabeza avanza al siguiente

            if (this.cabeza != null) {
                this.cabeza.setAnt(null);
            }
        } else {
            // El nodo anteri9or al que eliminamos debe apuntar al siguiente del que eliminamos
            nodoAEliminar.getAnt().setSgte(nodoAEliminar.getSgte());
            if (nodoAEliminar.getSgte() != null) {
                // El nodo siguiente debe apuntar hacia atrás al anterior del que eliminamos
                nodoAEliminar.getSgte().setAnt(nodoAEliminar.getAnt());
            }
        }
        
        this.contador--;
        System.out.println("Propiedad eliminada correctamente.");
    }
    
    public Object[][] listarPropiedadTabla(){
        int numeroColumnas = 8; //dependiendo la cantidad de atributos a mostrar
        Object[][] matrizDatos = new Object[this.contador][numeroColumnas];
        
        NodoPropiedad aux = this.cabeza;
        int i = 0;
        
        while (aux != null) {            
            Propiedad p = aux.getInfo();
            
            matrizDatos[i][0] = p.getID();
            matrizDatos[i][1] = p.getTipo();
            matrizDatos[i][2] = p.getDireccion();
            matrizDatos[i][3] = p.getTamaño();
            matrizDatos[i][4] = p.getPrecio();
            matrizDatos[i][5] = p.getEstado();
            matrizDatos[i][6] = p.getDescripcción();
            matrizDatos[i][7] = p.getContrato();
            
            aux = aux.getSgte();
            i++;
        }
        return matrizDatos;
    }
    
    /*
        SI NO SABES COMO USAR LA FUNCION DE ARRIBA PARA Q LA 
        METAS A LA TABLA:

                private void cargarTabla() {            ->  EN EL BOTON Q USES PARA CREAR LA TABLA YOQSE
                        // 1. Definir los encabezados de las columnas (Títulos)
                    String[] columnas = {"ID", "Tipo", "Dirección", "Precio ($)", "Estado"};        -> PON TODOS LOS ATRIBUTOS 

                        // 2. Obtener la matriz de datos desde tu lista enlazada
                        // (Asumiendo que 'miSistema' es tu objeto Inmobiliaria y tiene la lista)
                    Object[][] datos = miSistema.getCatalogoPropiedades().listarParaTabla();

                        // 3. Crear el modelo de la tabla
                        // El DefaultTableModel une los datos con los títulos
                    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

                        // 4. Asignar el modelo a tu componente JTable visual
                        // (Asumiendo que tu tabla en el diseño se llama 'tblPropiedades')
                    tblPropiedades.setModel(modelo);
                }
    */
}
