"use strict";

(function() {
  new Paginate("categoriatrabalhoDatatable")
    .url(urlPadrao + "adm/categorias-de-trabalhos/json")
    .form("categoriatrabalhoForm")
    .columns([
      { title: "#", data: "id" },
	    	{ title: "Nome", data: "nome", width: "80%"  },
        { title: "Ativo?", data: "ativo", render: renderAtivo }
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/categorias-de-trabalhos/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/categorias-de-trabalhos/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/categorias-de-trabalhos/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) categoria de trabalho cient&iacute;fico?",
        warning: true
      },


    ])
    .start();







})();

