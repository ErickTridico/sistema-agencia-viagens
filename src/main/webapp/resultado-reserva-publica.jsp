
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="main.Reserva" %>
<%@ page import="main.util.HtmlUtil" %>

<%
    Boolean sucesso = (Boolean) request.getAttribute("sucesso");
    String mensagem = (String) request.getAttribute("mensagem");

    Reserva reserva = (Reserva) request.getAttribute("reserva");

    if (sucesso == null) {
        sucesso = false;
    }
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Resultado da Reserva | Agência de Viagens</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

    <nav class="navbar navbar-expand-lg shadow-sm">

        <div class="container">

            <a class="navbar-brand fw-bold"
               href="${pageContext.request.contextPath}/index.html">
                Agência de Viagens
            </a>

            <a class="btn btn-outline-primary"
               href="${pageContext.request.contextPath}/consultar-pacotes.html">
                Explorar pacotes
            </a>

        </div>

    </nav>

    <main class="container py-5">

        <div class="row justify-content-center">

            <div class="col-lg-7">

                <% if (sucesso && reserva != null) { %>

                    <div class="card">

                        <div class="card-body p-4">

                            <div class="alert alert-success text-center">

                                <h1 class="h3 fw-bold">
                                    Reserva solicitada!
                                </h1>

                                <p class="mb-0">
                                    <%= HtmlUtil.escapar(mensagem) %>
                                </p>

                            </div>

                            <h2 class="h4 fw-bold mb-3">
                                Dados da sua reserva
                            </h2>

                            <p>
                                <strong>Código da reserva:</strong>
                                <%= reserva.getCodigo() %>
                            </p>

                            <p>
                                <strong>Status:</strong>
                                <span class="badge bg-warning text-dark">
                                    <%= HtmlUtil.escapar(reserva.getStatus()) %>
                                </span>
                            </p>

                            <hr>

                            <h3 class="h5 fw-bold">
                                Dados do cliente
                            </h3>

                            <p>
                                <strong>Nome:</strong>
                                <%= HtmlUtil.escapar(reserva.getCliente().getNome()) %>
                            </p>

                            <p>
                                <strong>CPF:</strong>
                                <%= HtmlUtil.escapar(reserva.getCliente().getCpf()) %>
                            </p>

                            <hr>

                            <h3 class="h5 fw-bold">
                                Dados da viagem
                            </h3>

                            <p>
                                <strong>Destino:</strong>
                                <%= HtmlUtil.escapar(reserva.getPacote().getDestino()) %>
                            </p>

                            <p>
                                <strong>Data da viagem:</strong>
                                <%= reserva.getData() %>
                            </p>

                            <p>
                                <strong>Quantidade de passageiros:</strong>
                                <%= reserva.getQuantidade() %>
                            </p>

                            <p>
                                <strong>Preço por pessoa:</strong>
                                R$ <%= String.format("%.2f",
                                    reserva.getPacote().getPreco()) %>
                            </p>

                            <p>
                                <strong>Valor total:</strong>
                                R$ <%= String.format("%.2f",
                                    reserva.getPacote().getPreco()
                                    * reserva.getQuantidade()) %>
                            </p>

                            <div class="alert alert-info mt-4 mb-0">

                                Guarde o código da sua reserva.
                                Você poderá utilizá-lo junto com seu CPF
                                para consultar sua solicitação.

                                A reserva está pendente de confirmação
                                pela administração.

                            </div>

                        </div>

                    </div>

                <% } else { %>

                    <div class="card">

                        <div class="card-body p-4 text-center">

                            <div class="alert alert-danger">

                                <h1 class="h4 fw-bold">
                                    Não foi possível realizar a reserva
                                </h1>

                                <p class="mb-0">
                                    <%= HtmlUtil.escapar(
                                        mensagem == null
                                        ? "Ocorreu um erro ao processar sua solicitação."
                                        : mensagem
                                    ) %>
                                </p>

                            </div>

                            <a href="${pageContext.request.contextPath}/consultar-pacotes.html"
                               class="btn btn-primary">
                                Voltar aos pacotes
                            </a>

                        </div>

                    </div>

                <% } %>

                <div class="text-center mt-4">

                    <a href="${pageContext.request.contextPath}/index.html"
                       class="btn btn-outline-secondary">
                        Voltar ao início
                    </a>

                </div>

            </div>

        </div>

    </main>

    <footer>

        <div class="container">

            <h5 class="fw-bold">
                Agência de Viagens
            </h5>

            <p class="mb-0">
                Explore o mundo. Viva novas experiências.
            </p>

            <p class="mt-3 mb-0">
                &copy; 2026 Agência de Viagens. Todos os direitos reservados.
            </p>

        </div>

    </footer>

</body>
</html>
