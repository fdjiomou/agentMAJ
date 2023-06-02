package ca.qc.banq.sqtd.z3950.AgentMAJ;

import ca.qc.banq.sqtd.z3950.AgentMAJ.ws.GUappsWSClient;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import ca.qc.banq.sqtd.z3950.model.Recherche;
import jakarta.xml.ws.WebServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpServerErrorException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Component
public class MAJService {

    private static final Logger logger = LoggerFactory.getLogger(MAJService.class);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Autowired
    private RechercheRepository rechercheRepository;

    @Autowired
    private GUappsWSClient guAppsWSClient;

    @Transactional
    public boolean postPendingRechercheToGuApps() throws ParserConfigurationException, TransformerException {
        Recherche recherche = rechercheRepository.getFirstPendingRecherche();

        if (recherche != null) {
            try {
                logger.info("Posting Recherche ID={} to GUapps...", recherche.getRechercheID());
                guAppsWSClient.udpateDemandesTraitement(recherche);
                logger.info("Posting Recherche ID={} to GUapps DONE", recherche.getRechercheID());
                recherche.setStatus(1);
                rechercheRepository.mergeRecherche(recherche);
            } catch (WebServiceException | HttpServerErrorException e) {  // server returner some HTTP error ode
                logger.error("Erreur lors de l'appel du Web service de GUapps", e);
                recherche.setStatus(2);
                rechercheRepository.mergeRecherche(recherche);
            }catch (NullPointerException e) {  // recherche incomplete erreur
                logger.error("Recherche incomplete", e);
                recherche.setStatus(3);
                rechercheRepository.mergeRecherche(recherche);
            }
            return true;
        } else {
            return false;
        }
    }

    @Transactional
    public void nettoyageAnciennesRecherches() {
        rechercheRepository.deleteRecherchesOlderThan(LocalDateTime.now().minusMonths(4));
    }
}
