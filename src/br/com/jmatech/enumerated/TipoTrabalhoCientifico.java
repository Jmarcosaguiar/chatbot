package br.com.jmatech.enumerated;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor @Getter
public enum TipoTrabalhoCientifico {
    RESUMO_SIMPLES("Resumo Simples"),
    RESUMO_EXPANDIDO("Resumo Expandido"),
    TRABALHO_COMPLETO("Trabalho Completo (Artigos, Monografias, Dissertações ou Teses)");

    private String descricao;
}
