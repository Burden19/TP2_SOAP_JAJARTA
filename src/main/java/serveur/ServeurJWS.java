package serveur;

import jakarta.xml.ws.Endpoint;
import metier.Calculatrice;

public class ServeurJWS {

    public static void main(String[] args) {
        // On publie le service à l'URL suivante :
        String url = "http://127.0.0.1:8080/calculatrice";
        System.out.println("Publication du service Calculatrice à l'adresse : " + url + "?wsdl");
        Endpoint.publish(url, new Calculatrice());
    }
}
