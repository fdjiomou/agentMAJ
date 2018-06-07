package ca.qc.banq.sqtd.z3950.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Terme {

    @Id
    @Column(name = "terme_id")
    private Integer termeID;

    @ManyToOne
    @JoinColumn(name = "recherche_id")
    @JsonIgnore
    private Recherche recherche;

    @Column(name = "attribut_id")
    private Integer attributBib1;

    @Column(name = "numero_normalise")
    private String numeroNormalise;

    @Column(name = "ouvrage_francophone")
    private Boolean ouvrageFrancophone;   // nullable

    @Column(name = "ouvrage_quebecois")
    private Boolean ouvrageQuebecois;     // nullable


    /*
     * Getters and setters
     */

    public Integer getTermeID() {
        return termeID;
    }

    public void setTermeID(Integer termeID) {
        this.termeID = termeID;
    }

    public Recherche getRecherche() {
        return recherche;
    }

    public void setRecherche(Recherche recherche) {
        this.recherche = recherche;
    }

    public Integer getAttributBib1() {
        return attributBib1;
    }

    public void setAttributBib1(Integer attributBib1) {
        this.attributBib1 = attributBib1;
    }

    public String getTypeNumeroNormalise() {
        switch (attributBib1) {
            case 7: return "ISBN";
            case 8: return "ISSN";
            case 1007: return "Autre";
        }
        return null;
    }

    public String getNumeroNormalise() {
        return numeroNormalise;
    }

    public void setNumeroNormalise(String numeroNormalise) {
        this.numeroNormalise = numeroNormalise;
    }

    public Boolean isOuvrageFrancophone() {
        return ouvrageFrancophone;
    }

    public void setOuvrageFrancophone(Boolean ouvrageFrancophone) {
        this.ouvrageFrancophone = ouvrageFrancophone;
    }

    public Boolean isOuvrageQuebecois() {
        return ouvrageQuebecois;
    }

    public void setOuvrageQuebecois(Boolean ouvrageQuebecois) {
        this.ouvrageQuebecois = ouvrageQuebecois;
    }
}
