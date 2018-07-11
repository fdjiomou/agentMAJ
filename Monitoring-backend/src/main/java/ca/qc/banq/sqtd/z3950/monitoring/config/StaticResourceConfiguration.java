package ca.qc.banq.sqtd.z3950.monitoring.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfiguration implements WebMvcConfigurer {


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
        System.out.println("Frontend resource folder: " + getStaticRessourceFolder());

        registry.addResourceHandler("/**")
                .addResourceLocations(getStaticRessourceFolder());
    }

    /* Permet la configuration de l'emplacement du code source pour faciliter le développement (reload immédiat du
     * code source.)
     * Exemple:
     *    -DfrontendSourceFolder=file:///C:/Workspaces_IDEA/Z3950/Monitoring-frontend/WebContent/
     *
     *    -DfrontendSourceFolder=file:///C:/Workspaces_IDEA/Z3950/Monitoring-frontend/z3950-monitoring-tool/dist/z3950-monitoring-tool/
     */
    String getStaticRessourceFolder() {
        String folder = System.getProperty("frontendSourceFolder");

        if (folder != null) {
            return folder;
        } else {
            return "classpath:/META-INF/resources/Web-Content/";
        }
    }
}
