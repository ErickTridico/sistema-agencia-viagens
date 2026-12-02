
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="main.PacoteViagem" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <title>Resultado da Pesquisa</title>
</head>

<body>

    <h1>Resultado da Pesquisa</h1>

    <p>
        Destino pesquisado:
        <strong><%= request.getAttribute("destinoPesquisado") %></strong>
    </p>

    <%
        Object objetoPacotes = request.getAttribute("pacotes");

        if (objetoPacotes instanceof List<?>) {
            List<?> lista = (List<?>) objetoPacotes;

            if (!lista.isEmpty()) {
                for (Object item : lista) {
                    if (item instanceof PacoteViagem) {
                        PacoteViagem pacote = (PacoteViagem) item;
    %>

        <hr>

        <h2><%= pacote.getDestino() %></h2>

        <p><strong>Duração:</strong> <%= pacote.getDuracaoDias() %> dias</p>

        <p><strong>Preço:</strong> R$ <%= String.format("%.2f", pacote.getPreco()) %></p>

        <p>
            <strong>Vagas disponíveis:</strong>
            <%= pacote.getVagasDisponiveis() %>
        </p>

        <% if (pacote.getVagasDisponiveis() == 0) { %>
            <p><strong>Pacote esgotado!</strong></p>
        <% } %>

        <a href="detalhes-pacote?id=<%= pacote.getId() %>">
            Ver detalhes
        </a>

    <%
                    }
                }
            } else {
    %>

        <p>Nenhum pacote encontrado para esse destino.</p>

    <%
            }
        } else {
    %>

        <p>Não foi possível carregar os resultados da pesquisa.</p>

    <%
        }
    %>

    <br><br>

    <a href="consultar-pacotes.html">Voltar à pesquisa</a>

    <br><br>

    <a href="index.html">Voltar ao início</a>

</body>

</html>
