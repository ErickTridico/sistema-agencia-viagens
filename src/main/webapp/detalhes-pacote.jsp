
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="main.PacoteViagem" %>
<%@ page import="main.util.HtmlUtil" %>
<%@ page import="java.time.LocalDate" %>

<%
    PacoteViagem pacote = (PacoteViagem) request.getAttribute("pacote");
    String dataMinima = LocalDate.now().plusDays(1).toString();
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Detalhes do Pacote | Agência de Viagens</title>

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

            <button class="navbar-toggler" type="button"
                data-bs-toggle="collapse"
                data-bs-target="#menuNavegacao"
                aria-controls="menuNavegacao"
                aria-expanded="false"
                aria-label="Abrir menu">

                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="menuNavegacao">

                <ul class="navbar-nav ms-auto align-items-lg-center">

                    <li class="nav-item">
                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/index.html">
                            Início
                        </a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/consultar-pacotes.html">
                            Explorar pacotes
                        </a>
                    </li>

                    <li class="nav-item ms-lg-3">
                        <a class="btn btn-primary"
                           href="${pageContext.request.contextPath}/login.html">
                            Área administrativa
                        </a>
                    </li>

                </ul>
            </div>
        </div>
    </nav>

    <main class="container py-4">

        <div class="row justify-content-center">

            <div class="col-lg-7">

                <h1 class="section-title text-center">
                    Detalhes do pacote
                </h1>

                <% if (pacote != null) { %>

                    <div class="card">

                        <div class="card-body p-4">

                            <h2 class="h3 fw-bold mb-1">
                                <%= HtmlUtil.escapar(pacote.getDestino()) %>
                            </h2>

                            <p class="text-muted">
                                Código do pacote: <%= pacote.getId() %>
                            </p>

                            <p class="mb-2">
                                <strong>Duração:</strong>
                                <%= pacote.getDuracaoDias() %> dias
                            </p>

                            <p class="mb-2">
                                <strong>Preço por pessoa:</strong>
                                R$ <%= String.format("%.2f", pacote.getPreco()) %>
                            </p>

                            <p class="mb-2">
                                <strong>Hospedagem:</strong>
                                <%= HtmlUtil.escapar(pacote.getHospedagem()) %>
                            </p>

                            <p class="mb-2">
                                <strong>Voo de ida:</strong>
                                <%= HtmlUtil.escapar(pacote.getVooIda()) %>
                            </p>

                            <p class="mb-0">
                                <strong>Voo de volta:</strong>
                                <%= HtmlUtil.escapar(pacote.getVooVolta()) %>
                            </p>

                            <hr class="my-4">

                            <h3 class="h5 fw-bold">Disponibilidade</h3>

                            <p class="mb-2">
                                <strong>Vagas totais:</strong>
                                <%= pacote.getVagasTotais() %>
                            </p>

                            <p class="mb-0">
                                <strong>Vagas disponíveis:</strong>
                                <%= pacote.getVagasDisponiveis() %>
                            </p>

                            <% if (pacote.getVagasDisponiveis() == 0) { %>

                                <div class="alert alert-danger mt-3 mb-0">
                                    Este pacote está esgotado!
                                </div>

                            <% } %>

                        </div>
                    </div>

                    <% if (pacote.getVagasDisponiveis() > 0) { %>

                        <div class="card mt-4">

                            <div class="card-body p-4">

                                <h2 class="h4 fw-bold mb-2">
                                    Faça sua reserva
                                </h2>

                                <p class="text-muted mb-4">
                                    Preencha seus dados para solicitar
                                    a reserva deste pacote.
                                </p>

                                <form
                                    action="${pageContext.request.contextPath}/reserva-publica"
                                    method="post">

                                    <input type="hidden"
                                           name="idPacote"
                                           value="<%= pacote.getId() %>">

                                    <div class="mb-3">

                                        <label for="nome" class="form-label">
                                            Nome completo:
                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            id="nome"
                                            name="nome"
                                            maxlength="100"
                                            required>

                                    </div>

                                    <div class="mb-3">

                                        <label for="email" class="form-label">
                                            E-mail:
                                        </label>

                                        <input
                                            type="email"
                                            class="form-control"
                                            id="email"
                                            name="email"
                                            maxlength="100"
                                            required>

                                    </div>

                                    <div class="mb-3">

                                        <label for="cpf" class="form-label">
                                            CPF:
                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            id="cpf"
                                            name="cpf"
                                            maxlength="14"
                                            placeholder="000.000.000-00"
                                            required>

                                    </div>

                                    <div class="mb-3">

                                        <label for="telefone" class="form-label">
                                            Telefone:
                                        </label>

                                        <input
                                            type="tel"
                                            class="form-control"
                                            id="telefone"
                                            name="telefone"
                                            maxlength="20"
                                            placeholder="(00) 00000-0000"
                                            required>

                                    </div>

                                    <div class="mb-3">

                                        <label for="data" class="form-label">
                                            Data da viagem:
                                        </label>

                                        <input
                                            type="date"
                                            class="form-control"
                                            id="data"
                                            name="data"
                                            min="<%= dataMinima %>"
                                            required>

                                    </div>

                                    <div class="mb-4">

                                        <label for="quantidade" class="form-label">
                                            Quantidade de passageiros:
                                        </label>

                                        <input
                                            type="number"
                                            class="form-control"
                                            id="quantidade"
                                            name="quantidade"
                                            min="1"
                                            max="<%= pacote.getVagasDisponiveis() %>"
                                            value="1"
                                            required>

                                        <small class="text-muted">
                                            Limite de
                                            <%= pacote.getVagasDisponiveis() %>
                                            passageiros para este pacote.
                                        </small>

                                    </div>

                                    <button type="submit"
                                            class="btn btn-primary w-100">
                                        Solicitar reserva
                                    </button>

                                </form>

                            </div>
                        </div>

                    <% } %>

                <% } else { %>

                    <div class="alert alert-warning text-center">
                        Pacote não encontrado.
                    </div>

                <% } %>

                <div class="d-flex flex-wrap justify-content-center gap-2 mt-4">

                    <a href="${pageContext.request.contextPath}/consultar-pacotes.html"
                       class="btn btn-primary">
                        Voltar aos pacotes
                    </a>

                    <a href="${pageContext.request.contextPath}/index.html"
                       class="btn btn-outline-primary">
                        Voltar ao início
                    </a>

                </div>

            </div>
        </div>
    </main>

    <footer>
        <div class="container">

            <h5 class="fw-bold">Agência de Viagens</h5>

            <p class="mb-0">
                Explore o mundo. Viva novas experiências.
            </p>

            <p class="mt-3 mb-0">
                &copy; 2026 Agência de Viagens. Todos os direitos reservados.
            </p>

        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
