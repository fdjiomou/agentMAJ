package ca.qc.banq.sqtd.z3950.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "Recherche_auth_info")
public class RechercheAuthInfo {
    @Id
    @Column(name = "info_id")
    private Integer infoId;

    @ManyToOne
    @JoinColumn(name = "recherche_id")
    @JsonIgnore
    private Recherche recherche;

    @OneToMany(mappedBy="rechercheAuthInfo")
    private List<ResultatAuth> resultats;

    @Column(name = "repertoire")
    private Integer repertoire;

    @Column(name= "recherche")
    private String rechercheStr;

    @Column(name= "pqfquery")
    private String expressionPqf;

    public Integer getInfoId() {
        return this.infoId;
    }

    public void setInfoId(Integer infoId) {
        this.infoId = infoId;
    }

    public Recherche getRecherche() {
        return recherche;
    }

    public void setRecherche(Recherche recherche) {
        this.recherche = recherche;
    }

    public List<ResultatAuth> getResultats() {
        return resultats;
    }

    public void setResultats(List<ResultatAuth> resultats) {
        this.resultats = resultats;
    }

    public Integer getRepertoire() {
        return repertoire;
    }

    public void setRepertoire(Integer repertoire) {
        this.repertoire = repertoire;
    }

    public String getRechercheStr() {
        return rechercheStr;
    }

    public void setRechercheStr(String rechercheStr) {
        this.rechercheStr = rechercheStr;
    }

    public String getExpressionPqf() {
        return expressionPqf;
    }

    public void setExpressionPqf(String expressionPqf) {
        this.expressionPqf = expressionPqf;
    }

    public String getNomRepertoire() {
        switch (repertoire) {
            case 1: return "TOUS";
            case 2: return "FAUTOR";
            case 3: return "VMJ";
            case 4: return "BANQ";

        }
        return null;
    }
}
