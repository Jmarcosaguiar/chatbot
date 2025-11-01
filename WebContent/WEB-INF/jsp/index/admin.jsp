<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="template" tagdir="/WEB-INF/tags" %>

<template:admin>
    <div class="chat-container">
        <div class="chat-header">
            💬 ChatBot
        </div>
        <div class="chat-messages" id="chatMessages">
            <div class="message bot">
                <div class="message-bubble">
                    Olá! Como posso ajudar você hoje?
                </div>
            </div>
        </div>
        <div class="chat-input-container">
            <input
                    type="text"
                    id="userInput"
                    placeholder="Digite sua mensagem..."
                    autocomplete="off"
            >
            <button id="sendButton">Enviar</button>
        </div>
    </div>


</template:admin>