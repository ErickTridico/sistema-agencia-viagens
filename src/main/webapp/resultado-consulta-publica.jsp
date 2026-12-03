
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="main.Reserva" %>

<%
    Reserva reserva = (Reserva) request.getAttribute("reserva");
    String mensagem = (String) request.getAttribute("mensagem");

    String contexto = request.getContextPath();

    String nomeCliente = "";
    String destino = "";

    if (reserva != null) {
        if (reserva.getCliente() != null) {
            nomeCliente = reserva.getCliente().getNome();
        }

        if (reserva.getPacote() != null) {
            destino = reserva.getPacote().getDestino();
        }
    }

    if (mensagem == null || mensagem.isBlank()) {
        mensagem = "Não foi possível localizar sua reserva.";
    }
%>

<%!
    private String escapar(String texto) {
        if (texto == null) {
            return "";
        }

        return texto
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
        content="width=device-width, initial-scale=1.0">

    <title>Resultado da consulta - Agência de Viagens</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

    <link rel="stylesheet"
        href="<%= contexto %>/css/estilo.css">
</head>

<body>

    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">

            <a class="navbar-brand"
                href="<%= contexto %>/index.html">
                Agência de Viagens
            </a>

            <a href="<%= contexto %>/index.html"
                class="btn btn-outline-light">
                Voltar ao início
            </a>

        </div>
    </nav>

    <main class="container py-5">

        <div class="row justify-content-center">

            <div class="col-md-8 col-lg-7">

                <% if (reserva != null) { %>

                    <div class="card shadow">

                        <div class="card-body p-4">

                            <div class="text-center mb-4">

                                <h2 class="text-success">
                                    Reserva encontrada!
                                </h2>

                                <p class="text-muted">
                                    Confira os dados da sua reserva.
                                </p>

                            </div>

                            <div class="alert alert-info text-center">

                                <strong>Código da reserva:</strong>

                                <h3 class="mb-0">
                                    <%= reserva.getCodigo() %>
                                </h3>

                            </div>

                            <h5 class="mb-3">Dados da reserva</h5>

                            <p>
                                <strong>Cliente:</strong>
                                <%= escapar(nomeCliente) %>
                            </p>

                            <p>
                                <strong>Status:</strong>
                                <%= escapar(reserva.getStatus()) %>
                            </p>

                            <p>
                                <strong>Data da viagem:</strong>
                                <%= reserva.getData() != null
                                    ? reserva.getData() : "Não informada" %>
                            </p>

                            <p>
                                <strong>Quantidade de passageiros:</strong>
                                <%= reserva.getQuantidade() %>
                            </p>

                            <p>
                                <strong>Destino:</strong>
                                <%= escapar(destino) %>
                            </p>

                            <div class="alert alert-warning mt-4 mb-0">

                                Consulte a agência para obter informações
                                sobre a confirmação e demais detalhes
                                da sua reserva.

                            </div>

                        </div>

                    </div>

                <% } else { %>

                    <div class="card shadow">

                        <div class="card-body p-4 text-center">

                            <h2 class="text-danger mb-3">
                                Reserva não encontrada
                            </h2>

                            <p class="text-muted">
                                <%= escapar(mensagem) %>
                            </p>

                            <p>
                                Verifique se o CPF e o código foram
                                informados corretamente.
                            </p>

                            <a
                                href="<%= contexto %>/consultar-minha-reserva.html"
                                class="btn btn-primary mt-3">

                                Tentar novamente

                            </a>

                        </div>

                    </div>

                <% } %>

                <div class="text-center mt-4">

                    <a
                        href="<%= contexto %>/index.html"
                        class="text-decoration-none">

                        Voltar à página inicial

                    </a>

                </div>

            </div>

        </div>

    </main>

    <footer class="text-center py-4">

        <h6>Agência de Viagens</h6>

        <p class="mb-1">
            Explore o mundo. Viva novas experiências.
        </p>

        <small>
            © 2026 Agência de Viagens. Todos os direitos reservados.
        </small>

    </footer>

</body>
</html>
