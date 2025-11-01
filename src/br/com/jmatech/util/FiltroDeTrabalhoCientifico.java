package br.com.jmatech.util;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class FiltroDeTrabalhoCientifico {

    private String search;
    public boolean temSearch() {
        return search != null && !search.trim().isEmpty();
    }
}
