package ca.qc.banq.sqtd.z3950.repository;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class RechercheRepository {

    @PersistenceContext
    EntityManager em;


    public List<Recherche> getRecherches(Integer offset, Integer maxResult) {
        TypedQuery<Recherche> query =
                em.createQuery("SELECT r FROM Recherche r order by r.rechercheID DESC", Recherche.class);
        if (offset != null) {
            query.setFirstResult(offset);
        }
        if (maxResult != null) {
            query.setMaxResults(maxResult);
        }
        return query.getResultList();
    }


    public int getRecherchesCount() {
        TypedQuery<Number> query =
                em.createQuery("SELECT Count(r) FROM Recherche r order by r.rechercheID", Number.class);
        return ((Number)query.getSingleResult()).intValue();
    }


    public List<Recherche> getPendingRecherches(int limit) {
        TypedQuery<Recherche> query =
                em.createQuery("SELECT r FROM Recherche r where status=0 order by r.rechercheID", Recherche.class);
        return query.setMaxResults(limit).getResultList();
    }

    public void mergeRecherche(Recherche recherche) {
        em.merge(recherche);
    }

}
