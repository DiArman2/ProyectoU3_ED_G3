package Controlador;

import ArbolBinario.ArbolBinarioBusqueda;
import GrafoAlternativo.MapaConexiones;
import Grafos.GrafoEstaciones;
import Modelo.Estacion;
import listasimple.ListaSimple;
import Modelo.ModeloIniciarSesion;
import Modelo.ModeloVentaPrincipal;
import Vista.Login;
import Vista.VentaPrincipal;
import conexión.ConnectionMongo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.bson.Document;

import AnalisisAlgoritmos.AnalizadorAlgoritmos;

public class ControladorVentaPrincipal implements ActionListener {

	private VentaPrincipal vista;
	private ModeloVentaPrincipal modelo;
	ConnectionMongo mongo = new ConnectionMongo();
	private Document usuarioActual;
	private GrafoEstaciones grafo;
	private ArbolBinarioBusqueda arbol;
	private ListaSimple lista;
	private AnalizadorAlgoritmos analizador;
	private MapaConexiones mapa;

	public ControladorVentaPrincipal(VentaPrincipal vista, ModeloVentaPrincipal modelo) {
		this.vista = vista;
		this.modelo = modelo;
		this.usuarioActual = null;

		this.grafo = new GrafoEstaciones();
		this.arbol = new ArbolBinarioBusqueda();
		this.lista = new ListaSimple();
		this.mapa = new MapaConexiones();

		mongo.createConecction();
		cargarEstructurasDesdeMongo();
		actualizarComboBoxEstaciones();
		actualizarPanelGrafo();
		cargarConexionesDesdeMongo();
		analizador = new AnalizadorAlgoritmos(grafo, mapa);
		this.vista.btnAnalizar.addActionListener(this);

		this.vista.btnBuscar.addActionListener(this);
		this.vista.btnCalcular.addActionListener(this);
		this.vista.BtnSalir.addActionListener(this);
		this.vista.btnMejorR.addActionListener(this);

	}

	public void starView() {
		vista.setVisible(true);
	}

	private void actualizarPanelGrafo() {
		Set<String> nodos = grafo.getNodos();
		Map<String, List<String>> conexiones = grafo.getConexiones();
		vista.PanelGrafo.actualizarGrafo(nodos, conexiones);
	}

	private void cargarConexionesDesdeMongo() {
		mongo.setNameCollection("Conexiones");
		for (Document doc : mongo.readDocument(new Document())) {
			String origen = doc.getString("origen");
			String destino = doc.getString("destino");
			int precio = doc.getInteger("precio", 0); // cuidado con el default 0, si es 0 es peso inválido
			if (precio > 0) {
				grafo.agregarConexion(origen, destino, precio);
				mapa.agregarConexion(origen, destino, precio); // aquí llenamos el alternativo
			}

		}
	}

	private void cargarEstructurasDesdeMongo() {
		// Cargar estaciones
		mongo.setNameCollection("Estaciones");
		for (Document doc : mongo.readDocument(new Document())) {
			String nombre = doc.getString("nombre");
			try {
				grafo.agregarEstacion(nombre);
				arbol.insertar(new Estacion(nombre));
			} catch (Exception ex) {
				ex.printStackTrace();
				// Puedes decidir si mostrar un mensaje, ignorar, etc.
			}
		}
		// Cargar conexiones
		mongo.setNameCollection("Conexiones");
		for (Document doc : mongo.readDocument(new Document())) {
			String origen = doc.getString("origen");
			String destino = doc.getString("destino");
			int precio = doc.getInteger("precio", 0);
			grafo.agregarConexion(origen, destino, precio);
		}
	}

	private void actualizarComboBoxEstaciones() {
		mongo.setNameCollection("Estaciones");
		vista.cbxOrigen.removeAllItems();
		vista.CbxDestino.removeAllItems();

		for (Document doc : mongo.readDocument(new Document())) {
			String nombre = doc.getString("nombre");
			vista.cbxOrigen.addItem(nombre);
			vista.CbxDestino.addItem(nombre);
		}
	}

	public void setUsuarioActual(Document usuario) {
		this.usuarioActual = usuario;
	}

	public void btnBuscar() {
		String nombre = vista.txtBuscar.getText().trim();
		if (nombre.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese una estación para buscar.");
			return;
		}
		if (!grafo.contieneEstacion(nombre)) {
			JOptionPane.showMessageDialog(vista, "La estación no existe.");
			return;
		}
		vista.PanelGrafo.resaltarNodo(nombre);
	}

	public void btnCalcular() throws Exception {
		String origen = "";
		if (vista.cbxOrigen.getSelectedItem() != null) {
			origen = vista.cbxOrigen.getSelectedItem().toString();
		}
		String destino = "";
		if (vista.CbxDestino.getSelectedItem() != null) {
			destino = vista.CbxDestino.getSelectedItem().toString();
		}

		if (origen.isEmpty() || destino.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese ambas estaciones (origen y destino).");
			return;
		}

		if (!grafo.contieneEstacion(origen) || !grafo.contieneEstacion(destino)) {
			JOptionPane.showMessageDialog(vista, "Ambas estaciones deben existir en el sistema.");
			return;
		}

		ListaSimple ruta = grafo.calcularRutaOptima(origen, destino);
		if (ruta.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "No hay ruta entre las estaciones seleccionadas.");
			return;
		}

		// Aquí usas tu propia estructura directamente
		vista.PanelGrafo.resaltarRuta(ruta);
	}

	public void btnMostrarRutaMasBarata() {
		try {
			String origen = (String) vista.cbxOrigen.getSelectedItem();
			String destino = (String) vista.CbxDestino.getSelectedItem();

			if (origen == null || destino == null) {
				JOptionPane.showMessageDialog(vista, "Seleccione origen y destino.");
				return;
			}
			if (origen.equals(destino)) {
				JOptionPane.showMessageDialog(vista, "El origen y destino no pueden ser iguales.");
				return;
			}

			String resultadoRuta = grafo.calcularRutaOptimaComoTexto(origen, destino);
			JOptionPane.showMessageDialog(vista, resultadoRuta);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(vista, "Error al calcular la ruta: " + e.getMessage());
		}
	}

	private void manejarBotonAnalizar() {
		try {
			String origen = (String) vista.cbxOrigen.getSelectedItem();
			String destino = (String) vista.CbxDestino.getSelectedItem();

			if (origen == null || destino == null || origen.equals(destino)) {
				JOptionPane.showMessageDialog(vista, "Seleccione estaciones válidas para el análisis.");
				return;
			}

			String resultado = analizador.compararTiempos(origen, destino);
			JOptionPane.showMessageDialog(vista, resultado);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(vista, "Error al analizar: " + ex.getMessage());
		}
	}

	public void btnSalir() {
		Login vistaLogin = new Login();
		ModeloIniciarSesion modeloLogin = new ModeloIniciarSesion();
		ControladorIniciarSesion controlLogin = new ControladorIniciarSesion(vistaLogin, modeloLogin);
		controlLogin.starView();
		vista.setVisible(false);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.btnBuscar) {
			btnBuscar();
		}
		if (e.getSource() == vista.btnCalcular) {
			try {
				btnCalcular();
			} catch (Exception ex) {
				Logger.getLogger(ControladorVentaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
			}
		}
		if (e.getSource() == vista.BtnSalir) {
			btnSalir();
		}
		if (e.getSource() == vista.btnMejorR) {
			btnMostrarRutaMasBarata();
		}
		if (e.getSource() == vista.btnAnalizar) {
			manejarBotonAnalizar();
		}

	}

}
