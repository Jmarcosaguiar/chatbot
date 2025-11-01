package br.com.jmatech.util;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class FiltroDeAnaisDeEventos {

    private String search;

    public boolean naoTemParametro() {
        return !temSearch();
    }

    public boolean temSearch() {
        return search != null && !search.trim().isEmpty();
    }

}
