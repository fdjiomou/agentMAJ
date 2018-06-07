package ca.qc.banq.sqtd.z3950.monitoring;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MonitoringResource {

    @Autowired
    private RechercheRepository rechercheRepository;

    @RequestMapping(value = "/recherches", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity getRecherches(@RequestParam(value="offset", required=false) final Integer offset,
                                        @RequestParam(value="maxResult", required=false) final Integer maxResult) {
        int count = rechercheRepository.getRecherchesCount();
        List<Recherche> recherches = rechercheRepository.getRecherches(offset, maxResult);

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(count));

        return (new ResponseEntity(recherches, headers, HttpStatus.OK));
    }
}
