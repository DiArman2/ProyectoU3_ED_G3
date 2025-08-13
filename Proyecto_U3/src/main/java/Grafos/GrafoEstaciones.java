package Grafos;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import listasimple.ListaSimple;
import listasimple.Nodo;

public class GrafoEstaciones {
	private GrafoAdcia grafo;
	private int numVerts;
	private Map<String, Integer> indiceEstaciones; // Para búsqueda rápida

	public GrafoEstaciones() {
		grafo = new GrafoAdcia(false); // Grafo no dirigido por defecto
		indiceEstaciones = new HashMap<>();
		numVerts = 0;
	}

	public boolean contieneEstacion(String nombre) {
		return indiceEstaciones.containsKey(nombre);
	}

	public void agregarEstacion(String nombre) {
		if (!contieneEstacion(nombre)) {
			grafo.nuevoVertice(nombre, 0, 0, Color.BLACK);
			indiceEstaciones.put(nombre, numVerts++);
		}
	}

	public void eliminarEstacion(String nombre) {
		Integer index = indiceEstaciones.get(nombre);
		if (index != null) {
			// Eliminar arcos relacionados
			for (VerticeAdy v : grafo.getVertices()) {
				v.getListaAdyacencia().removeIf(arco -> arco.getDestino() == index);
			}

			// Eliminar el vértice
			grafo.getVertices().remove((int) index);
			indiceEstaciones.remove(nombre);
			numVerts--;

			// Actualizar índices
			indiceEstaciones.clear();
			for (int i = 0; i < grafo.getVertices().size(); i++) {
				VerticeAdy v = grafo.getVertices().get(i);
				indiceEstaciones.put(v.getNombre(), i);
			}
		}
	}
	public String calcularRutaOptimaComoTexto(String origen, String destino) throws Exception {
		Integer ini = indiceEstaciones.get(origen);
		Integer fin = indiceEstaciones.get(destino);
		if (ini == null || fin == null) {
			throw new Exception("Estación no existe");
		}

		PriorityQueue<NodoDistancia> cola = new PriorityQueue<>();
		double[] distancias = new double[numVerts];
		int[] predecesores = new int[numVerts];

		Arrays.fill(distancias, Double.POSITIVE_INFINITY);
		Arrays.fill(predecesores, -1);

		distancias[ini] = 0;
		cola.add(new NodoDistancia(ini, 0));

		while (!cola.isEmpty()) {
			NodoDistancia actual = cola.poll();
			if (actual.vertice == fin)
				break;
			if (actual.distancia > distancias[actual.vertice])
				continue;

			for (Arco arco : grafo.getVertices().get(actual.vertice).getListaAdyacencia()) {
				double nuevaDist = distancias[actual.vertice] + arco.getPeso();
				if (nuevaDist < distancias[arco.getDestino()]) {
					distancias[arco.getDestino()] = nuevaDist;
					predecesores[arco.getDestino()] = actual.vertice;
					cola.add(new NodoDistancia(arco.getDestino(), nuevaDist));
				}
			}
		}

		if (distancias[fin] == Double.POSITIVE_INFINITY) {
			return "No hay ruta disponible entre " + origen + " y " + destino;
		}

		ListaSimple ruta = new ListaSimple();
		for (int v = fin; v != -1; v = predecesores[v]) {
			String nombreEstacion = grafo.getVertices().get(v).getNombre();
			ruta.insertarInicio(new Nodo(nombreEstacion));
		}

		StringBuilder rutaTexto = new StringBuilder();
		Nodo aux = ruta.getInicio();
		while (aux != null) {
			rutaTexto.append(aux.getDato());
			aux = aux.getEnlace();
			if (aux != null) {
				rutaTexto.append(" → ");
			}
		}

		return "Ruta más barata: " + rutaTexto + "\nCosto total: " + distancias[fin];
	}
	
	public ListaSimple calcularRutaOptima(String origen, String destino) throws Exception {
		Integer ini = indiceEstaciones.get(origen);
		Integer fin = indiceEstaciones.get(destino);
		if (ini == null || fin == null) {
			throw new Exception("Estación no existe");
		}

		PriorityQueue<NodoDistancia> cola = new PriorityQueue<>();
		double[] distancias = new double[numVerts];
		int[] predecesores = new int[numVerts];

		Arrays.fill(distancias, Double.POSITIVE_INFINITY);
		Arrays.fill(predecesores, -1);

		distancias[ini] = 0;
		cola.add(new NodoDistancia(ini, 0));

		while (!cola.isEmpty()) {
			NodoDistancia actual = cola.poll();

			if (actual.vertice == fin)
				break;

			if (actual.distancia > distancias[actual.vertice])
				continue;

			for (Arco arco : grafo.getVertices().get(actual.vertice).getListaAdyacencia()) {
				double nuevaDist = distancias[actual.vertice] + arco.getPeso();
				if (nuevaDist < distancias[arco.getDestino()]) {
					distancias[arco.getDestino()] = nuevaDist;
					predecesores[arco.getDestino()] = actual.vertice;
					cola.add(new NodoDistancia(arco.getDestino(), nuevaDist));
				}
			}
		}

		return reconstruirRuta(predecesores, distancias, fin);
	}

	private ListaSimple reconstruirRuta(int[] predecesores, double[] distancias, int destino) {
		ListaSimple ruta = new ListaSimple();

		if (predecesores[destino] == -1 && distancias[destino] == Double.POSITIVE_INFINITY) {
			return ruta; // Ruta vacía: no existe camino
		}

		for (int at = destino; at != -1; at = predecesores[at]) {
			String nombreEstacion = grafo.getVertices().get(at).getNombre();
			ruta.insertarInicio(new Nodo(nombreEstacion));
		}

		return ruta;
	}

	public void agregarConexion(String origen, String destino, int peso) {
		try {
			grafo.nuevoArco(origen, destino, peso);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean existeConexion(String origen, String destino) {
		Integer idxOrigen = indiceEstaciones.get(origen);
		Integer idxDestino = indiceEstaciones.get(destino);

		if (idxOrigen == null || idxDestino == null) {
			return false; // Alguno de los dos no existe
		}

		// Revisar en la lista de adyacencia del origen
		for (Arco arco : grafo.getVertices().get(idxOrigen).getListaAdyacencia()) {
			if (arco.getDestino() == idxDestino) {
				return true;
			}
		}
		return false;
	}

	private static class NodoDistancia implements Comparable<NodoDistancia> {
		int vertice;
		double distancia;

		public NodoDistancia(int vertice, double distancia) {
			this.vertice = vertice;
			this.distancia = distancia;
		}

		@Override
		public int compareTo(NodoDistancia otro) {
			return Double.compare(this.distancia, otro.distancia);
		}
	}

	public Set<String> getNodos() {
		Set<String> nodos = new HashSet();
		for (VerticeAdy v : grafo.getVertices()) {
			nodos.add(v.getNombre());
		}
		return nodos;
	}

	public Map<String, List<String>> getConexiones() {
		Map<String, List<String>> conexiones = new HashMap<>();
		for (VerticeAdy v : grafo.getVertices()) {
			List<String> destinos = new ArrayList();
			for (Arco arco : v.getListaAdyacencia()) {
				// El destino es un índice, buscamos el nombre del vértice destino
				String nombreDestino = grafo.getVertices().get(arco.getDestino()).getNombre();
				destinos.add(nombreDestino);
			}
			conexiones.put(v.getNombre(), destinos);
		}
		return conexiones;
	}
}
