package cola;

public class Cola {

    private Nodo head;
    private Nodo tail;

    public Cola() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void enqueue(NodoDistancia dato) {
        Nodo nuevo = new Nodo(dato);

        if (head == null || head.getDato().distancia > dato.distancia) {
            // Inserta al inicio
            nuevo.setNext(head);
            head = nuevo;
        } else {
            Nodo actual = head;
            // Busca el lugar correcto para insertar ordenado
            while (actual.getNext() != null && actual.getNext().getDato().distancia <= dato.distancia) {
                actual = actual.getNext();
            }
            nuevo.setNext(actual.getNext());
            actual.setNext(nuevo);
        }
    }

    public NodoDistancia dequeue() {
        if (head == null) {
            throw new RuntimeException("Cola vacía");
        }
        NodoDistancia dato = head.getDato();
        head = head.getNext();
        if (head == null) {
            tail = null;
        }
        return dato;
    }

    public String visualizar() {
        StringBuilder stringBuilder = new StringBuilder();
        Nodo aux = head;
        for (aux = head; aux != null; aux = aux.getNext()) {
            stringBuilder.append(aux.getDato()).append("\n");
        }
        return stringBuilder.toString();
    }

    public Nodo front() {
        return new Nodo(head.getDato());
    }

    public Nodo rear() {
        return new Nodo(tail.getDato());
    }

    public int contarNodos() {
        int contador = 0;
        Nodo actual = head;
        while (actual != null) {
            contador++;
            actual = actual.getNext();
        }
        return contador;
    }

    public Cola moverCola() {
        Cola colaNueva = new Cola();
        while (!isEmpty()) {
            colaNueva.enqueue(dequeue());
        }
        return colaNueva;
    }
}
