
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="main.util.HtmlUtil" %>

<%
    String tipo = (String) request.getAttribute("tipo");
    String titulo = (String) request.getAttribute("titulo");
    String mensagem = (String) request.getAttribute("mensagem");

    String classeAlerta = "alert-danger";

    if ("sucesso".equals(tipo)) {
        classeAlerta = "alert-success";
    }
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Resultado da Operação | Book with us!</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

<nav class="navbar navbar-light shadow-sm">
    <div class="container">

        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/admin/index.jsp">
            Painel administrativo
        </a>

        <a href="${pageContext.request.contextPath}/logout"
           class="btn btn-outline-danger">
            Sair
        </a>

    </div>
</nav>

<main>
    <div class="container py-5">
        <div class="row justify-content-center">
            <div class="col-lg-7">

                <div class="card">
                    <div class="card-body p-4 text-center">

                        <div class="alert <%= classeAlerta %>" role="alert">

                            <h1 class="h4 mb-3">
                                <%= HtmlUtil.escapar(titulo) %>
                            </h1>

                            <p class="mb-0">
                                <%= HtmlUtil.escapar(mensagem) %>
                            </p>

                        </div>

                        <div class="d-flex justify-content-center flex-wrap gap-2">

                            <a href="${pageContext.request.contextPath}/admin/gerenciar-reserva.html"
                               class="btn btn-primary">
                                Gerenciar outra reserva
                            </a>

                            <a href="${pageContext.request.contextPath}/admin/index.html"
                               class="btn btn-outline-secondary">
                                Voltar ao painel
                            </a>

                        </div>

                    </div>
                </div>

            </div>
        </div>
    </div>
</main>

<footer>
    <div class="container">
        <small>Book with us! — Área administrativa</small>
    </div>
</footer>

</body>
</html>
