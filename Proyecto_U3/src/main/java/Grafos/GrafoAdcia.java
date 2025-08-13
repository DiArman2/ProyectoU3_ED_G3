package Grafos;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GrafoAdcia {
    private ArrayList<VerticeAdy> vertices;
    private Map<String, Integer> indiceVertices; // Mapa para búsqueda rápida
    private boolean esDirigido;

    public GrafoAdcia() {
        this(false); // Por defecto no dirigido
    }

    public GrafoAdcia(boolean esDirigido) {
        vertices = new ArrayList<>();
        indiceVertices = new HashMap<>();
        this.esDirigido = esDirigido;
    }

    public void nuevoVertice(String nombre, int x, int y, Color color) {
        if (!indiceVertices.containsKey(nombre)) {
            VerticeAdy v = new VerticeAdy(nombre, x, y, color);
            v.setNumVertice(vertices.size());
            vertices.add(v);
            indiceVertices.put(nombre, v.getNumVertice());
        }
    }

    public void nuevoArco(String origen, String destino, int peso) throws Exception {
        Integer i = indiceVertices.get(origen);
        Integer j = indiceVertices.get(destino);
        
        if (i == null || j == null) {
            throw new Exception("Vértice no existe");
        }
        
        vertices.get(i).getListaAdyacencia().add(new Arco(j, peso));
        
        if (!esDirigido) {
            vertices.get(j).getListaAdyacencia().add(new Arco(i, peso));
        }
    }

    public int numVertice(String nombre) {
        return indiceVertices.getOrDefault(nombre, -1);
    }

    public ArrayList<VerticeAdy> getVertices() {
        return vertices;
    }
    
    // Métodos adicionales mejorados
    
    public boolean eliminarVertice(String nombre) {
        Integer index = indiceVertices.get(nombre);
        if (index == null) return false;
        
        // Eliminar arcos relacionados
        for (VerticeAdy v : vertices) {
            v.getListaAdyacencia().removeIf(arco -> arco.getDestino() == index);
        }
        
        // Eliminar el vértice
        vertices.remove((int)index);
        indiceVertices.remove(nombre);
        
        // Actualizar índices
        for (int i = index; i < vertices.size(); i++) {
            VerticeAdy v = vertices.get(i);
            v.setNumVertice(i);
            indiceVertices.put(v.getNombre(), i);
        }
        
        return true;
    }
    
    public boolean eliminarArco(String origen, String destino) {
        Integer i = indiceVertices.get(origen);
        Integer j = indiceVertices.get(destino);
        if (i == null || j == null) return false;
        
        boolean removed = vertices.get(i).getListaAdyacencia()
            .removeIf(arco -> arco.getDestino() == j);
            
        if (!esDirigido) {
            vertices.get(j).getListaAdyacencia()
                .removeIf(arco -> arco.getDestino() == i);
        }
        
        return removed;
    }
    
    public boolean existeArco(String origen, String destino) {
        Integer i = indiceVertices.get(origen);
        Integer j = indiceVertices.get(destino);
        if (i == null || j == null) return false;
        
        return vertices.get(i).getListaAdyacencia().stream()
            .anyMatch(arco -> arco.getDestino() == j);
    }
}
