package ws;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;

@WebService(serviceName = "PCPortableWS")
public class PCPortableService {

    private MongoDBClient mongoDBClient;

    public PCPortableService() {
        mongoDBClient = new MongoDBClient();
    }

    @WebMethod(operationName = "GetPCPortable")
    public PCPortable recupererPC(@WebParam(name = "id") String id) {
        MongoCollection<Document> collection = mongoDBClient.getCollection();
        
        // Convertir le String id en ObjectId
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            // Si l'ID fourni n'est pas un ObjectId valide, renvoyer null ou une exception
            System.out.println("ID invalide : " + id);
            return null;
        }
        
        // Rechercher le document dans la collection
        Document doc = collection.find(new Document("_id", objectId)).first();
        
        if (doc != null) {
            return new PCPortable(
                doc.getObjectId("_id").toHexString(),
                doc.getString("reference"),
                doc.getString("title"),
                doc.getString("description"),
                doc.getString("link"),
                doc.getString("price"),
                doc.getString("marque")
            );
        }
        return null; // ou renvoyer un objet par défaut
    }


    // Méthode pour lister tous les PC portables
    @WebMethod(operationName = "GetAll")
    public List<PCPortable> listePC() {
        List<PCPortable> pcs = new ArrayList<>();
        try {
            MongoCollection<Document> collection = mongoDBClient.getCollection();
            
            // Récupérer tous les documents de la collection
            for (Document doc : collection.find()) {
                // Convertir ObjectId en String
                String id = doc.getObjectId("_id").toString();
                
                PCPortable pc = new PCPortable(
                    id, // Utiliser la valeur en String pour _id
                    doc.getString("reference"),
                    doc.getString("title"),
                    doc.getString("description"),
                    doc.getString("link"),
                    doc.getString("price"),
                    doc.getString("marque")
                );
                pcs.add(pc);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Ajouter un log en cas d'erreur
        }
        return pcs;
    }
    
    
    @WebMethod(operationName = "AddPCPortable")
    public boolean ajouterPC(@WebParam(name = "pc") PCPortable pc) {
        try {
            MongoCollection<Document> collection = mongoDBClient.getCollection();
            
            // Créer un document à partir des données de l'objet PCPortable
            Document doc = new Document()
                    .append("reference", pc.getReference())
                    .append("title", pc.getTitle())
                    .append("description", pc.getDescription())
                    .append("link", pc.getLink())
                    .append("price", pc.getPrice())
                    .append("marque", pc.getMarque());
            
            // Insérer le document dans MongoDB
            collection.insertOne(doc);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Retourner false en cas d'erreur
        }
    }
    
    
    @WebMethod(operationName = "UpdatePCPortable")
    public boolean mettreAJourPC(@WebParam(name = "id") String id, @WebParam(name = "pc") PCPortable pc) {
        try {
            MongoCollection<Document> collection = mongoDBClient.getCollection();

            // Convertir le String id en ObjectId
            ObjectId objectId = new ObjectId(id);

            // Créer un document avec les nouvelles valeurs
            Document updatedDoc = new Document()
                    .append("reference", pc.getReference())
                    .append("title", pc.getTitle())
                    .append("description", pc.getDescription())
                    .append("link", pc.getLink())
                    .append("price", pc.getPrice())
                    .append("marque", pc.getMarque());

            // Effectuer la mise à jour
            collection.updateOne(new Document("_id", objectId), new Document("$set", updatedDoc));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Retourner false en cas d'erreur
        }
    }

    
    @WebMethod(operationName = "DeletePCPortable")
    public boolean supprimerPC(@WebParam(name = "id") String id) {
        try {
            MongoCollection<Document> collection = mongoDBClient.getCollection();

            // Convertir le String id en ObjectId
            ObjectId objectId = new ObjectId(id);

            // Supprimer le document correspondant
            collection.deleteOne(new Document("_id", objectId));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Retourner false en cas d'erreur
        }
    }

    
    @WebMethod(operationName = "FindByMarque")
    public List<PCPortable> rechercherParMarque(@WebParam(name = "marque") String marque) {
        List<PCPortable> pcs = new ArrayList<>();
        try {
            MongoCollection<Document> collection = mongoDBClient.getCollection();
            
            // Rechercher les documents correspondants
            for (Document doc : collection.find(new Document("marque", marque))) {
                PCPortable pc = new PCPortable(
                    doc.getObjectId("_id").toHexString(),
                    doc.getString("reference"),
                    doc.getString("title"),
                    doc.getString("description"),
                    doc.getString("link"),
                    doc.getString("price"),
                    doc.getString("marque")
                );
                pcs.add(pc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pcs;
    }

    
    @WebMethod(operationName = "FindByMaxPrice")
    public List<PCPortable> rechercherParPrixMax(@WebParam(name = "maxPrice") String maxPrice) {
        List<PCPortable> pcs = new ArrayList<>();
        try {
            MongoCollection<Document> collection = mongoDBClient.getCollection();
            
            // Rechercher les documents avec un prix inférieur ou égal au maxPrice
            for (Document doc : collection.find(new Document("price", new Document("$lte", maxPrice)))) {
                PCPortable pc = new PCPortable(
                    doc.getObjectId("_id").toHexString(),
                    doc.getString("reference"),
                    doc.getString("title"),
                    doc.getString("description"),
                    doc.getString("link"),
                    doc.getString("price"),
                    doc.getString("marque")
                );
                pcs.add(pc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pcs;
    }

    

}
