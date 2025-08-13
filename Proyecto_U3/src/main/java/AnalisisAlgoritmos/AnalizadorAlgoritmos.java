package AnalisisAlgoritmos;

import java.util.List;
import java.util.Map;

import GrafoAlternativo.Conexion;
import GrafoAlternativo.MapaConexiones;
import Grafos.GrafoEstaciones;

public class AnalizadorAlgoritmos {

	private GrafoEstaciones grafo;
	private Map<String, List<Conexion>> mapa;

	public AnalizadorAlgoritmos(GrafoEstaciones grafo, MapaConexiones mapa) {
		this.grafo = grafo;
		this.mapa = mapa.getConexiones();
	}

	public long medirTiempoGrafo(String origen, String destino) throws Exception {
		long inicio = System.nanoTime();
		grafo.calcularRutaOptima(origen, destino);
		long fin = System.nanoTime();
		return fin - inicio;
	}

	public long medirTiempoMapa(String origen, String destino) {
		long inicio = System.nanoTime();

		if (mapa.containsKey(origen)) {
			for (Conexion c : mapa.get(origen)) {
				if (c.getDestino().equals(destino)) {
					break;
				}
			}
		}

		long fin = System.nanoTime();
		return fin - inicio;
	}

	public String compararTiempos(String origen, String destino) throws Exception {
		long tiempoGrafo = medirTiempoGrafo(origen, destino);
		long tiempoMapa = medirTiempoMapa(origen, destino);

		return String.format("Tiempo con Grafo: %d ns\nTiempo con Map: %d ns", tiempoGrafo, tiempoMapa);
	}
}
