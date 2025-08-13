package Grafos;

import java.awt.Color;
import java.util.LinkedList;

public class VerticeAdy {

    private String nombre;
    private int numVertice;
    private int x, y;
    private LinkedList<Arco> lad;
    private Color color; //

    public VerticeAdy(String nombre, int x, int y, Color color) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.numVertice = -1;
        this.lad = new LinkedList<>();
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumVertice() {
        return numVertice;
    }

    public void setNumVertice(int numVertice) {
        this.numVertice = numVertice;
    }

    public LinkedList<Arco> getListaAdyacencia() {
        return lad;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return nombre + " (" + numVertice + ")";
    }
}
