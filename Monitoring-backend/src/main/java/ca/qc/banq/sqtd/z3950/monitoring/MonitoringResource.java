package ca.qc.banq.sqtd.z3950.monitoring;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import ca.qc.banq.sqtd.z3950.util.TypeRecherche;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class MonitoringResource {

    @Autowired
    private RechercheRepository rechercheRepository;

    private static final Logger logger = LoggerFactory.getLogger(MonitoringResource.class);

    @RequestMapping(value = "/recherches", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity getRecherches(@RequestParam(value="offset", required=false) Integer offset,
                                        @RequestParam(value="maxResult", required=false) Integer maxResult,
                                        @RequestParam(value="dateDebut", required=false) @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate dateDebut,
                                        @RequestParam(value="dateFin", required=false) @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate dateFin,
                                        @RequestParam(value="usagerID", required=false) String usagerID,
                                        @RequestParam(value="typeRecherche", required=false) String typeRecherche) {
        int count = rechercheRepository.getRecherchesCount(dateDebut, dateFin, usagerID, TypeRecherche.valueOf(typeRecherche));
        List<Recherche> recherches = rechercheRepository.getRecherches(offset, maxResult, dateDebut, dateFin, usagerID, TypeRecherche.valueOf(typeRecherche));

        // NOTE: Il serait préférable de retourner la header X-Total-Count plutôt mais
        // ceci pose des problèmes de CORS en développement (Access-Control-Expose-Headers)
        // voir https://github.com/dart-archive/angular.dart/issues/1120

        Map<String, Object> returned = new HashMap<String, Object>();
        returned.put("recherches", recherches);
        returned.put("total-count", String.valueOf(count));

        return (new ResponseEntity(returned, HttpStatus.OK));
    }
}
