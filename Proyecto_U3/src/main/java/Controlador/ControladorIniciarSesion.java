package Controlador;

import conexión.ConnectionMongo;
import Modelo.ModeloIniciarSesion;
import Modelo.ModeloRegistrarUsuario;
import Modelo.ModeloVentaPrincipal;
import Modelo.ModeloVentanaAdmin;
import Vista.Login;
import Vista.RegistroUsuario;
import Vista.VentaPrincipal;
import Vista.VentanaAdmin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.bson.Document;

public class ControladorIniciarSesion implements ActionListener {

    private Login vista;
    private ModeloIniciarSesion modelo;
    private ControladorVentaPrincipal controVP;
    ConnectionMongo mongo = new ConnectionMongo();


    public ControladorIniciarSesion(Login vista, ModeloIniciarSesion modelo) {
        this.vista = vista;
        this.modelo = modelo;

        this.vista.btnLogin.addActionListener((ActionListener) this);
        this.vista.btnRegistrar.addActionListener(this);
        this.vista.ViewContra.addActionListener(this);
    }

    public void starView() {
        vista.setVisible(true);
    }

    private void abrirAdmin() {
        VentanaAdmin vistaA = new VentanaAdmin();
        ModeloVentanaAdmin modeloA = new ModeloVentanaAdmin("", "", "");
        ControladorVentanaAdmin controladorA = new ControladorVentanaAdmin(vistaA, modeloA);
        controladorA.starView();
        vista.setVisible(false);

    }

    private void abrirClient() {
        String loggedEmail = vista.txtUser.getText();
        String loggedPassword = new String(vista.PassContra.getPassword());
        Document userDoc = modelo.getUsuarioDocument(loggedEmail, loggedPassword);

        if (controVP != null && userDoc != null) {
            controVP.setUsuarioActual(userDoc);
            VentaPrincipal vistaPrincipal = new VentaPrincipal();
            ModeloVentaPrincipal modeloPrincipal = new ModeloVentaPrincipal("", "", "");
            controVP = new ControladorVentaPrincipal(vistaPrincipal, modeloPrincipal);
            controVP.setUsuarioActual(userDoc);
            controVP.starView();
            vista.dispose();
        }
    }

    public void btnRegistrar() {
        RegistroUsuario vistaR = new RegistroUsuario();
        ModeloRegistrarUsuario modeloR = new ModeloRegistrarUsuario("", "", "", "", "", 0);
        ControladorRegistrarUsuario controladorR = new ControladorRegistrarUsuario(vistaR, modeloR);
        controladorR.starView();
        vista.setVisible(false);
    }

    public void btnOlvideContra() {

    }

    public void viewPassword() {
        if (vista.ViewContra.isSelected()) {
            vista.PassContra.setEchoChar((char) 0);
        } else {
            vista.PassContra.setEchoChar('•');
        }
    }

    public void validarInicio() {
        String loggedEmail = vista.txtUser.getText();
        String loggedPassword = new String(vista.PassContra.getPassword());

        if (loggedEmail.isEmpty() || loggedPassword.isEmpty()) {
            vista.lbValidacionU.setText("Campos obligatorios");
            vista.lbValidaciónC.setText("Campos obligatorios");
            vista.lbValidacionU.setVisible(true);
            vista.lbValidaciónC.setVisible(true);
        } else {
            modelo.setUsuario(loggedEmail);
            modelo.setContra(loggedPassword);

            vista.lbValidacionU.setVisible(false);
            vista.lbValidaciónC.setVisible(false);

            String role = modelo.Validate(loggedEmail, loggedPassword);
            if (!role.equals("invalid")) {
                if (role.equals("admin")) {
                    abrirAdmin();
                } else if (role.equals("client")) {
                    Document userDoc = modelo.getUsuarioDocument(loggedEmail, loggedPassword);
                    if (userDoc != null) {
                        if (modelo.signin(loggedEmail)) {
                            JOptionPane.showMessageDialog(vista, "Ya tienes una sesión activa");
                        } else {
                            vista.setVisible(false);
                        }
                        openClient(userDoc);
                    }
                }
            } else {
                vista.lbValidacionU.setText("Correo o contraseña inválida");
                vista.lbValidaciónC.setText("Correo o contraseña inválida");
                vista.lbValidacionU.setVisible(true);
                vista.lbValidaciónC.setVisible(true);
            }
        }
    }

    private void openClient(Document userDoc) {
        VentaPrincipal vistaPrincipal = new VentaPrincipal();
        ModeloVentaPrincipal modeloPrincipal = new ModeloVentaPrincipal("", "", "");
        ControladorVentaPrincipal controladorP = new ControladorVentaPrincipal(vistaPrincipal, modeloPrincipal);
        controladorP.setUsuarioActual(userDoc); // Pasamos el documento completo
        controladorP.starView();
        vista.dispose(); // Usamos dispose en lugar de setVisible(false)
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnLogin) {
            validarInicio();
        }
        if (e.getSource() == vista.btnRegistrar) {
            btnRegistrar();
        } else if (e.getSource() == vista.ViewContra) {
            viewPassword();
        }

    }

}
