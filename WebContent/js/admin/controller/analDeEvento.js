"use strict";

(function() {
  new Paginate("analdeeventoDatatable")
    .url(urlPadrao + "adm/anais-de-eventos/json")
    .form("analdeeventoForm")
    .columns([
      { title: "#", data: "id" },
	    	{ title: "Edição de Evento", data: "edicao", render: renderEdicao  },
	    	{ title: "Título", data: "titulo"  },
	    	{ title: "ISBN", data: "isbn"  },
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/anais-de-eventos/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/anais-de-eventos/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/anais-de-eventos/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) anais de evento?",
        warning: true
      },


    ])
    .start();

  function renderEdicao(data, type, row){
      return row.edicao.evento.nome + ' - ' + row.edicao.titulo + ' - ' + row.edicao.numero;
  }






})();

