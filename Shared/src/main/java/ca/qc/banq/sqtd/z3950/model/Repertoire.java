package ca.qc.banq.sqtd.z3950.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author Mohamed Ben Jemia (mohamed.benjemia@banq.qc.ca)
 * @created 2023-01-11 16:21
 * @project SQTD-GuichetUnique
 */
@Entity
@Table(name = "repertoire")
public class Repertoire {
    @Id
    @Column(name = "repertoire_id")
    private Integer repertoireId;

    @Column(name = "nom")
    private String nom;

    public Integer getRepertoireId() {
        return repertoireId;
    }

    public void setRepertoireId(Integer repertoireId) {
        this.repertoireId = repertoireId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
