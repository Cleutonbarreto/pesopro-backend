package com.pesopro.app.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum PesoTubete {
    SEM_TUBETE(new BigDecimal("0.000")),
    TUBETE_0400(new BigDecimal("0.400")),
    TUBETE_0700(new BigDecimal("0.700")),
    TUBETE_1100(new BigDecimal("1.100")),
    TUBETE_1400(new BigDecimal("1.400")),
    TUBETE_1600(new BigDecimal("1.600")),
    TUBETE_1800(new BigDecimal("1.800")),
    TUBETE_2000(new BigDecimal("2.000"));

    private final BigDecimal valor;

    PesoTubete(BigDecimal valor) {
        this.valor = valor;
    }

    @JsonValue // Define o valor a ser serializado como JSON
    public BigDecimal getValor() {
        return valor;
    }

    @JsonCreator
    public static PesoTubete fromValor(Object valor) {
        BigDecimal valorBigDecimal;

        if (valor instanceof Number) {
            // Converte para BigDecimal com a escala correta
            valorBigDecimal = new BigDecimal(((Number) valor).toString()).setScale(3, BigDecimal.ROUND_HALF_UP);
        } else {
            // Converte String para BigDecimal
            valorBigDecimal = new BigDecimal(valor.toString()).setScale(3, BigDecimal.ROUND_HALF_UP);
        }

        return Arrays.stream(PesoTubete.values())
                .filter(p -> p.valor.compareTo(valorBigDecimal) == 0)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("PesoTubete inválido: " + valor));
    }
    // Método para obter uma lista com apenas os valores numéricos
    public static List<BigDecimal> getValores() {
        return Arrays.stream(PesoTubete.values())
                .map(PesoTubete::getValor)
                .collect(Collectors.toList());
    }
}
