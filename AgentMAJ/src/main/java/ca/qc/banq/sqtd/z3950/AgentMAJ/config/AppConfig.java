package ca.qc.banq.sqtd.z3950.AgentMAJ.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class AppConfig {

    private static final Logger logger = LoggerFactory.getLogger(AppConfig.class);

    @Autowired
    private Environment env;

    private int httpConnectTimeout;
    private int httpReadTimeout;

    private String sqtdServer;

    private int batchSize;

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

        try {
            batchSize = Integer.parseInt(env.getProperty("AgentMAJ.batchSize"));
        } catch (NumberFormatException e) {
            logger.error("Invalid setting for AgentMAJ.batchSize: " + env.getProperty("AgentMAJ.batchSize"));
        }

        logger.info("Starting monitoring with the following configuration:");
        logger.info(String.format("   httpConnectTimeout: %d", httpConnectTimeout));
        logger.info(String.format("   httpReadTimeout:    %d", httpReadTimeout));
        logger.info(String.format("   sqtdServer:         %s", sqtdServer));
        logger.info(String.format("   polling schedule:   %s", env.getProperty("AgentMAJ.polling.schedule")));
        logger.info(String.format("   batchSize:          %s", batchSize));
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

    public int getBatchSize() {
        return batchSize;
    }
}
