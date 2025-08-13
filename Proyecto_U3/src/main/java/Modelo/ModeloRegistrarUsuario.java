package Modelo;

import Vista.RegistroUsuario;
import conexión.ConnectionMongo;
import javax.swing.JOptionPane;
import org.bson.Document;

public class ModeloRegistrarUsuario {

    private String nombres, correo, contra, cedula, contraR;
    private int edad;
    ConnectionMongo mongo = new ConnectionMongo();

    public ModeloRegistrarUsuario(String nombres, String correo, String contra, String cedula, String contraR, int edad) {
        this.nombres = nombres;
        this.correo = correo;
        this.contra = contra;
        this.cedula = cedula;
        this.contraR = contraR;
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContra() {
        return contra;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getContraR() {
        return contraR;
    }

    public void setContraR(String contraR) {
        this.contraR = contraR;
    }

    public boolean Validate(RegistroUsuario vista) {
        boolean validacion = false;

        // Reiniciar mensajes de error
        vista.lblerrName.setText(" ");
        vista.lblerrPassword.setText(" ");
        vista.lblerrEmail.setText(" ");
        vista.lblerrPasswordC.setText(" ");
        vista.lblerrAge.setText(" ");
        vista.lblerrDni.setText(" ");
        // Validar nombre
        if (getNombres().isBlank()) {
            vista.lblerrName.setText("*Opción obligatoria");
            validacion = true;
        } else if (!getNombres().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
            vista.lblerrName.setText("*Solo letras y espacios");
            validacion = true;
        }

        // Validar DNI
        if (getCedula().isBlank()) {
            vista.lblerrDni.setText("*Opción obligatoria");
            validacion = true;
        } else if (!getCedula().matches("^\\d{10}$")) { // Validar 10 dígitos
            vista.lblerrDni.setText("*Solo dígitos y 10 caracteres");
            validacion = true;
        }

        // Validar correo electrónico
        if (getCorreo().isBlank()) {
            vista.lblerrEmail.setText("*Opción obligatoria");
            validacion = true;
        }

        // Validar contraseña
        if (getContra().isBlank()) {
            vista.lblerrPassword.setText("*Opción obligatoria");
            validacion = true;
        } else if (getContra().length() > 20) {
            vista.lblerrPassword.setText("*Máximo 20 caracteres");
            validacion = true;
        }

        // Validar confirmación de contraseña
        if (getContraR().isBlank()) {
            vista.lblerrPasswordC.setText("*Opción obligatoria");
            validacion = true;
        } else if (getContraR().length() < 8) {
            vista.lblerrPasswordC.setText("*Mínimo 8 caracteres");
            validacion = true;
        } else if (getContraR().length() > 20) {
            vista.lblerrPasswordC.setText("*Máximo 20 caracteres");
            validacion = true;
        } else if (!getContra().equals(getContraR())) {
            vista.lblerrPasswordC.setText("*Las contraseñas no coinciden");
            validacion = true;
        }

        // Validar edad
        if (getEdad() < 16 || getEdad() > 100) {
            vista.lblerrAge.setText("*Tienes que ser mayor de 16 años y menor de 100");
            validacion = true;
        }

        // Devolver el resultado de la validación
        return validacion;
    }

    public boolean save(RegistroUsuario vista) {
        try {
        	mongo.setNameCollection("User");

            boolean hasErrors = false;

            // Verificar si ya existe un usuario con el mismo DNI
            Document filtroDni = new Document("Cedula", getCedula());
            if (mongo.findDocument(filtroDni) != null) {
                vista.lblerrDni.setText("Ya existe un usuario con esta cédula");
                vista.lblerrDni.setVisible(true);
                hasErrors = true;
            } else {
                vista.lblerrDni.setVisible(false);
            }

            // Verificar si ya existe un usuario con el mismo correo
            Document filtroCorreo = new Document("Correo", getCorreo());
            if ( mongo.findDocument(filtroCorreo) != null) {
                vista.lblerrEmail.setText("Ya existe un usuario con este correo");
                vista.lblerrEmail.setVisible(true);
                hasErrors = true;
            } else {
                vista.lblerrEmail.setVisible(false);
            }

            // Crear el nuevo documento si no hay errores
            Document document = new Document()
                    .append("Nombres", getNombres())
                    .append("Cedula", getCedula())
                    .append("Correo", getCorreo())
                    .append("Contraseña", getContra())
                    .append("Edad", getEdad());

            return mongo.createDocument(document);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(vista, "Error al guardar: " + e.getMessage());
            return false;
        }
    }
}
