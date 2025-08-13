package listasimple;

public class ListaSimple {

    //Dato
    Nodo inicio;

    //Constructor
    public ListaSimple() {
        inicio = null;
    }

    //Operaciones
    public void insertarInicio(Nodo e1) {//Método para ingresar un nuevo nodo al inicio de la lista
        Nodo nuevo = new Nodo(e1.getDato());//se crea un nuevo nodo con un dato que se pasó por parámetros
        if (inicio != null) {
            nuevo.setEnlace(inicio);//si el inicio no está vacío se inserta el enlace que tenía el inicio al nuevo nodo
        }
        inicio = nuevo;//este nuevo nodo ya construído con dato y enlace se lo coloca en inicio.
    }

    public void insertarFinal(Nodo e1) {
        Nodo nuevo = new Nodo(e1.getDato());
        Nodo actual = inicio;
        if (inicio == null) {
            inicio = nuevo;
        } else {
            while (actual.getEnlace() != null) {
                actual = actual.getEnlace();
            }
            actual.setEnlace(nuevo);
        }
    }

    public int contarNodos() {
        int contador = 0;
        Nodo actual = inicio;
        while (actual != null) {
            contador++;
            actual = actual.getEnlace();
        }
        return contador;
    }

    public void insertarEnPosicion(Nodo e1, int posicion) {
        Nodo nuevo = new Nodo(e1.getDato());

        if (posicion <= 0 || inicio == null) {
            // Si la posición es 0 o negativa, o la lista está vacía, insertar al inicio
            nuevo.setEnlace(inicio);
            inicio = nuevo;
        } else {
            Nodo actual = inicio;
            int indice = 0;
            // Recorre hasta el nodo anterior a la posición deseada
            while (actual.getEnlace() != null && indice < posicion - 1) {
                actual = actual.getEnlace();
                indice++;
            }
            // Inserta el nuevo nodo en la posición deseada
            nuevo.setEnlace(actual.getEnlace());
            actual.setEnlace(nuevo);
        }
    }

    public boolean isEmpty() {
        return inicio == null;
    }

    public void mostrarLista() {
        Nodo aux = inicio;
        for (aux = inicio; aux != null; aux = aux.getEnlace()) {
            System.out.print(aux.getDato() + " -> ");
        }
        System.out.println("null");
    }

    public Nodo buscarNodo(String buscado) {
        Nodo encontrado = null;
        for (Nodo aux = inicio; aux != null && encontrado == null; aux = aux.getEnlace()) {
            if (aux.getDato().equalsIgnoreCase(buscado)) {
                encontrado = aux;
            }
        }
        return encontrado;
    }

    public boolean buscar(String nombre) {
        boolean encontrado = false;
        for (Nodo aux = inicio; aux != null && !encontrado; aux = aux.getEnlace()) {
            if (aux.getDato().equalsIgnoreCase(nombre)) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    public Nodo eliminarInicio() {
        Nodo nodoEliminado = inicio;
        if (inicio != null) {
            inicio = inicio.getEnlace();
            nodoEliminado.setEnlace(null);;
        }
        return nodoEliminado;
    }

    public Nodo eliminarFinal() {
        Nodo nodoEliminado = inicio;
        if (inicio == null) {
            return nodoEliminado;
        }
        if (inicio.getEnlace() == null) {
            inicio = null;
            return nodoEliminado;
        }
        Nodo actual = inicio;
        while (actual.getEnlace() != null) {
            actual = actual.getEnlace();
        }
        nodoEliminado = actual.getEnlace();
        actual.setEnlace(null);
        return nodoEliminado;
    }

    public Nodo getInicio() {
        return inicio;
    }

    public boolean eliminarNodo(String dato) {
        Nodo anterior = null, actual = inicio;
        boolean encontrado = false;

        while (actual != null && !encontrado) {
            if (actual.getDato().equals(dato)) {
                encontrado = true;
            } else {
                anterior = actual;
                actual = actual.getEnlace();
            }
        }

        if (encontrado) {
            if (actual == inicio) {
                inicio = inicio.getEnlace();
            } else {
                anterior.setEnlace(actual.getEnlace());
            }
            actual.setEnlace(null);
        }
        return encontrado;
    }
}
