package ca.qc.banq.sqtd.z3950.monitoring.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"ca.qc.banq.sqtd.z3950.monitoring",
                               "ca.qc.banq.sqtd.z3950.repository"})
@EntityScan(basePackages = "ca.qc.banq.sqtd.z3950.model")
public class SpringConfig {
}