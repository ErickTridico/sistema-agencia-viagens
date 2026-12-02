
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="main.PacoteViagem" %>
<%@ page import="main.util.HtmlUtil" %>

<%
    PacoteViagem pacote = (PacoteViagem) request.getAttribute("pacote");
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Detalhes do Pacote</title>
</head>

<body>

    <h1>Detalhes do Pacote</h1>

    <% if (pacote != null) { %>

        <p><strong>Código:</strong> <%= pacote.getId() %></p>

        <p><strong>Destino:</strong>
            <%= HtmlUtil.escapar(pacote.getDestino()) %>
        </p>

        <p><strong>Duração:</strong>
            <%= pacote.getDuracaoDias() %> dias
        </p>

        <p><strong>Preço:</strong>
            R$ <%= String.format("%.2f", pacote.getPreco()) %>
        </p>

        <p><strong>Hospedagem:</strong>
            <%= HtmlUtil.escapar(pacote.getHospedagem()) %>
        </p>

        <p><strong>Voo de ida:</strong>
            <%= HtmlUtil.escapar(pacote.getVooIda()) %>
        </p>

        <p><strong>Voo de volta:</strong>
            <%= HtmlUtil.escapar(pacote.getVooVolta()) %>
        </p>

        <hr>

        <h2>Disponibilidade</h2>

        <p>
            <strong>Vagas totais:</strong>
            <%= pacote.getVagasTotais() %>
        </p>

        <p>
            <strong>Vagas disponíveis:</strong>
            <%= pacote.getVagasDisponiveis() %>
        </p>

        <% if (pacote.getVagasDisponiveis() == 0) { %>

            <p><strong>Este pacote está esgotado!</strong></p>

        <% } %>

    <% } else { %>

        <p>Pacote não encontrado.</p>

    <% } %>

    <br>

    <a href="consultar-pacotes.html">Voltar aos pacotes</a>

    <br><br>

    <a href="index.html">Voltar ao início</a>

</body>
</html>
