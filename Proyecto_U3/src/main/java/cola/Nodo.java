package cola;

public class Nodo {

    private NodoDistancia  dato;
    private Nodo next;

    public Nodo(NodoDistancia dato) {
        this.dato = dato;
        this.next = null;
    }

    public NodoDistancia getDato() {
		return dato;
	}

	public void setDato(NodoDistancia dato) {
		this.dato = dato;
	}

	public Nodo getNext() {
		return next;
	}

	public void setNext(Nodo next) {
		this.next = next;
	}

	@Override
    public String toString() {
        return "Nodo [dato=" + dato + ", next=" + next + "]";
    }
}
