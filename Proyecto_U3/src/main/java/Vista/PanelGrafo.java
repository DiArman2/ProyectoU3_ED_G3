package Vista;

import javax.swing.*;

import listasimple.ListaSimple;
import listasimple.Nodo;

import java.awt.*;
import java.util.*;
import java.util.List;

public class PanelGrafo extends JPanel {
	 public PanelGrafo PanelGrafo;
    private Set<String> nodos = new HashSet<>();
    private Map<String, List<String>> conexiones = new HashMap<>();
    private String nodoResaltado = null;
    private Set<String> rutaResaltada = new HashSet<>();

    public PanelGrafo() {
        setBackground(Color.WHITE);
    }

    // Métodos para actualizar el grafo y resaltar nodos/rutas
    public void actualizarGrafo(Set<String> nodos, Map<String, List<String>> conexiones) {
        this.nodos = new HashSet<>(nodos);
        this.conexiones = new HashMap<>(conexiones);
        this.nodoResaltado = null;
        this.rutaResaltada.clear();
        repaint();
    }

    public void resaltarNodo(String nombre) {
        this.nodoResaltado = nombre;
        this.rutaResaltada.clear();
        repaint();
    }

    public void resaltarRuta(ListaSimple ruta) {
        this.nodoResaltado = null;
        this.rutaResaltada = new HashSet<>();

        Nodo actual = ruta.getInicio();
        while (actual != null) {
            String dato = String.valueOf(actual.getDato()); 
            this.rutaResaltada.add(dato);
            actual = actual.getEnlace();
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (nodos.isEmpty()) return;

        Map<String, Point> posiciones = new HashMap<>();
        int n = nodos.size();
        int cx = getWidth() / 2, cy = getHeight() / 2;
        int r = Math.min(cx, cy) - 50;
        int i = 0;
        for (String nombre : nodos) {
            double angle = 2 * Math.PI * i / n;
            int x = (int) (cx + r * Math.cos(angle));
            int y = (int) (cy + r * Math.sin(angle));
            posiciones.put(nombre, new Point(x, y));
            i++;
        }

        // Dibuja conexiones
        for (String origen : conexiones.keySet()) {
            for (String destino : conexiones.get(origen)) {
                Point a = posiciones.get(origen);
                Point b = posiciones.get(destino);
                if (a != null && b != null) {
                    if (rutaResaltada.contains(origen) && rutaResaltada.contains(destino)) {
                        g.setColor(Color.GREEN.darker());
                        ((Graphics2D) g).setStroke(new BasicStroke(3));
                    } else {
                        g.setColor(Color.LIGHT_GRAY);
                        ((Graphics2D) g).setStroke(new BasicStroke(1));
                    }
                    g.drawLine(a.x, a.y, b.x, b.y);
                }
            }
        }

        // Dibuja nodos
        for (String nombre : nodos) {
            Point p = posiciones.get(nombre);
            if (p == null) continue;
            if (nombre.equals(nodoResaltado)) {
                g.setColor(Color.YELLOW);
            } else if (rutaResaltada.contains(nombre)) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(Color.CYAN);
            }
            g.fillOval(p.x - 20, p.y - 20, 40, 40);
            g.setColor(Color.BLACK);
            g.drawOval(p.x - 20, p.y - 20, 40, 40);
            g.drawString(nombre, p.x - 10, p.y + 5);
        }
    }
}
