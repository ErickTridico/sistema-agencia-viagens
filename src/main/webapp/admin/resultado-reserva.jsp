
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="main.Reserva" %>
<%@ page import="main.util.HtmlUtil" %>
<%@ page import="java.util.Locale" %>

<%
    Reserva reserva = (Reserva) request.getAttribute("reserva");

    String classeStatus = "badge bg-secondary";

    if (reserva != null) {
        if ("Confirmada".equals(reserva.getStatus())) {
            classeStatus = "badge bg-success";
        } else if ("Pendente".equals(reserva.getStatus())) {
            classeStatus = "badge bg-warning text-dark";
        } else if ("Cancelada".equals(reserva.getStatus())) {
            classeStatus = "badge bg-danger";
        } else if ("Expirada".equals(reserva.getStatus())) {
            classeStatus = "badge bg-secondary";
        }
    }

    String nomeCliente = "";
    String emailCliente = "";
    String cpfCliente = "";
    String telefoneCliente = "";

    String destino = "";
    String hospedagem = "";
    String vooIda = "";
    String vooVolta = "";

    double preco = 0;

    if (reserva != null) {
        if (reserva.getCliente() != null) {
            nomeCliente = reserva.getCliente().getNome();
            emailCliente = reserva.getCliente().getEmail();
            cpfCliente = reserva.getCliente().getCpf();
            telefoneCliente = reserva.getCliente().getTelefone();
        }

        if (reserva.getPacote() != null) {
            destino = reserva.getPacote().getDestino();
            hospedagem = reserva.getPacote().getHospedagem();
            vooIda = reserva.getPacote().getVooIda();
            vooVolta = reserva.getPacote().getVooVolta();
            preco = reserva.getPacote().getPreco();
        }
    }

    int quantidade = reserva != null ? reserva.getQuantidade() : 0;
    double valorTotal = preco * quantidade;
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Resultado da Consulta | Agência de Viagens</title>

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

            <div class="col-lg-9">

                <h1 class="section-title mb-4">
                    Consulta completa da reserva
                </h1>

                <% if (reserva != null) { %>

                <!-- DADOS DA RESERVA -->

                <div class="card mb-4">

                    <div class="card-body p-4">

                        <h2 class="h4 section-title">
                            Dados da reserva
                        </h2>

                        <div class="row">

                            <div class="col-md-6 mb-3">
                                <strong>Código:</strong>
                                <%= reserva.getCodigo() %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Status:</strong>

                                <span class="<%= classeStatus %>">
                                    <%= HtmlUtil.escapar(reserva.getStatus()) %>
                                </span>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Data da viagem:</strong>
                                <%= reserva.getData() != null
                                    ? reserva.getData() : "Não informada" %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Data de criação:</strong>
                                <%= reserva.getDataCriacao() != null
                                    ? reserva.getDataCriacao() : "Não informada" %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Quantidade de passageiros:</strong>
                                <%= quantidade %>
                            </div>

                        </div>

                    </div>

                </div>

                <!-- DADOS DO CLIENTE -->

                <div class="card mb-4">

                    <div class="card-body p-4">

                        <h2 class="h4 section-title">
                            Dados do cliente
                        </h2>

                        <div class="row">

                            <div class="col-md-6 mb-3">
                                <strong>Nome:</strong>
                                <%= HtmlUtil.escapar(nomeCliente) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>E-mail:</strong>
                                <%= HtmlUtil.escapar(emailCliente) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>CPF:</strong>
                                <%= HtmlUtil.escapar(cpfCliente) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Telefone:</strong>
                                <%= HtmlUtil.escapar(telefoneCliente) %>
                            </div>

                        </div>

                    </div>

                </div>

                <!-- DADOS DO PACOTE -->

                <div class="card mb-4">

                    <div class="card-body p-4">

                        <h2 class="h4 section-title">
                            Dados do pacote
                        </h2>

                        <div class="row">

                            <div class="col-md-6 mb-3">
                                <strong>Destino:</strong>
                                <%= HtmlUtil.escapar(destino) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Duração:</strong>
                                <%= reserva.getPacote() != null
                                    ? reserva.getPacote().getDuracaoDias() : 0 %> dias
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Preço por pessoa:</strong>
                                R$ <%= String.format(Locale.forLanguageTag("pt-BR"), "%.2f", preco) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Valor total:</strong>
                                R$ <%= String.format(Locale.forLanguageTag("pt-BR"), "%.2f", valorTotal) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Hospedagem:</strong>
                                <%= HtmlUtil.escapar(hospedagem) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Voo de ida:</strong>
                                <%= HtmlUtil.escapar(vooIda) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Voo de volta:</strong>
                                <%= HtmlUtil.escapar(vooVolta) %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Vagas totais:</strong>
                                <%= reserva.getPacote() != null
                                    ? reserva.getPacote().getVagasTotais() : 0 %>
                            </div>

                            <div class="col-md-6 mb-3">
                                <strong>Vagas disponíveis:</strong>
                                <%= reserva.getPacote() != null
                                    ? reserva.getPacote().getVagasDisponiveis() : 0 %>
                            </div>

                        </div>

                    </div>

                </div>

                <% } else { %>

                    <div class="alert alert-warning">
                        Não foi possível carregar os dados da reserva.
                    </div>

                <% } %>

                <div class="d-flex flex-wrap gap-2">

                    <a href="${pageContext.request.contextPath}/admin/consultar-reserva.html"
                       class="btn btn-primary">
                        Consultar outra reserva
                    </a>

                    <a href="${pageContext.request.contextPath}/admin/index.jsp"
                       class="btn btn-outline-secondary">
                        Voltar ao painel
                    </a>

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
