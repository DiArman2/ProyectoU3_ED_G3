package Modelo;

import conexión.ConnectionMongo;
import org.bson.Document;

public class ModeloIniciarSesion {

    private String usuario, contra;

    ConnectionMongo mongo = new ConnectionMongo();
    private String correoAdmin = "admin";
    private String contradAdmin = "Admin";
    private String correoClient = "client@gmail.com";
    private String contraClient = "Client";

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContra() {
        return contra;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public String Validate(String correo, String contra) {
        // Limpiar espacios
        correo = correo.trim();
        contra = contra.trim();

        // Verificar admin
        if (correoAdmin.equalsIgnoreCase(correo) && contradAdmin.equals(contra)) {
            return "admin";
        }

        // Buscar cliente (ignorando mayúsculas en el correo)
        mongo.setNameCollection("User");
        Document query = new Document("Correo", new Document("$regex", "^" + correo + "$").append("$options", "i"))
                .append("Contraseña", contra);

        System.out.println("Buscando con: " + query.toJson()); // para depuración

        Document result = mongo.findDocument(query);
        if (result != null) {
            return "client";
        }

        return "invalid";
    }

    public Document getUsuarioDocument(String correo, String contra) {
        mongo.setNameCollection("User");
        Document query = new Document("Correo", correo).append("Contraseña", contra);
        return mongo.findDocument(query);
    }

    public boolean signin(String correo) {
        Document doc = new Document("Correo", correo);
        mongo.setNameCollection("Sesiones");
        boolean sesionExists = !mongo.readDocument(doc).isEmpty();
        System.out.println(sesionExists);
        if (!sesionExists) {
            int sesionID = mongo.readDocument(new Document()).size();
            doc.append("ID", sesionID);
            mongo.createDocument(doc);
            mongo.setNameCollection("Clientes");
            return false;
        }
        return true;
    }
}
