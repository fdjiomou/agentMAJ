package ca.qc.banq.sqtd.z3950.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;

@Entity
public class Resultat {

    @Id
    @Column(name = "resultat_id")
    private int resultatID;

    @ManyToOne
    @JoinColumn(name = "terme_id")
    @JsonIgnore
    private Terme terme;

    @Column(name = "biblio_id")
    private int biblioID;

    @Column(name = "niveau_traitement")
    private int niveauTraitement;

    @Column(name = "notice_principale")
    private Boolean noticePrincipale;


    /*
     * Getters and setters
     */

    public int getResultatID() {
        return resultatID;
    }

    public void setResultatID(int resultatID) {
        this.resultatID = resultatID;
    }

    public Terme getTerme() {
        return terme;
    }

    public void setTerme(Terme terme) {
        this.terme = terme;
    }

    public int getBiblioID() {
        return biblioID;
    }

    public void setBiblioID(int biblioID) {
        this.biblioID = biblioID;
    }

    public int getNiveauTraitement() {
        return niveauTraitement;
    }

    public void setNiveauTraitement(int niveauTraitement) {
        this.niveauTraitement = niveauTraitement;
    }

    public Boolean isNoticePrincipale() {
        return noticePrincipale;
    }

    public void setNoticePrincipale(Boolean noticePrincipale) {
        this.noticePrincipale = noticePrincipale;
    }
}
