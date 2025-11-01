package br.com.jmatech.model;

public interface EntidadeInterface {
	public void validarTransient();
	public String toString();
	public Entidade clone() throws CloneNotSupportedException;
	public String getExibicao();
}
