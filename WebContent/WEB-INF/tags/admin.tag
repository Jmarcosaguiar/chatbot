<%@tag description="Template para páginas do admin" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://core.jvlabs.com.br/tag/ui" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Chatbot</title>

        <link rel="icon" type="image/png" href="${sessao.urlPadrao}img/favicon-32x32.png" sizes="32x32" />
        <link rel="icon" type="image/png" href="${sessao.urlPadrao}img/favicon-16x16.png" sizes="16x16" />

        <link href="${sessao.urlPadrao}css/plugins/bootstrap/bootstrap-theme.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/fontawesome/all.min.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/feather/feather.min.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/codemirror/codemirror.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/fileinput/fileinput.min.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/datatables/datatables.min.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/summernote/summernote.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/summernote/summernote-bs4.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/sweetalert/sweetalert.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/toastr/toastr.min.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}css/plugins/flatpickr/flatpickr.min.css" rel="stylesheet">
        <link href="${sessao.urlPadrao}js/plugins/loading/showLoading.css" rel="stylesheet">

        <script>
            var urlPadrao = '${sessao.urlPadrao}';
        </script>

        <style>
            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
            }

            body {
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                height: 100vh;
                display: flex;
                justify-content: center;
                align-items: center;
            }

            .chat-container {
                width: 90%;
                max-width: 600px;
                height: 80vh;
                background: white;
                border-radius: 20px;
                box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
                display: flex;
                flex-direction: column;
                overflow: hidden;
            }

            .chat-header {
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                color: white;
                padding: 20px;
                text-align: center;
                font-size: 24px;
                font-weight: bold;
            }

            .chat-messages {
                flex: 1;
                padding: 20px;
                overflow-y: auto;
                background: #f5f5f5;
            }

            .message {
                margin-bottom: 15px;
                display: flex;
                animation: slideIn 0.3s ease;
            }

            @keyframes slideIn {
                from {
                    opacity: 0;
                    transform: translateY(10px);
                }
                to {
                    opacity: 1;
                    transform: translateY(0);
                }
            }

            .message.user {
                justify-content: flex-end;
            }

            .message.bot {
                justify-content: flex-start;
            }

            .message-bubble {
                max-width: 70%;
                padding: 12px 18px;
                border-radius: 18px;
                word-wrap: break-word;
            }

            .message.user .message-bubble {
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                color: white;
                border-bottom-right-radius: 4px;
            }

            .message.bot .message-bubble {
                background: white;
                color: #333;
                border-bottom-left-radius: 4px;
                box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            }

            .chat-input-container {
                padding: 20px;
                background: white;
                border-top: 1px solid #e0e0e0;
                display: flex;
                gap: 10px;
            }

            #userInput {
                flex: 1;
                padding: 12px 18px;
                border: 2px solid #e0e0e0;
                border-radius: 25px;
                font-size: 16px;
                outline: none;
                transition: border-color 0.3s;
            }

            #userInput:focus {
                border-color: #667eea;
            }

            #sendButton {
                padding: 12px 30px;
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                color: white;
                border: none;
                border-radius: 25px;
                font-size: 16px;
                font-weight: bold;
                cursor: pointer;
                transition: transform 0.2s, box-shadow 0.2s;
            }

            #sendButton:hover {
                transform: translateY(-2px);
                box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
            }

            #sendButton:active {
                transform: translateY(0);
            }

            .chat-messages::-webkit-scrollbar {
                width: 8px;
            }

            .chat-messages::-webkit-scrollbar-track {
                background: #f1f1f1;
            }

            .chat-messages::-webkit-scrollbar-thumb {
                background: #888;
                border-radius: 4px;
            }

            .chat-messages::-webkit-scrollbar-thumb:hover {
                background: #555;
            }
        </style>
    </head>

	<body id="body-projeto">

        <jsp:doBody/>

        <script>
            const chatMessages = document.getElementById('chatMessages');
            const userInput = document.getElementById('userInput');
            const sendButton = document.getElementById('sendButton');

            const respostas = {
                'oi': 'Olá! Como você está?',
                'olá': 'Oi! Em que posso ajudar?',
                'tudo bem': 'Tudo ótimo! E com você?',
                'como vai': 'Vou bem, obrigado! Como posso ajudar?',
                'qual seu nome': 'Sou um chatbot aqui para ajudar você!',
                'obrigado': 'De nada! Estou aqui para ajudar.',
                'tchau': 'Até logo! Foi um prazer conversar com você!',
                'bye': 'Até mais! Volte sempre!'
            };

            function adicionarMensagem(texto, type) {
                const messageDiv = document.createElement('div');
                messageDiv.className = `message ` + type;

                const bubbleDiv = document.createElement('div');
                bubbleDiv.className = 'message-bubble';
                bubbleDiv.textContent = texto;

                messageDiv.appendChild(bubbleDiv);
                chatMessages.appendChild(messageDiv);

                chatMessages.scrollTop = chatMessages.scrollHeight;
            }

            function responderBot(mensagemUsuario) {
                const mensagemLower = mensagemUsuario.toLowerCase().trim();

                let resposta = respostas[mensagemLower];

                if (!resposta) {
                    for (let key in respostas) {
                        if (mensagemLower.includes(key)) {
                            resposta = respostas[key];
                            break;
                        }
                    }
                }

                if (!resposta) {
                    resposta = 'Desculpe, não entendi. Pode reformular sua pergunta?';
                }

                setTimeout(() => {
                    adicionarMensagem(resposta, 'bot');
                }, 500);
            }

            function enviarMensagem() {
                const mensagem = userInput.value.trim();

                if (mensagem === '') return;

                adicionarMensagem(mensagem, 'user');
                userInput.value = '';

                responderBot(mensagem);
            }

            sendButton.addEventListener('click', enviarMensagem);

            userInput.addEventListener('keypress', (e) => {
                if (e.key === 'Enter') {
                    enviarMensagem();
                }
            });

            userInput.focus();
        </script>

		<script src="${sessao.urlPadrao}js/plugins/jquery/jquery-3.3.1.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/popper/popper.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/bootstrap/bootstrap.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/moment/moment-with-locales.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/mascara/meiomask.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/fileinput/fileinput.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/fileinput/themes/fa/theme.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/fileinput/locales/pt-BR.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/validate/jquery.validate.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/validate/additional-methods.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/validate/localization/messages_pt_BR.js"></script>

		<script src="${sessao.urlPadrao}js/plugins/tagin/tagin.min.js"></script>

		<script src="${sessao.urlPadrao}js/plugins/summernote/summernote-bs4.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/summernote/lang/summernote-pt-BR.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/select/bootstrap-select.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/select/i18n/defaults-pt_BR.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/datatables/datatables.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/sweetalert/sweetalert.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/toastr/toastr.min.js"></script>

		<script src="${sessao.urlPadrao}js/plugins/flatpickr/flatpickr.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/flatpickr/pt.js"></script>

		<script src="${sessao.urlPadrao}js/plugins/bootstrap-input/bootstrap-input-spinner.js"></script>

		<script src="${sessao.urlPadrao}js/plugins/dragula/dragula.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/jsrender/jsrender.min.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/jsrender/jsviews.min.js"></script>

		<script src="${sessao.urlPadrao}js/plugins/loading/showLoading.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/cookie/jquery.cookie.js"></script>
		<script src="${sessao.urlPadrao}js/plugins/cookie/lib.js"></script>


		<c:if test="${ambiente == 'desenvolvimento'}">
			<script src="${sessao.urlPadrao}js/admin/Ajax.js"></script>
			<script src="${sessao.urlPadrao}js/admin/Modal.js"></script>
			<script src="${sessao.urlPadrao}js/admin/dinamico.js"></script>
			<script src="${sessao.urlPadrao}js/admin/paginate.js"></script>
			<script src="${sessao.urlPadrao}js/admin/notificacao.js"></script>
			<script src="${sessao.urlPadrao}js/admin/admin.js"></script>
			<script src="${sessao.urlPadrao}js/admin/forms.js"></script>
		</c:if>
		<c:if test="${ambiente != 'desenvolvimento'}">
			<script src="${sessao.urlPadrao}js/compactado/${versao}/Ajax.js"></script>
			<script src="${sessao.urlPadrao}js/compactado/${versao}/Modal.js"></script>
			<script src="${sessao.urlPadrao}js/compactado/${versao}/dinamico.js"></script>
			<script src="${sessao.urlPadrao}js/compactado/${versao}/paginate.js"></script>
			<script src="${sessao.urlPadrao}js/compactado/${versao}/notificacao.js"></script>
			<script src="${sessao.urlPadrao}js/compactado/${versao}/admin.js"></script>
			<script src="${sessao.urlPadrao}js/compactado/${versao}/forms.js"></script>
		</c:if>

		<script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>

		<link href="${sessao.urlPadrao}css/plugins/summernote/summernote-bs4.css" rel="stylesheet">

		<c:if test="${not empty controlador}">
			<c:if test="${ambiente == 'desenvolvimento'}">
				<script src="${sessao.urlPadrao}js/admin/controller/${controlador}.js"></script>
			</c:if>
			<c:if test="${ambiente != 'desenvolvimento'}">
				<script src="${sessao.urlPadrao}js/compactado/${versao}/controller/${controlador}.js"></script>
			</c:if>
		</c:if>

	<c:if test="${not empty message}">
			<script>
				(function() {
					notificacao('success', '${message}');
					console.log('${message}')
				})();
			</script>
		</c:if>
		<c:if test="${not empty error}">
			<script>
				(function() {
					notificacao('danger', '${error}');
					console.error('${error}')
				})();
			</script>
		</c:if>
		<c:if test="${not empty alert}">
			<script>
				(function() {
					notificacao('warning', '${alert}');
					console.warn('${alert}')
				})();
			</script>
		</c:if>

	<div style="display: none;" id="stackPrint">${stack}</div>
	<div style="display: none;" id="messagePrint">${messageErro}</div>
	<div style="display: none;" id="localizedMessagePrint">${localizedMessageErro}</div>

	</body>
</html>
