package br.com.jmatech.chatbot.model;

public class ModeloPerguntaResposta {

    private String resposta;
    private String mensagem;

    public ModeloPerguntaResposta() {
    }

    public ModeloPerguntaResposta(String mensagem, String resposta) {
        this.mensagem = mensagem;
        this.resposta = resposta;
    }

    public String getResposta() {
        return resposta;
    }

    public void setResposta(String resposta) {
        this.resposta = resposta;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
