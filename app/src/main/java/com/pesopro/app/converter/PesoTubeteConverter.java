package com.pesopro.app.converter;

import com.pesopro.app.enums.PesoTubete;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.math.BigDecimal;

@Converter(autoApply = true)
public class PesoTubeteConverter implements AttributeConverter<PesoTubete, BigDecimal> {

    @Override
    public BigDecimal convertToDatabaseColumn(PesoTubete pesoTubete) {
        return (pesoTubete != null) ? pesoTubete.getValor() : null;
    }

    @Override
    public PesoTubete convertToEntityAttribute(BigDecimal valor) {
        if (valor == null) {
            return null;
        }
        for (PesoTubete peso : PesoTubete.values()) {
            if (peso.getValor().compareTo(valor) == 0) {
                return peso;
            }
        }
        throw new IllegalArgumentException("PesoTubete inválido:" + valor);
    }
}
