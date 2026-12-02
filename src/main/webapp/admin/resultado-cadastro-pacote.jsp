
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="main.util.HtmlUtil" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Resultado do cadastro</title>

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

    <main class="container py-5">

        <div class="card mx-auto p-4 text-center"
             style="max-width: 600px;">

            <%
                boolean sucesso = Boolean.TRUE.equals(
                    request.getAttribute("sucesso")
                );

                Object mensagem = request.getAttribute("mensagem");
                Object idPacote = request.getAttribute("idPacote");
            %>

            <% if (sucesso) { %>

                <h1 class="text-success mb-3">
                    Cadastro realizado!
                </h1>

            <% } else { %>

                <h1 class="text-danger mb-3">
                    Não foi possível cadastrar
                </h1>

            <% } %>

            <p class="fs-5">
                <%= HtmlUtil.escapar(
                    mensagem != null ? mensagem.toString() : ""
                ) %>
            </p>

            <% if (sucesso && idPacote != null) { %>

                <p>
                    Código do pacote:
                    <strong>
                        <%= HtmlUtil.escapar(idPacote.toString()) %>
                    </strong>
                </p>

            <% } %>

            <div class="d-flex flex-wrap justify-content-center gap-2 mt-3">

                <a href="${pageContext.request.contextPath}/admin/cadastro-pacote.html"
                   class="btn btn-primary">
                    Novo cadastro
                </a>

                <a href="${pageContext.request.contextPath}/admin/index.jsp"
                   class="btn btn-outline-secondary">
                    Voltar ao painel
                </a>

            </div>

        </div>

    </main>

</body>
</html>