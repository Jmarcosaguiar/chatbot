package br.com.jmatech.service;

import javax.inject.Inject;

import br.com.caelum.vraptor.validator.Validator;
import br.com.jmatech.util.Sessao;

public abstract class ServiceProjeto {

	@Inject protected LogService logService;
	@Inject protected Validator validator;
	@Inject protected Sessao sessao;

}
