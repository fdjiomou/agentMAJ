package ca.qc.banq.sqtd.z3950.model;

import ca.qc.banq.sqtd.z3950.util.TimestampSerializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@Entity
public class Recherche {

    @Id
    @Column(name = "recherche_id")
    private Integer rechercheID;

    @Column(name = "usager_id")
    private String usagerID;

    @OneToMany(mappedBy="recherche")
    private List<Terme> termes;

    private Timestamp timestamp;
    private int status;

    @Column(name = "timestamp_modified")
    private Timestamp timestampModified;


    /*
     * Getters & setters
     */

    public Integer getRechercheID() {
        return rechercheID;
    }

    public void setRechercheID(Integer rechercheID) {
        this.rechercheID = rechercheID;
    }

    public String getUsagerID() {
        return usagerID;
    }

    public void setUsagerID(String usagerID) {
        this.usagerID = usagerID;
    }

    public List<Terme> getTermes() {
        return termes;
    }

    public void setTermes(List<Terme> termes) {
        this.termes = termes;
    }


    @JsonSerialize(using = TimestampSerializer.class)
    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @JsonSerialize(using = TimestampSerializer.class)
    public Timestamp getTimestampModified() {
        return timestampModified;
    }

    public void setTimestampModified(Timestamp timestampModified) {
        this.timestampModified = timestampModified;
    }
}
