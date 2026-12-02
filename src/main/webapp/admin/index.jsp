
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="main.Funcionario" %>

<%
    HttpSession sessao = request.getSession(false);

    Funcionario funcionario = sessao == null
        ? null
        : (Funcionario) sessao.getAttribute("funcionarioLogado");

    boolean gerente = funcionario != null
        && funcionario.getCargo() != null
        && funcionario.getCargo().trim().equalsIgnoreCase("Gerente");
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Painel administrativo | Book with us!</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

<nav class="navbar navbar-expand-lg navbar-light sticky-top shadow-sm">
    <div class="container">

        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/admin/index.jsp">
            Book with us!
        </a>

        <div class="ms-auto">
            <a href="${pageContext.request.contextPath}/logout"
               class="btn btn-outline-danger">
                Sair
            </a>
        </div>

    </div>
</nav>

<main>
    <div class="container">

        <section class="text-center mb-5">
            <h1 class="section-title">Painel administrativo</h1>

            <p class="lead">
                Gerencie os cadastros e as operações da agência.
            </p>
        </section>

        <section class="mb-5">

            <h2 class="section-title">Cadastros</h2>

            <div class="row g-4">

                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h3 class="h5">Clientes</h3>
                            <p>Cadastre novos clientes.</p>

                            <a href="cadastro-cliente.html"
                               class="btn btn-primary">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

                <% if (gerente) { %>
                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h3 class="h5">Funcionários</h3>
                            <p>Cadastre novos funcionários.</p>

                            <a href="cadastro-funcionario.html"
                               class="btn btn-primary">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>
                <% } %>

                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h3 class="h5">Pacotes</h3>
                            <p>Cadastre novos pacotes de viagem.</p>

                            <a href="cadastro-pacote.html"
                               class="btn btn-primary">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

            </div>
        </section>

        <section>

            <h2 class="section-title">Reservas</h2>

            <div class="row g-4">

                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h3 class="h5">Nova reserva</h3>
                            <p>Cadastre uma reserva.</p>

                            <a href="cadastro-reserva.html"
                               class="btn btn-primary">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h3 class="h5">Gerenciar reservas</h3>
                            <p>Confirme ou cancele reservas.</p>

                            <a href="gerenciar-reserva.html"
                               class="btn btn-primary">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h3 class="h5">Consultar reservas</h3>
                            <p>Consulte uma reserva pelo código.</p>

                            <a href="consultar-reserva.html"
                               class="btn btn-primary">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

            </div>
        </section>

        <div class="text-center mt-5">
            <a href="${pageContext.request.contextPath}/index.html"
               class="btn btn-outline-primary">
                Voltar ao site público
            </a>
        </div>

    </div>
</main>

<footer>
    <div class="container">
        <small>Book with us! — Painel administrativo</small>
    </div>
</footer>

</body>
</html>
