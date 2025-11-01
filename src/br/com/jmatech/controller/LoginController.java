package br.com.jmatech.controller;

import javax.inject.Inject;

import org.hibernate.HibernateException;

import br.com.caelum.vraptor.Controller;
import br.com.caelum.vraptor.Get;
import br.com.caelum.vraptor.Path;
import br.com.caelum.vraptor.Post;
import br.com.caelum.vraptor.validator.SimpleMessage;
import br.com.jmatech.annotation.Public;
import br.com.jmatech.annotation.Site;
import br.com.jmatech.exception.BusinessException;
import br.com.jmatech.model.Usuario;
import br.com.jmatech.service.LoginService;
import br.com.jmatech.service.UsuarioService;
import br.com.jmatech.util.HibernateUtil;


@Controller
public class LoginController extends br.com.jmatech.controller.ControllerProjeto{

	@Inject private LoginService loginService;
	@Inject private UsuarioService usuarioService;

	@Get("/adm/login") @Site
	public void login(){
		result.include("login", true);
		sessao.logout();

		try{
			HibernateUtil.beginTransaction();
			usuarioService.verificarUsuarioAdmin();
			HibernateUtil.commit();
		}catch (HibernateException e) {
			HibernateUtil.rollback();
			addLogAndSendToErrorPage(e, "LoginController.login");
			return;
		}

	}

	@Post("/adm/login") @Site
	public void logar(Usuario usuario){

		try {
			usuario = loginService.logar(usuario);
		} catch (BusinessException e) {
			addError(e.getMessage());
			validator.add(new SimpleMessage("error", e.getMessage())).onErrorForwardTo(this).login();
		}

		try{
			HibernateUtil.beginTransaction();
			usuarioService.realizaAcessoNoSistema(usuario);
			HibernateUtil.commit();
		}catch (HibernateException e) {
			HibernateUtil.rollback();
			addLogAndSendToErrorPage(e, "LoginController.logar");
			return;
		}

        result.redirectTo(IndexController.class).admin();
	}

	@Path("/adm/logout") @Public
	public void logout(){
		sessao.logout();
		result.redirectTo(this).login();
	}
}