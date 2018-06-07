package ca.qc.banq.sqtd.z3950.monitoring.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = {"ca.qc.banq.sqtd.z3950.monitoring",
                               "ca.qc.banq.sqtd.z3950.repository"})
@EntityScan(basePackages = "ca.qc.banq.sqtd.z3950.model")
@PropertySources({
        @PropertySource("classpath:config-defaults.properties"),
        @PropertySource("classpath:config.properties")
})
public class SpringConfig {
}