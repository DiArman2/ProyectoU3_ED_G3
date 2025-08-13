package Grafos;

public class Vertice {

    private String nombre;
    private int numVertice;

    public Vertice(String x) {
        nombre = x;
        numVertice = -1;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumVertice() {
        return numVertice;
    }

    public void setNumVertice(int numVertice) {
        this.numVertice = numVertice;
    }

    public String nomVertice() {
        return nombre;
    }

    public boolean equals(Vertice n) {
        return this.nombre.equals(n.nombre);
    }

    public void asigVert(int n) {
        numVertice = n;
    }

    @Override
    public String toString() {
        return nombre + " (" + numVertice + ")";
    }
}
