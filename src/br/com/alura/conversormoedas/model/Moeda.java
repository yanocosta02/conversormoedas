package br.com.alura.conversormoedas.model;

import java.util.Map;

public record Moeda(String base_code, Map<String, Double> conversion_rates) {
}
