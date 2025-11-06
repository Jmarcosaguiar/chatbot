package br.com.jmatech.chatbot.utils;

public class FormatterString {
    public static String toUnicodeEscape(String input) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (c > 127) {
                sb.append(String.format("\\u%04X", (int) c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String corrigirTabela(String texto) {
        if (texto == null) return null;

        String[][] mapa = {
                {"Ã¡", "á"}, {"Ã ", "à"}, {"Ã¢", "â"}, {"Ã£", "ã"},
                {"Ã©", "é"}, {"Ã¨", "è"}, {"Ãª", "ê"},
                {"Ã­", "í"}, {"Ã¬", "ì"}, {"Ã®", "î"},
                {"Ã³", "ó"}, {"Ã²", "ò"}, {"Ã´", "ô"}, {"Ãµ", "õ"},
                {"Ãº", "ú"}, {"Ã¹", "ù"}, {"Ã¼", "ü"},
                {"Ã§", "ç"},

                // Casos comuns de quebra em páginas web
                {"â", "'"},
                {"â", "—"},
                {"â¦", "…"},
                {"â", "–"},

                // Casos mais extremos / específicos
                {"ã£", "ã"},
                {"Ã", "Á"}, {"Ã‰", "É"}, {"ÃŠ", "Ê"}, {"Ã“", "Ó"},
                {"Ãš", "Ú"}, {"Ã‡", "Ç"}
        };

        String corrigido = texto;
        for (String[] par : mapa) {
            corrigido = corrigido.replace(par[0], par[1]);
        }

        return corrigido;
    }
}
