package ma.ws.jaxrs.config;

import ma.ws.jaxrs.controllers.CompteRestJaxRSAPI;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {

    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();
        config.register(CompteRestJaxRSAPI.class);
        // Enregistrer le package pour le scan automatique
        config.packages("ma.ws.jaxrs.controllers");
        return config;
    }

    @Bean
    public ServletRegistrationBean<ServletContainer> jerseyServlet(ResourceConfig resourceConfig) {
        ServletRegistrationBean<ServletContainer> registration = 
            new ServletRegistrationBean<>(new ServletContainer(resourceConfig), "/*");
        registration.setName("jersey-servlet");
        registration.setLoadOnStartup(1);
        registration.setOrder(1); // Priorité élevée pour intercepter avant Spring MVC
        return registration;
    }
}

