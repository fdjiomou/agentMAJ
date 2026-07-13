package ca.qc.banq.sqtd.z3950.model;

import ca.qc.banq.sqtd.z3950.util.TimestampSerializer;
import ca.qc.banq.sqtd.z3950.util.TypeRecherche;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


import java.sql.Timestamp;
import java.time.LocalDateTime;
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

    @OneToMany(mappedBy="recherche")
    private List<RechercheAuthInfo> rechercheAuthInfos;

    private LocalDateTime timestamp;

    @Column(name = "status")
    private int status;

    private LocalDateTime timestampModified;

    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private TypeRecherche type;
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


    @JsonFormat(pattern = TimestampSerializer.DEFAULT_DATETIME_FORMAT)
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @JsonFormat(pattern = TimestampSerializer.DEFAULT_DATETIME_FORMAT)
    public LocalDateTime getTimestampModified() {
        return timestampModified;
    }

    public void setTimestampModified(LocalDateTime timestampModified) {
        this.timestampModified = timestampModified;
    }

    public TypeRecherche getType() {
        return type;
    }

    public void setType(TypeRecherche typeRecherche) {
        this.type = typeRecherche;
    }

    public List<RechercheAuthInfo> getRechercheAuthInfos() {
        return rechercheAuthInfos;
    }

    public void setRechercheAuthInfos(List<RechercheAuthInfo> rechercheAuthInfos) {
        this.rechercheAuthInfos = rechercheAuthInfos;
    }
}
