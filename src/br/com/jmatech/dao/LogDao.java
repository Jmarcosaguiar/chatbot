package br.com.jmatech.dao;

import javax.enterprise.context.RequestScoped;

import br.com.jmatech.model.Log;

@RequestScoped
public class LogDao  extends HibernateDao<Log> {

}
