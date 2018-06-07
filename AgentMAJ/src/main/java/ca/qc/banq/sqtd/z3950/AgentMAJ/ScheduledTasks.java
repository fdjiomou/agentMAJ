package ca.qc.banq.sqtd.z3950.AgentMAJ;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class ScheduledTasks {


    @Autowired
    private MAJService majService;

    private static final Logger logger = LoggerFactory.getLogger(MAJService.class);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");


    @Scheduled(cron = "${AgentMAJ.polling.schedule}")
    public void scheduleTask() throws ParserConfigurationException, TransformerException {
        logger.info("scheduleTaskWithInitialDelay");
        logger.info("Fixed Rate Task with Initial Delay :: Execution Time - {}", dateTimeFormatter.format(LocalDateTime.now()));

        majService.postNewRecherchesToGuApps();
    }
}
