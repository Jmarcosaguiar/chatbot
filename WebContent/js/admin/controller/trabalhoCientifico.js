"use strict";

(function() {
  new Paginate("trabalhocientificoDatatable")
    .url(urlPadrao + "adm/trabalhos-cientificos/json")
    .form("trabalhocientificoForm")
    .columns([
      { title: "#", data: "id" },
	    	{ title: "T&iacute;tulo", data: "nome"  },
	    	{ title: "Categoria", data: "categoria.nome"  },
	    	{ title: "Anais de Evento", data: "anais.titulo"  },
	    	{ title: "Tipo", data: "tipo"  , render: renderTipoTrabalho },
	    	{ title: "Arquivo", data: "arquivo", render: renderArquivo  },
    ])
    .buttons([
    {
    	  title: "Clonar",
    	  icon: "fad fa-clone",
    	  url: urlPadrao + "adm/trabalhos-cientificos/{id}/clonar"
      },
      {
    	  title: "Editar",
    	  icon: "far fa-pencil-alt",
    	  url: urlPadrao + "adm/trabalhos-cientificos/{id}/editar"
      },
      {
        title: "Remover",
        icon: "far fa-trash",
        url: urlPadrao + "adm/trabalhos-cientificos/{id}/apagar",
        confirm: true,
        confirmMessage: "Deseja excluir este(a) trabalho cient&iacute;fico?",
        warning: true
      },


    ])
    .start();

  function renderTipoTrabalho(data){
      if(data){
          if(data == 'RESUMO_SIMPLES'){
              return "Resumo Simples";
          }
          if(data == 'RESUMO_EXPANDIDO'){
              return "Resumo Expandido";
          }
          if(data == 'TRABALHO_COMPLETO'){
              return "Trabalho Completo (Artigos, Monografias, Dissertações ou Teses)";
          }

      }
      return '';
  }

  function renderAnalDeEvento(data, type, row){
      return data;
  }

  function renderArquivo(file){
     if(file){
         return `<a href="${urlAmazon}${file}" download>Ver arquivo</a>`;
     }
  }


   if($(".tagin").length > 0){
       montarTagin();
   }

    function montarTagin(){
        const tagin = new Tagin(document.querySelector('.tagin'), {
            separator: ',',
            duplicate: false,
            enter: false, // default: false
            transform: 'input => input',
            placeholder: ''
        })
    }

    let index = 1;

    function criarAutor(index) {
        return `
      <div class="form-row autor-row mb-2" data-index="${index}">
        <div class="form-group col-md-3">
          <label>${index}&ordm; autor</label>
          <input type="text" class="form-control required" name="trabalhocientifico.autores[${index}].nome" />
        </div>
        <div class="form-group col-md-3">
          <label>${index}&ordf; instituição</label>
          <input type="text" class="form-control" name="trabalhocientifico.autores[${index}].instituicao" />
        </div>
        <div class="form-group col-md-3">
          <label>${index}&ordm; email</label>
          <input type="email" class="form-control" name="trabalhocientifico.autores[${index}].email" />
        </div>
        <div class="form-group col-md-3 d-flex align-items-end" >
          <div style="width: 100%">
          <label>${index}&ordm; Celular</label>
          <input type="text" class="form-control" alt="phone" name="trabalhocientifico.autores[${index}].celular" />
          </div>
           <button type="button" class="btn btn-danger btn-remover-autor ml-3">
            <i class="fas fa-trash-alt"></i>
          </button>
        </div>
      </div>
    `;
    }

    $(document).on('click', '#adicionarAutor', function() {
        $('#autoresContainer').append(criarAutor(index));
        iniciarMeioMask();
        index++;
    });

    $(document).on('click', '.btn-remover-autor', function() {
        $(this).closest('.autor-row').remove();
    });

    if( $('#autoresContainer').length > 0) {
        var quantidadeDeAutores = Number($("#autoresContainer").attr('data-quantidade'));

        if(quantidadeDeAutores === 0){
            $('#adicionarAutor').click();

        }else{
            index = quantidadeDeAutores + 1;
        }
    }
})();





function selecionarEvento(){

    var idEvento = $("#trabalhocientificoEvento").val();
    var selectEdicaoEvento = $("#trabalhocientificoEdicao");

    if(idEvento.trim() == ""){
        selectEdicaoEvento.empty().append('<option value="">Nenhum Evento Selecionado</option>');
    }else{
        new Ajax(urlPadrao+'adm/edicoes-de-eventos/findByEvento/' + idEvento)
            .sucesso(function(data){
                var objetos = data.retorno;

                selectEdicaoEvento.empty();

                objetos.forEach(function(obj) {
                    selectEdicaoEvento.append(
                        $('<option>', {
                            value: obj.id,
                            text: obj.titulo
                        })
                    );
                });
            });

    }


}