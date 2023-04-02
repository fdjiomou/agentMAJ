package ca.qc.banq.sqtd.z3950.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * @author Mohamed Ben Jemia (mohamed.benjemia@banq.qc.ca)
 * @created 2023-01-11 16:22
 * @project SQTD-GuichetUnique
 */
@Entity
@Table(name = "resultat_auth")
public class ResultatAuth {

    @Id
    @Column(name = "resultat_id")
    private int resultatID;

    @ManyToOne
    @JoinColumn(name = "info_id")
    @JsonIgnore
    private RechercheAuthInfo rechercheAuthInfo;

    @Column(name = "auth_id")
    private Integer authId;

    @Column(name = "repertoire")
    private Integer repertoire;

    public int getResultatID() {
        return resultatID;
    }

    public void setResultatID(int resultatID) {
        this.resultatID = resultatID;
    }

    public RechercheAuthInfo getRechercheAuthInfo() {
        return rechercheAuthInfo;
    }

    public void setRechercheAuthInfo(RechercheAuthInfo rechercheAuthInfo) {
        this.rechercheAuthInfo = rechercheAuthInfo;
    }

    public Integer getAuthId() {
        return authId;
    }

    public void setAuthId(Integer authId) {
        this.authId = authId;
    }

    public Integer getRepertoire() {
        return repertoire;
    }

    public void setRepertoire(Integer repertoire) {
        this.repertoire = repertoire;
    }
}
