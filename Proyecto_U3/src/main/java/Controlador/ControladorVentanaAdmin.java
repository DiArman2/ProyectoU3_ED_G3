package Controlador;

import Grafos.GrafoEstaciones;
import ArbolBinario.ArbolBinarioBusqueda;
import Modelo.Estacion;
import Modelo.ModeloIniciarSesion;
import Modelo.ModeloVentanaAdmin;
import Vista.Login;
import Vista.VentanaAdmin;
import conexión.ConnectionMongo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import listasimple.ListaSimple;
import listasimple.Nodo;
import org.bson.Document;

public class ControladorVentanaAdmin implements ActionListener {

	private VentanaAdmin vista;
	private ModeloVentanaAdmin modelo;
	ConnectionMongo mongo = new ConnectionMongo();

	private GrafoEstaciones grafo;
	private ArbolBinarioBusqueda arbol;
	private ListaSimple lista;

	public ControladorVentanaAdmin(VentanaAdmin vista, ModeloVentanaAdmin modelo) {
		this.vista = vista;
		this.modelo = modelo;
		this.grafo = new GrafoEstaciones();
		this.arbol = new ArbolBinarioBusqueda();

		// Carga las estaciones desde Mongo a estructuras propias al iniciar:
		cargarEstructurasDesdeMongo();

		// INICIALIZAR LOS BOTONES
		this.vista.btnAgregar.addActionListener(this);
		this.vista.btnEliminar.addActionListener(this);
		this.vista.btnSalir.addActionListener(this);
		this.vista.btnAggConex.addActionListener(this);
		// Cargar los combos al inicio
		actualizarComboBoxEstaciones();
		cargarConexionesDesdeMongo();
	}

	private void cargarEstructurasDesdeMongo() {
		mongo.setNameCollection("Estaciones");
		for (Document doc : mongo.readDocument(new Document())) {
			String nombre = doc.getString("nombre");
			grafo.agregarEstacion(nombre);
			try {
				arbol.insertar(new Estacion(nombre));
			} catch (Exception ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(vista, "Error al insertar estación: " + ex.getMessage());
			}
		}
	}

	private void cargarConexionesDesdeMongo() {
		mongo.setNameCollection("Conexiones");
		for (Document doc : mongo.readDocument(new Document())) {
			String origen = doc.getString("origen");
			String destino = doc.getString("destino");
			int precio = doc.getInteger("precio", 0);
			grafo.agregarConexion(origen, destino, precio);
		}
	}

	public void starView() {
		vista.setVisible(true);
	}

	public ListaSimple obtenerTodosLasEstaciones() {
		mongo.setNameCollection("Estaciones");
		ListaSimple nombres = new ListaSimple();
		for (Document doc : mongo.readDocument(new Document())) {
			String nombre = doc.getString("nombre");
			Nodo nodo = new Nodo(nombre);
			nombres.insertarFinal(nodo);
		}
		return nombres;
	}

	public void actualizarComboBoxEstaciones() {
		ListaSimple estaciones = obtenerTodosLasEstaciones();
		vista.cbxOrigen.removeAllItems();
		vista.cbxDestino.removeAllItems();

		Nodo actual = estaciones.getInicio();
		while (actual != null) {
			String nombre = actual.getDato();
			vista.cbxOrigen.addItem(nombre);
			vista.cbxDestino.addItem(nombre);
			actual = actual.getEnlace();
		}
	}

	public void btnGuardar() {
		String nombre = vista.txtNuevaEst.getText().trim();
		if (nombre.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese el nombre de la estación.");
			return;
		}
		if (grafo.contieneEstacion(nombre)) {
			JOptionPane.showMessageDialog(vista, "La estación ya existe");
			return;
		}
		Estacion estacion = new Estacion(nombre);
		try {
			// Persistencia en MongoDB
			mongo.setNameCollection("Estaciones");
			Document doc = new Document("nombre", nombre);
			mongo.createDocument(doc);

			// Actualiza estructuras en memoria
			arbol.insertar(estacion);
			grafo.agregarEstacion(nombre);

			JOptionPane.showMessageDialog(vista, "Estación agregada correctamente.");
			vista.txtNuevaEst.setText("");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(vista, "Error al insertar estación: " + e.getMessage());
		}
		actualizarComboBoxEstaciones();
	}

	public void btnEliminar() {
		String nombre = vista.txtEliminar.getText().trim();
		if (nombre.isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Ingrese la estación a eliminar.");
			return;
		}
		if (!grafo.contieneEstacion(nombre)) {
			JOptionPane.showMessageDialog(vista, "La estación no existe.");
			return;
		}

		try {
			// Elimina de MongoDB
			mongo.setNameCollection("Estaciones");
			mongo.deleteDocument(new Document("nombre", nombre));
			// Eliminar conexiones relacionadas en Mongo
			mongo.setNameCollection("Conexiones");
			mongo.deleteDocument(new Document("origen", nombre));
			mongo.deleteDocument(new Document("destino", nombre));

			// Elimina de estructuras en memoria
			grafo.eliminarEstacion(nombre);
			arbol.eliminar(new Estacion(nombre));

			JOptionPane.showMessageDialog(vista, "Estación eliminada correctamente.");
			vista.txtEliminar.setText("");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(vista, "Error al eliminar estación: " + e.getMessage());
		}
		actualizarComboBoxEstaciones();
	}

	public void btnSalir() {
		Login vistaLogin = new Login();
		ModeloIniciarSesion modeloLogin = new ModeloIniciarSesion();
		ControladorIniciarSesion controlLogin = new ControladorIniciarSesion(vistaLogin, modeloLogin);
		controlLogin.starView();
		vista.setVisible(false);

	}

	public void btnAgregarConexion() {
		String origen = vista.cbxOrigen.getSelectedItem().toString();
		String destino = vista.cbxDestino.getSelectedItem().toString();
		int precio = (int) vista.getSbPrecio().getValue();

		if (origen.equals(destino)) {
			JOptionPane.showMessageDialog(vista, "El origen y destino no pueden ser iguales.");
			return;
		}
		if (precio <= 0) {
			JOptionPane.showMessageDialog(vista, "El precio debe ser mayor que cero.");
			return;
		}
		if (grafo.existeConexion(origen, destino)) {
			JOptionPane.showMessageDialog(vista, "La conexión ya existe.");
			return;
		}
		try {
			// Agregar conexión en el grafo
			grafo.agregarConexion(origen, destino, precio);

			// Guardar en MongoDB
			mongo.setNameCollection("Conexiones");
			Document doc = new Document("origen", origen).append("destino", destino).append("precio", precio);
			mongo.createDocument(doc);

			JOptionPane.showMessageDialog(vista, "Conexión agregada correctamente.");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(vista, "Error al agregar conexión: " + e.getMessage());
		}

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.btnAgregar) {
			btnGuardar();
		}
		if (e.getSource() == vista.btnEliminar) {
			btnEliminar();
		}
		if (e.getSource() == vista.btnSalir) {
			btnSalir();
		}
		if (e.getSource() == vista.btnAggConex) {
			btnAgregarConexion();
		}
	}
}
