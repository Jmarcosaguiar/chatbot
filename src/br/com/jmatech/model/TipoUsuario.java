package br.com.jmatech.model;

public enum TipoUsuario {

	ADMINISTRADOR("Administrador"),
	PROJETO("Projeto"),
	CLIENTE("Cliente");

	private String exibicao;

	TipoUsuario(String exibicao) {
		this.exibicao = exibicao;
	}


	public String getExibicao() {
		return exibicao;
	}

	public boolean isAdministrador() {
		return this.equals(TipoUsuario.ADMINISTRADOR);
	}

}
