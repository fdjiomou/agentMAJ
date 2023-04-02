package ca.qc.banq.sqtd.z3950.AgentMAJ;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;

import java.time.format.DateTimeFormatter;
import java.util.concurrent.Semaphore;

@Component
public class ScheduledTasks {


    @Autowired
    private MAJService majService;

    private static final Logger logger = LoggerFactory.getLogger(MAJService.class);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    static Semaphore mutex = new Semaphore(1);

    @Scheduled(cron = "${AgentMAJ.polling.schedule}")
    public void scheduledPolling() {
        logger.debug("scheduledPolling() DEBUT");

        boolean acquired = mutex.tryAcquire();
        if (acquired) {
            try {
                while (true) {
                    boolean isPendingRecherche = majService.postPendingRechercheToGuApps();

                    if (!isPendingRecherche) {
                        logger.debug("No more recherche to post to GUapps");
                        break;
                    }
                }
            } catch (ResourceAccessException e) {
                logger.error("ResourceAccessException in scheduledPolling(), ending task.", e);
            } catch (Exception e) {
                logger.error("!!!! Unhandled exception in scheduledPolling(), ending task.", e);
            } finally {
                mutex.release();
            }
        } else {
            logger.debug("Scheduled polling task is already running, skipping.");
        }

        logger.debug("scheduledPolling() FIN");
    }


    @Scheduled(cron = "${AgentMAJ.nettoyage.schedule}")
    public void nettoyageAnciennesRecherches() {
        logger.debug("nettoyageAnciennesRecherches() DEBUT");
            try {
                majService.nettoyageAnciennesRecherches();
            } catch (Exception e) {
                logger.error("!!!! Exception lors de la schedule de nettoyage des anciennes recherches, ending task.", e);
            }

        logger.debug("nettoyageAnciennesRecherches() FIN");
    }
}
