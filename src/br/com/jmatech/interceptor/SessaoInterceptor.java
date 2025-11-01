package br.com.jmatech.interceptor;

import br.com.caelum.vraptor.Intercepts;
import br.com.caelum.vraptor.Result;
import br.com.caelum.vraptor.controller.ControllerMethod;
import br.com.caelum.vraptor.core.InterceptorStack;
import br.com.caelum.vraptor.environment.Environment;
import br.com.caelum.vraptor.interceptor.Interceptor;
import br.com.caelum.vraptor.view.Results;
import br.com.jmatech.annotation.Privado;
import br.com.jmatech.annotation.Public;
import br.com.jmatech.annotation.Site;
import br.com.jmatech.controller.IndexController;
import br.com.jmatech.controller.LoginController;
import br.com.jmatech.exception.PermissionException;
import br.com.jmatech.model.TipoUsuario;
import br.com.jmatech.util.Sessao;
import org.apache.http.HttpStatus;
import org.apache.log4j.Logger;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.HashMap;


@RequestScoped
@Intercepts(after= {HibernateInterceptor.class, PutDataSessionInterceptor.class})
public class SessaoInterceptor implements Interceptor {

	@Inject private HttpServletRequest request;
	@Inject private Sessao sessao;
	@Inject private Result result;
	@Inject private Environment environment;

	protected Logger logger = Logger.getLogger(HibernateInterceptor.class);

	@Override
	public boolean accepts(ControllerMethod method) {
		Boolean rotaPublica = method.containsAnnotation(Site.class) || method.containsAnnotation(Public.class);
		return !rotaPublica;
	}

	public void intercept(InterceptorStack interceptor, ControllerMethod method, Object controller) {
		String urlRequest = request.getRequestURL().toString();

		result.on(PermissionException.class).forwardTo(IndexController.class).admin();

		Boolean validationPermission = Boolean.parseBoolean(environment.get("validarPermissao"));
		boolean ajax = "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));

		if(validationPermission && !controller.getClass().getSimpleName().contains("Quartz")){
			if(!sessao.logado() && ajax == true){
				addErrorAjax(HttpStatus.SC_UNAUTHORIZED, "Usuario não esta logado");
				return;
			}
		}

		interceptor.next(method, controller);
	}

	private boolean podeAcessar(ControllerMethod method) {
		if(sessao.isAdministrador()) {
			return true;
		}

		if(method.containsAnnotation(Privado.class)) {
			Privado privado = method.getMethod().getAnnotation(Privado.class);
			TipoUsuario[] tiposDoRequest = privado.value();

			boolean todosAcessam = tiposDoRequest.length == 0;
			if(todosAcessam) {
				return true;
			}

			boolean podeAcessar = Arrays.asList(tiposDoRequest).contains(sessao.getUsuario().getTipo());

			return podeAcessar;
		}
		return false;
	}

	private void addErrorAjax(int code, String error) {
		HashMap<Object, Object> hashMap = new HashMap<>();
		hashMap.put("category", "error");
		hashMap.put("message", error);

		result.use(Results.http()).setStatusCode(code);
		result.use(Results.json()).withoutRoot().from(Arrays.asList(hashMap)).serialize();
	}

}