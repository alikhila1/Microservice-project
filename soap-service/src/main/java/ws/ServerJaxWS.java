package ws;

import jakarta.xml.ws.Endpoint;

public class ServerJaxWS {

    public static void main(String[] args) {
        // Publication du service Web sur l'adresse spécifiée
        Endpoint.publish("http://0.0.0.0:8080/PCPortable", new PCPortableService());
        System.out.println("Service déployé avec succès sur l'adresse http://0.0.0.0:8080/PCPortable");
    }
}
