package ca.qc.banq.sqtd.z3950.AgentMAJ;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.model.Terme;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/extractEntrepot")
public class ExtractEntrepotResource {

    @Autowired
    private RechercheRepository rechercheRepository;

    private static final Logger logger = LoggerFactory.getLogger(ExtractEntrepotResource.class);

    @RequestMapping(value = "/recherches/{date}", method = RequestMethod.GET, produces = "text/plain")
    public String getRecherchesCSV(@PathVariable(value="date", required=false) @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate date) {
        logger.info("Extraction de l'historique de recherche du {} pour l'entrepôt de données", date);
        List<Recherche> recherches = rechercheRepository.getRecherches(date);
        logger.info("{} recherches trouvées", recherches.size());
        StringBuilder sb = new StringBuilder();

        for (Recherche recherche : recherches) {
            for (Terme terme : recherche.getTermes()) {
                String line = String.format("\"%s\";\"%s\";\"%s\";\"%s\";\"%s\";\"%s\";\"%s\";\n",
                                            recherche.getRechercheID(),
                                            recherche.getUsagerID(),
                                            recherche.getTimestamp(),
                                            recherche.getUsagerID(),
                                            terme.getAttributBib1(),
                                            terme.getNumeroNormalise(),
                                            String.join(",", terme.getResultats()
                                                                  .stream()
                                                                  .map(resultat -> String.valueOf(resultat.getBiblioID()))
                                                                  .collect(Collectors.toList())));
                sb.append(line);
            }
        }
        return sb.toString();
    }
}


