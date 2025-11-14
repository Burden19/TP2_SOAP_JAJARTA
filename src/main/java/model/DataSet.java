package model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

/**
 * Objet de transfert de données (DTO) pour envoyer une liste de nombres au service web.
 * Les annotations JAXB permettent de le convertir en XML.
 */
@XmlRootElement(name = "dataSet") // Définit le nom de l'élément XML racine
@XmlAccessorType(XmlAccessType.FIELD) // Indique à JAXB d'utiliser les champs directement
public class DataSet {

    @XmlElement(name = "nombre") // Chaque élément de la liste sera une balise <nombre>
    private List<Double> nombres;

    public DataSet() {
    }

    public List<Double> getNombres() {
        return nombres;
    }

    public void setNombres(List<Double> nombres) {
        this.nombres = nombres;
    }
}
