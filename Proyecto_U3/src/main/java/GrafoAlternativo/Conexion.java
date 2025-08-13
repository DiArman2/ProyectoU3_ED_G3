package GrafoAlternativo;

public class Conexion {
	public String destino;
	public int precio;

	public Conexion(String destino, int precio) {
		this.destino = destino;
		this.precio = precio;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}
}
