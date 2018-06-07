package ca.qc.banq.sqtd.z3950.AgentMAJ;

import ca.qc.banq.sqtd.z3950.AgentMAJ.ws.GUappsWSClient;
import ca.qc.banq.sqtd.z3950.repository.RechercheRepository;
import ca.qc.banq.sqtd.z3950.model.Recherche;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.transaction.Transactional;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.time.LocalDateTime;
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

    @Transactional
    public void postNewRecherchesToGuApps() throws ParserConfigurationException, TransformerException {


        logger.info("scheduleTaskWithInitialDelay");
        logger.info("Fixed Rate Task with Initial Delay :: Execution Time - {}", dateTimeFormatter.format(LocalDateTime.now()));

        List<Recherche> recherches = rechercheRepository.getOldestNewRecherches();

        for (Recherche recherche: recherches) {
            logger.info("Sending recherche: {}", recherche.getRechercheID());

            // send to GUapps
            int status = guAppsWSClient.udpateDemandesTraitement(recherche);
            logger.info("POST recherche id={}, status={}", recherche.getRechercheID(), status);

            // update status
//            recherche.setStatus(1);
//            rechercheRepository.mergeRecherche(recherche);
        }
    }
}
