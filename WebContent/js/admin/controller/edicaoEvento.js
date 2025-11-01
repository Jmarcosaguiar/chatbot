"use strict";

(function() {
  new Paginate("edicaoeventoDatatable")
    .url(urlPadrao + "adm/edicoes-de-eventos/json")
    .form("edicaoeventoForm")
    .columns([
      { title: "#", data: "id" },
        { title: "Evento", data: "evento.nome"  },
        { title: "T&iacute;tulo", data: "titulo"  },
	    	{ title: "N&uacute;mero", data: "numero"  },
	    	{ title: "Modalidade", data: "modalidade"  },
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/edicoes-de-eventos/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/edicoes-de-eventos/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/edicoes-de-eventos/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) edi&ccedil;&atilde;o de evento?",
        warning: true
      },


    ])
    .start();







})();

