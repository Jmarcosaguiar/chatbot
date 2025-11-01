"use strict";

(function() {
  new Paginate("eventoDatatable")
    .url(urlPadrao + "adm/eventos/json")
    .form("eventoForm")
    .columns([
            { title: "#", data: "id" },
	    	{ title: "Nome", data: "nome", width: "60%"  },
	    	{ title: "Slug", data: "slug" },
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/eventos/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/eventos/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/eventos/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) evento?",
        warning: true
      },


    ])
    .start();







})();

