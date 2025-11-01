"use strict";

(function() {
  new Paginate("categoriaeventoDatatable")
    .url(urlPadrao + "adm/categorias-de-eventos/json")
    .form("categoriaeventoForm")
    .columns([
      { title: "#", data: "id" },
	    	{ title: "Nome", data: "nome" , width: "80%" },
        { title: "Ativo?", data: "ativo", render: renderAtivo }
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/categorias-de-eventos/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/categorias-de-eventos/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/categorias-de-eventos/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) categoria de evento?",
        warning: true
      },


    ])
    .start();







})();

