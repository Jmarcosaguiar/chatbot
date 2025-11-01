"use strict";

(function() {
  new Paginate("autorDatatable")
    .url(urlPadrao + "adm/autores/json")
    .form("autorForm")
    .columns([
      { title: "#", data: "id" },
	    	{ title: "Nome", data: "nome"  },
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/autores/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/autores/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/autores/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) autor?",
        warning: true
      },


    ])
    .start();







})();

