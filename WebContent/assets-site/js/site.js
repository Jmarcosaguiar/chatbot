(function() {
	
	$(document).on("click",".limparFiltros",function(e){
		e.preventDefault();
		const filtrosContainer = $(".site-filtro-container");
		
		filtrosContainer.find("input").each(function() {
		  	$(this).val(null);
		});
		
		filtrosContainer.find("select").each(function() {
			$(this).val(null);
		})
		
		filtrosContainer.find("form").trigger("submit")
	})

	if ($("#pdf-container").length > 0) {
		var pdfContainer = document.getElementById('pdf-container');
		var url = pdfContainer.getAttribute('data-url-pdf');


		$('#pdfviewer').pdfViewer(url, {
			width: $("#pdf-container").width(),
			height: $("#pdf-container").height(),
		})
	}


})();



