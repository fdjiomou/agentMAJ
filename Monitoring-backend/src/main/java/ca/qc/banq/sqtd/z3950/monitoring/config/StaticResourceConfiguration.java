package ca.qc.banq.sqtd.z3950.monitoring.config;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfiguration implements WebMvcConfigurer {

    private static final Logger logger = LoggerFactory.getLogger(StaticResourceConfiguration.class);

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/")
                .setViewName("forward:/index.html");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        final String staticRessourceFolder = getStaticRessourceFolder();
        logger.info("Static resource folder: {}", staticRessourceFolder);

        registry.addResourceHandler("/**")
                .addResourceLocations(staticRessourceFolder);
    }

    /* Permet la configuration de l'emplacement du code source pour faciliter le développement en local(reload immédiat du
     * code source.)
     * Exemple:
     *    -DfrontendResourceFolder=file:///C:/Workspaces_IDEA/Z3950/Monitoring-frontend/z3950-monitoring-tool/dist/
     */
    String getStaticRessourceFolder() {
        String folder = System.getProperty("frontendResourceFolder");
        if (folder != null) {
            return folder;
        } else {
            return ApplicationConstants.staticResourceLocation;
        }
    }
}
