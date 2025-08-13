package GrafoAlternativo;

import java.util.*;

public class MapaConexiones {

	private Map<String, List<Conexion>> conexiones = new HashMap<>();

	public void agregarConexion(String origen, String destino, int precio) {
		conexiones.computeIfAbsent(origen, k -> new ArrayList<>()).add(new Conexion(destino, precio));
		conexiones.computeIfAbsent(destino, k -> new ArrayList<>()).add(new Conexion(origen, precio)); // no dirigido
	}

	public Map<String, List<Conexion>> getConexiones() {
		return conexiones;
	}


}
