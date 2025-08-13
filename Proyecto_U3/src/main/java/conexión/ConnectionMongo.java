package conexión;

import com.mongodb.MongoException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.ArrayList;
import org.bson.Document;

public class ConnectionMongo {

    private String nameDatabase = "Proyecto";
    private String nameCollection = "User";//Creamos el nombre de la colleccion
    private MongoDatabase mongoDatabase = null;
    MongoCollection<Document> collection;

    public void setNameCollection(String nameCollection) {
        this.nameCollection = nameCollection;
    }

    public ConnectionMongo() {
        try {
            mongoDatabase = createConecction();
            if (mongoDatabase != null) {
                System.out.println("Base de datos conectada correctamente");
                System.out.println("Nombre de la base de datos: " + mongoDatabase.getName());

                System.out.println("Colecciones disponibles:");
                for (String name : mongoDatabase.listCollectionNames()) {
                    System.out.println("- " + name);
                }
            }
        } catch (Exception e) {
            System.err.println("Error en el constructor de ConnectionMongo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public MongoDatabase createConecction() {
        try {
            MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017/");
            mongoDatabase = mongoClient.getDatabase(nameDatabase);
            System.out.println("Conexión establecida con la base de datos: " + nameDatabase);
        } catch (MongoException e) {
            System.err.println("Error al conectar con MongoDB: " + e.getMessage());
        }
        return mongoDatabase;
    }

    public boolean createDocument(Document document) {
        try {
            mongoDatabase = createConecction();
            if (mongoDatabase != null) {
                System.out.println(nameCollection);
                MongoCollection<Document> collection = mongoDatabase.getCollection(nameCollection);
                collection.insertOne(document);  // Inserta el documento en la colección "Viajes"
                return true;
            }
        } catch (MongoException e) {
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Document> readDocument(Document document) {
        ArrayList<Document> results = new ArrayList<>();
        try {
            if (mongoDatabase == null) {
                mongoDatabase = createConecction();  // Reconectar si es necesario
            }
            MongoCollection<Document> collectionResult = mongoDatabase.getCollection(nameCollection);
            collectionResult.find(document).into(results);
            System.out.println("Documentos leídos: " + results.size()); // Añadir log
            for (Document doc : results) {
                System.out.println(doc.toJson()); // Imprimir documentos leídos
            }
        } catch (MongoException e) {
            System.err.println("Error al leer documentos: " + e.getMessage());
        }
        return results;
    }

    public boolean updateDocument(Document filtro, Document newDocument) {
        try {
            mongoDatabase = createConecction();
            if (mongoDatabase != null) {
                MongoCollection<Document> collection = mongoDatabase.getCollection(nameCollection);
                // Asegúrate de que newDocument esté envuelto en el operador $set
                collection.updateOne(filtro, new Document("$set", newDocument));
                return true; // Actualización exitosa
            }
        } catch (MongoException e) {
            e.printStackTrace();
        }
        return false; // En caso de fallo
    }

    public boolean deleteDocument(Document document) {
        try {
            mongoDatabase = createConecction();
            if (mongoDatabase != null) {
                MongoCollection<Document> collection = mongoDatabase.getCollection(nameCollection);
                collection.deleteOne(document);
            }
        } catch (MongoException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Document findDocument(Document filtro) {
        MongoCollection<Document> collection = null;
        try {
            mongoDatabase = createConecction();
            if (mongoDatabase != null) {
                collection = mongoDatabase.getCollection(nameCollection);  // Se obtiene la colección de la base de datos
                return collection.find(filtro).first();  // Encuentra el primer documento que coincida con el filtro
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;  // Si no se encuentra ningún documento, se retorna null
    }
}
