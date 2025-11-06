package br.com.jmatech.chatbot;

public class ComandosGerais {

    public static String getComandosDiv() {
        return "<div>Estes são alguns comandos possíveis: <br/>" +
                "<div class=\"item-receita\" onclick=\"enviarEAdicionar('Receitas','user')\">Receitas ( lista de receitas )</div>";
    }
}
