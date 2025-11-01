package br.com.jmatech.service;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import br.com.jmatech.dao.UsuarioDao;
import br.com.jmatech.exception.BusinessException;
import br.com.jmatech.model.Usuario;

@RequestScoped
public class LoginService extends ServiceProjeto {

	@Inject
	private UsuarioDao usuarioDao;

	public Usuario logar(Usuario usuario) throws BusinessException {
		
		if(usuario == null) 
			throw new BusinessException("Realize o login para prosseguir");

		Usuario usuarioBanco = usuarioDao.procuraPorLogin(usuario.getLogin());

		if (usuarioBanco == null)
			throw new BusinessException("Usuário não encontrado!");

		if (!usuario.getEncryptedPassword().equals(usuarioBanco.getSenha()))
			throw new BusinessException("Senha incorreta!");

		sessao.login(usuarioBanco);

		return usuarioBanco;
	}

}