package edu.mlia.bank;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.time.LocalDate;

@XmlRootElement(name = "compte")
@XmlAccessorType(XmlAccessType.FIELD)
public class CompteDocument {
    public Long id;
    public BigDecimal solde;
    public String dateCreation;
    public TypeCompte type;

    static CompteDocument from(Compte compte) {
        CompteDocument document = new CompteDocument();
        document.id = compte.getId();
        document.solde = compte.getSolde();
        document.dateCreation = compte.getDateCreation().toString();
        document.type = compte.getType();
        return document;
    }

    LocalDate validDate() {
        if (type == null || solde == null || solde.signum() < 0 || solde.scale() > 2
                || solde.precision() - solde.scale() > 12 || dateCreation == null) {
            throw new IllegalArgumentException("Renseignez un solde positif à deux décimales, une date et un type.");
        }
        return LocalDate.parse(dateCreation);
    }
}
