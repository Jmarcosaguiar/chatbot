package br.com.jmatech.chatbot;

import br.com.jmatech.chatbot.model.ModeloPerguntaResposta;
import br.com.jmatech.chatbot.utils.FormatterString;

import java.util.ArrayList;
import java.util.List;

public class ChatService {

    // para inserir uma nova receita insira um novo modelo aqui
    public List<ModeloPerguntaResposta> gerarBaseDeModelos() {
        List<ModeloPerguntaResposta> listaDeModeloPerguntas = new ArrayList<>();

        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Brownie", Receitas.getBrownieDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Torta de Limão", Receitas.getTortaLimaoDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Cookies", Receitas.getCookiesDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Bolo", Receitas.getBoloChocolateDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Pudim", Receitas.getPudimDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Trufa", Receitas.getTrufaCocoDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Lasanha", Receitas.getLasanhaDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Carbonara", Receitas.getCarbonaraDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Yakisoba", Receitas.getYakisobaDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Strogonoff", Receitas.getStrogonoffDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Medalhão", Receitas.getMedalaoDeFrangoDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Pizza", Receitas.getPizzaCalabresaDiv()));
        listaDeModeloPerguntas.add(new ModeloPerguntaResposta("Panqueca", Receitas.getPanquecaDiv()));

        return listaDeModeloPerguntas;
    }

    public String responder(String msg) {

        if (msg == null || msg.trim().isEmpty()) {
            return "Não entendi, pode repetir?";
        }

        msg = msg.toLowerCase();

        List<ModeloPerguntaResposta> modelos = gerarBaseDeModelos();

        if (msg.contains("receitas")) {
            return gerarTextoParaGuiaDeReceitas(modelos);
        }

        if (msg.contains("receita")) {
            for (ModeloPerguntaResposta modelo : modelos) {
                String msgModelo = FormatterString.corrigirTabela(modelo.getMensagem()).toLowerCase();
                System.out.println("RAW MENSAGEM >>> " + msgModelo + " >>> " + msg);
                if (msg.contains(msgModelo)) {
                    return modelo.getResposta();
                }
            }
        }

        if (msg.contains("oi") || msg.contains("ola") || msg.contains("olá") || msg.contains("ei!")) {
            return "Olá! Qual receita faremos hoje?";
        }

        if (msg.contains("ajuda")) {
            return ComandosGerais.getComandosDiv();
        }

        return "Desculpe, não tenho uma resposta para: '" + msg + "'. Digite 'Ajuda' para comandos possíveis.";
    }

    public String gerarTextoParaGuiaDeReceitas(List<ModeloPerguntaResposta> listaDeModeloPerguntas) {

        String guia = "<div>Posso descrever as seguintes receitas. Escreva no chat ou clique na lista abaixo:<br/>";

        for (ModeloPerguntaResposta modelo : listaDeModeloPerguntas) {
            String novaGuia =
                    "<div class=\"item-receita\" onclick=\"enviarEAdicionar('Receita de " +
                            modelo.getMensagem() + "','user')\">Receita de " +
                            modelo.getMensagem() + "</div>";

            guia = guia + novaGuia;
        }

        return guia + "</div>";
    }
}