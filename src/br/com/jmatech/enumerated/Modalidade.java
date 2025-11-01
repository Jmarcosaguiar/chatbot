package br.com.jmatech.enumerated;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Modalidade {
    ONLINE("Online"),
    PRESENCIAL("Presencial"),
    HIBRIDO("Hibrido/Misto");

    private String descricao;
}
