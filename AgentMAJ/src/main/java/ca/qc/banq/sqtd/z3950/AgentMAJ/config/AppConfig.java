package ca.qc.banq.sqtd.z3950.AgentMAJ.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;


@Component
public class AppConfig {

    private static final Logger logger = LoggerFactory.getLogger(AppConfig.class);

    @Autowired
    private Environment env;

    private int httpConnectTimeout;
    private int httpReadTimeout;

    private String sqtdServer;
    private String pathURL;

    @PostConstruct
    public void init()  {

        try {
            httpConnectTimeout = Integer.parseInt(env.getProperty("AgentMAJ.httpConnectTimeout"));
        } catch (NumberFormatException e) {
            logger.error("Invalid setting for AgentMAJ.httpConnectTimeout: " + env.getProperty("AgentMAJ.httpConnectTimeout"));
        }

        try {
            httpReadTimeout = Integer.parseInt(env.getProperty("AgentMAJ.httpReadTimeout"));
        } catch (NumberFormatException e) {
            logger.error("Invalid setting for AgentMAJ.httpReadTimeout: " + env.getProperty("AgentMAJ.httpReadTimeout"));
        }

        sqtdServer = env.getProperty("AgentMAJ.sqtdServer");
        pathURL = env.getProperty("AgentMAJ.pathURL");

        logger.info("Starting monitoring with the following configuration:");
        logger.info(String.format("   httpConnectTimeout: %d", httpConnectTimeout));
        logger.info(String.format("   httpReadTimeout:    %d", httpReadTimeout));
        logger.info(String.format("   sqtdServer:         %s", sqtdServer));
        logger.info(String.format("   polling schedule:   %s", env.getProperty("AgentMAJ.polling.schedule")));
    }


    /*
     * Getters
     */

    public int getHttpConnectTimeout() {
        return httpConnectTimeout;
    }

    public int getHttpReadTimeout() {
        return httpReadTimeout;
    }

    public String getSqtdServer() {
        return sqtdServer;
    }

    public String getPathURL() {
        return pathURL;
    }
}
