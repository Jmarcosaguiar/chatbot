package br.com.jmatech.chatbot;

import br.com.jmatech.chatbot.utils.FormatterString;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/chat")
public class ChatServlet extends HttpServlet {

    private final ChatService service = new ChatService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json; charset=UTF-8");

        String body = req.getReader().lines().reduce("", (acc, l) -> acc + l);

        System.out.println("RAW BODY >>> " + body);

        JsonObject json = JsonParser.parseString(body).getAsJsonObject();
        String mensagem = json.get("mensagem").getAsString();

        System.out.println("RAW MENSAGEM >>> " + mensagem);

        String resposta = service.responder(mensagem);

        JsonObject retorno = new JsonObject();
        retorno.addProperty("resposta", resposta);

        resp.getWriter().write(retorno.toString());
    }
}
