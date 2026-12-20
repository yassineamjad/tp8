package edu.mlia.bank;

import java.math.BigDecimal;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "resume", types = Compte.class)
public interface CompteResume {
    BigDecimal getSolde();
    TypeCompte getType();
}
