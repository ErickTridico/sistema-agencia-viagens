
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="main.PacoteViagem" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <title>Pacotes de Viagem</title>
</head>

<body>

    <h1>Pacotes de Viagem Disponíveis</h1>

    <%
        ArrayList<PacoteViagem> pacotes =
            (ArrayList<PacoteViagem>) request.getAttribute("pacotes");

        if (pacotes != null && !pacotes.isEmpty()) {
            for (PacoteViagem pacote : pacotes) {
    %>

        <hr>

        <h2><%= pacote.getDestino() %></h2>

        <p>
            <strong>Duração:</strong>
            <%= pacote.getDuracaoDias() %> dias
        </p>

        <p>
            <strong>Preço:</strong>
            R$ <%= String.format("%.2f", pacote.getPreco()) %>
        </p>

    <%
            }
        } else {
    %>

        <p>Nenhum pacote de viagem cadastrado.</p>

    <%
        }
    %>

    <br>

    <a href="index.html">Voltar ao início</a>

</body>

</html>
