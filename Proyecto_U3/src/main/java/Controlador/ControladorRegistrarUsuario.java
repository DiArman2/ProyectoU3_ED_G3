package Controlador;

import Modelo.ModeloIniciarSesion;
import Modelo.ModeloRegistrarUsuario;
import Vista.Login;
import Vista.RegistroUsuario;
import conexión.ConnectionMongo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControladorRegistrarUsuario implements ActionListener {

    private RegistroUsuario vista;
    private ModeloRegistrarUsuario modelo;
    ConnectionMongo mongo = new ConnectionMongo();


    public ControladorRegistrarUsuario(RegistroUsuario vista, ModeloRegistrarUsuario modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.vista.BtnLogin.addActionListener(this);
        this.vista.BtnRegister.addActionListener(this);
    }

    public void starView() {
        vista.setVisible(true);
    }

    private void btnRegister() {
        try {
            // Obtener datos de la vista y asignarlos al modelo
            modelo.setNombres(vista.txtName.getText().trim());
            modelo.setCedula(vista.txtDni.getText().trim());
            modelo.setCorreo(vista.txtEmail.getText().trim());
            modelo.setContra(new String(vista.pasPassword.getPassword()).trim());
            modelo.setContraR(new String(vista.pasPasswordC.getPassword()).trim());
            modelo.setEdad((int) vista.spnAge.getValue());

            // Validar datos
            if (modelo.Validate(vista)) {
                JOptionPane.showMessageDialog(vista, "Corrige los errores antes de continuar");
                return;
            }

            // Guardar en la base de datos si los datos son válidos
            if (modelo.save(vista)) {
                JOptionPane.showMessageDialog(vista, "Registro exitoso");
                limpiarCampos();
                btnLogin();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al guardar en la base de datos");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(vista, "Error inesperado: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        vista.txtName.setText("");
        vista.txtDni.setText("");
        vista.txtEmail.setText("");
        vista.pasPassword.setText("");
        vista.pasPasswordC.setText("");
        vista.spnAge.setValue(16);
    }

    private void btnLogin() {
        // Configurar vista de inicio de sesión
        Login vistaLogin = new Login();
        ModeloIniciarSesion modeloLogin = new ModeloIniciarSesion();
        ControladorIniciarSesion controlLogin = new ControladorIniciarSesion(vistaLogin, modeloLogin);
        controlLogin.starView();
        vista.setVisible(false);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.BtnLogin) {
            btnLogin();
        } else if (e.getSource() == vista.BtnRegister) {
            btnRegister();
        }
    }

}
