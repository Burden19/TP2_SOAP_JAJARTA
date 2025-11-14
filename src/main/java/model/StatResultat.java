package model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * Objet de transfert de données (DTO) pour retourner les résultats statistiques.
 */
@XmlRootElement(name = "statistiquesResultat")
@XmlAccessorType(XmlAccessType.FIELD)
public class StatResultat {

    private double somme;
    private double moyenne;
    private double min;
    private double max;

    public StatResultat() {
    }

    // Getters et Setters pour que JAXB puisse remplir les champs
    public double getSomme() { return somme; }
    public void setSomme(double somme) { this.somme = somme; }

    public double getMoyenne() { return moyenne; }
    public void setMoyenne(double moyenne) { this.moyenne = moyenne; }

    public double getMin() { return min; }
    public void setMin(double min) { this.min = min; }

    public double getMax() { return max; }
    public void setMax(double max) { this.max = max; }
}
