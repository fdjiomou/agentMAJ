package ca.qc.banq.sqtd.z3950.AgentMAJ;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.model.Resultat;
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

    private static final String CSV_LEGENDE = "#ID_recherche,ID_utilisateur,Timestamp,ID_terme,Attribut_bib1,Numero_normalise,Numero_SQTD";

    @RequestMapping(value = "/recherches/{date}", method = RequestMethod.GET, produces = "text/plain")
    public String getRecherchesCSV(@PathVariable(value="date", required=false) @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate date) {
        logger.info("Extraction de l'historique de recherche du {} pour l'entrepôt de données", date);
        List<Recherche> recherches = rechercheRepository.getRecherches(date);
        logger.info("{} recherches trouvées", recherches.size());

        StringBuilder sb = new StringBuilder();
        sb.append(CSV_LEGENDE + "\n");

        for (Recherche recherche : recherches) {
            for (Terme terme : recherche.getTermes()) {
                List<Resultat> resultats = terme.getResultats();
                if (resultats.isEmpty()) {
                    sb.append(formatLigneCSV(recherche, terme, null));
                } else {
                    for (Resultat resultat: resultats) {
                        sb.append(formatLigneCSV(recherche, terme, resultat));
                    }
                }
            }
        }
        return sb.toString();
    }

    private String formatLigneCSV(Recherche recherche, Terme terme, Resultat resultat) {
        return String.format("\"%s\";\"%s\";\"%s\";\"%s\";\"%s\";\"%s\";\"%s\";\n",
                             recherche.getRechercheID(),
                             recherche.getUsagerID(),
                             recherche.getTimestamp(),
                             terme.getTermeID(),
                             terme.getAttributBib1(),
                             terme.getNumeroNormalise(),
                             (resultat == null ?  "NULL" : resultat.getBiblioID()));
    }
}
