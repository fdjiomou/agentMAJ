package ca.qc.banq.sqtd.z3950.monitoring;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MonitoringResource {

    @Autowired
    private RechercheRepository rechercheRepository;

    @RequestMapping(value = "/recherches", method = RequestMethod.GET, produces = "application/json")
    public List<Recherche> getRecherches() {
        return rechercheRepository.getAllRecherches();
    }
}
