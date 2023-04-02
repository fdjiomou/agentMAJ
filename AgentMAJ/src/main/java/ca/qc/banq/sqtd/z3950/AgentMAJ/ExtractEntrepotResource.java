package ca.qc.banq.sqtd.z3950.AgentMAJ;

import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.model.RechercheAuthInfo;
import ca.qc.banq.sqtd.z3950.model.Resultat;
import ca.qc.banq.sqtd.z3950.model.ResultatAuth;
import ca.qc.banq.sqtd.z3950.model.Terme;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import ca.qc.banq.sqtd.z3950.util.TypeRecherche;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/extractEntrepot")
public class ExtractEntrepotResource {

    @Autowired
    private RechercheRepository rechercheRepository;

    private static final Logger logger = LoggerFactory.getLogger(ExtractEntrepotResource.class);

    private static final String BIBLIO_CSV_LEGENDE = "#ID_recherche,ID_utilisateur,Timestamp,ID_terme,Attribut_bib1,Numero_normalise,Numero_SQTD";
    private static final String AUTH_CSV_LEGENDE = "#ID_recherche,ID_utilisateur,Timestamp,Repertoire ID, Nom repertoire,Expression solar,Nbr resultats";

    @RequestMapping(value = "/recherches/{date}", method = RequestMethod.GET, produces = "text/plain")
    public String getRecherchesBiblioCSV(@PathVariable(value="date", required=false) @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate date) {
        logger.info("Extraction de l'historique de recherche du {} pour l'entrepôt de données", date);
        List<Recherche> recherches = rechercheRepository.getRecherches(date, TypeRecherche.BIBLIO);
        logger.info("{} recherches trouvées", recherches.size());

        StringBuilder sb = new StringBuilder();
        sb.append(BIBLIO_CSV_LEGENDE + "\n");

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

    @RequestMapping(value = "/recherches_auth/{date}", method = RequestMethod.GET, produces = "text/plain")
    public String getRecherchesAuthCSV(@PathVariable(value="date", required=false) @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate date) {
        logger.info("Extraction de l'historique de recherche du {} pour l'entrepôt de données", date);
        List<Recherche> recherches = rechercheRepository.getRecherches(date, TypeRecherche.AUTHORITY);
        logger.info("{} recherches trouvées", recherches.size());

        StringBuilder sb = new StringBuilder();
        sb.append(AUTH_CSV_LEGENDE + "\n");

        for (Recherche recherche : recherches) {
            for (RechercheAuthInfo rechercheAuthInfo : recherche.getRechercheAuthInfos()) {
                List<ResultatAuth> resultats = rechercheAuthInfo.getResultats();
                sb.append(formatLigneCSV(recherche, rechercheAuthInfo, resultats.size()));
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

    private String formatLigneCSV(Recherche recherche, RechercheAuthInfo rechercheAuthInfo,int nbResultats) {
        return String.format("\"%d\";\"%s\";\"%s\";\"%d\";\"%s\";\"%s\";\"%d\";\n",
                recherche.getRechercheID(),
                recherche.getUsagerID(),
                recherche.getTimestamp(),
                rechercheAuthInfo.getRepertoire(),
                rechercheAuthInfo.getNomRepertoire(),
                rechercheAuthInfo.getRechercheStr(),
                nbResultats);
    }
}
