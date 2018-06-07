package ca.qc.banq.sqtd.z3950.monitoring.config;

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

    @PostConstruct
    public void init()  {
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
}
