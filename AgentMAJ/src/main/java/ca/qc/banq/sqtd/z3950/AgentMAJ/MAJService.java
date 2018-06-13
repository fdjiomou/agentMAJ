package ca.qc.banq.sqtd.z3950.AgentMAJ;

import ca.qc.banq.sqtd.z3950.AgentMAJ.config.AppConfig;
import ca.qc.banq.sqtd.z3950.AgentMAJ.ws.GUappsWSClient;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import ca.qc.banq.sqtd.z3950.model.Recherche;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.HttpServerErrorException;

import javax.transaction.Transactional;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.ws.WebServiceContext;
import javax.xml.ws.WebServiceException;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Component
public class MAJService {

    private static final Logger logger = LoggerFactory.getLogger(MAJService.class);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Autowired
    private RechercheRepository rechercheRepository;

    @Autowired
    private GUappsWSClient guAppsWSClient;

    @Autowired
    private AppConfig appConfig;

    @Transactional
    public int postPendingRecherchesToGuApps() throws ParserConfigurationException, TransformerException {
        int batchSize = appConfig.getBatchSize();
        List<Recherche> recherches = rechercheRepository.getPendingRecherches(batchSize);
        int count = recherches.size();

        if (count > 0) {
            try {
                for (Recherche recherche : recherches) {
                    logger.info("Posting Recherche ID={} to GUapps...", recherche.getRechercheID());
                    guAppsWSClient.udpateDemandesTraitement(recherches);
                    logger.info("Posting Recherche ID={} to GUapps DONE");
                    recherche.setStatus(1);
                    rechercheRepository.mergeRecherche(recherche);
                }
            } catch (WebServiceException | HttpServerErrorException e) {  // server returner some HTTP error ode
                logger.error("Erreur lors de l'appel du Web service de GUapps", e);
                for (Recherche recherche : recherches) {
                    recherche.setStatus(2);
                    rechercheRepository.mergeRecherche(recherche);
                }
            }
        }

        return count;
    }
}
