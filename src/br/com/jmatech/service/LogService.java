package br.com.jmatech.service;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import br.com.jmatech.dao.LogDao;
import br.com.jmatech.model.Entidade;
import br.com.jmatech.model.Log;
import br.com.jmatech.util.GsonUtils;
import br.com.jmatech.util.Sessao;

@ApplicationScoped
public class LogService {

	@Inject private LogDao logDao;
	@Inject private Sessao sessao;

	public void criarLog(String titulo, Entidade objeto) {
		String descricao = new GsonUtils().paraLog(objeto).toJson(objeto);
		Log log = new Log(sessao.getUsuario(), titulo, descricao, objeto);
		logDao.merge(log);
	}

}
