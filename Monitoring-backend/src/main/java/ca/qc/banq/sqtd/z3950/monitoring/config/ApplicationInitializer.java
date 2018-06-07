package ca.qc.banq.sqtd.z3950.monitoring.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


public class ApplicationInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    protected String[] getServletMappings() {
        return new String[] { "/" };
    }

    protected Class<?>[] getRootConfigClasses() {
        return new Class[] {
                SpringConfig.class
        };
    }

    protected Class<?>[] getServletConfigClasses() {
        return null;
    }
}
