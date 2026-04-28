package ca.qc.banq.sqtd.z3950.AgentMAJ.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
@ComponentScan(basePackages = {"ca.qc.banq.sqtd.z3950.AgentMAJ",
                               "ca.qc.banq.sqtd.z3950.repository"})
@EntityScan(basePackages = "ca.qc.banq.sqtd.z3950.model")
@PropertySources({
        @PropertySource("classpath:defaults.properties"),
        @PropertySource("classpath:application.properties")
})
public class SpringConfig {
}
