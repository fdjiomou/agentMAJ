package ca.qc.banq.sqtd.z3950.repository;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.LinkedList;
import java.util.List;

@Repository
public class RechercheRepository {

    @PersistenceContext
    EntityManager em;

    public List<Recherche> getRecherches(Integer offset, Integer maxResult, LocalDate dateDebut, LocalDate dateFin) {
        final String whereClause = makeWhereClause(dateDebut, dateFin);
        TypedQuery<Recherche> query =
                em.createQuery("SELECT r FROM Recherche r " + whereClause + " order by r.rechercheID DESC ",
                               Recherche.class);
        setQueryParameters(query, dateDebut, dateFin);

        if (offset != null) {
            query.setFirstResult(offset);
        }
        if (maxResult != null) {
            query.setMaxResults(maxResult);
        }
        return query.getResultList();
    }


    public int getRecherchesCount(Integer offset, Integer maxResult, LocalDate dateDebut, LocalDate dateFin) {
        final String whereClause = makeWhereClause(dateDebut, dateFin);
        TypedQuery<Number> query =
                em.createQuery("SELECT Count(r) FROM Recherche r " + whereClause + " order by r.rechercheID", Number.class);
        setQueryParameters(query, dateDebut, dateFin);
        return ((Number)query.getSingleResult()).intValue();
    }

    private void setQueryParameters(TypedQuery<?> query, LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut != null) {
            query.setParameter("dateDebut", java.util.Date.from(dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        }
        if (dateFin != null) {
            query.setParameter("dateFin", java.util.Date.from(dateFin.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant()));
        }
    }

    private String makeWhereClause(LocalDate dateDebut, LocalDate dateFin) {
        List<String> conditions = new LinkedList<String>();
        if (dateDebut != null) {
            conditions.add("r.timestamp >= :dateDebut");
        }
        if (dateFin != null) {
            conditions.add("r.timestamp <= :dateFin");
        }
        return conditions.isEmpty() ? "" : " where " + String.join(" and ", conditions);
    }


    public Recherche getFirstPendingRecherche() {
        TypedQuery<Recherche> query =
                em.createQuery("SELECT r FROM Recherche r where status=0 order by r.rechercheID", Recherche.class);
        List<Recherche> result = query.setMaxResults(1).getResultList();
        if (result.size() > 0) {
            return result.get(0);
        } else {
            return null;
        }
    }

    public void mergeRecherche(Recherche recherche) {
        em.merge(recherche);
    }

}
