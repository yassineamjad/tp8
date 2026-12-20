package edu.mlia.bank;

import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

@ApplicationPath("/jersey")
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        register(JerseyComptes.class);
        register(CatalogueJersey.class);
        register(JacksonFeature.class);
    }
}
