package cola;

public class NodoDistancia {
    public int vertice;
    public double distancia;

    public NodoDistancia(int vertice, double distancia) {
        this.vertice = vertice;
        this.distancia = distancia;
    }

	public int getVertice() {
		return vertice;
	}

	public void setVertice(int vertice) {
		this.vertice = vertice;
	}

	public double getDistancia() {
		return distancia;
	}

	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}
}
