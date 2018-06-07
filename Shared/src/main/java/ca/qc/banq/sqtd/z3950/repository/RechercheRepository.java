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


    public List<Recherche> getAllRecherches() {
        TypedQuery<Recherche> query =
                em.createQuery("SELECT r FROM Recherche r order by r.rechercheID", Recherche.class);
        return query.getResultList();
    }

    public List<Recherche> getOldestNewRecherches() {
        TypedQuery<Recherche> query =
                em.createQuery("SELECT r FROM Recherche r where status=0 order by r.rechercheID", Recherche.class);
        return query.setMaxResults(5).getResultList();
    }

    public void mergeRecherche(Recherche recherche) {
        em.merge(recherche);
    }

}
