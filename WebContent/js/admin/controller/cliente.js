"use strict";

(function() {
  new Paginate("clienteDatatable")
    .url(urlPadrao + "adm/clientes/json")
    .form("clienteForm")
    .columns([
      { title: "#", data: "id" },
	  { title: "Nome", data: "nome"  },
	  { title: "Email", data: "email"  },
	  { title: "Celular", data: "celular"  },
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/clientes/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/clientes/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/clientes/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) cliente?",
        warning: true
      },


    ])
    .start();







})();

