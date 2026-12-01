
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <title>Resultado da Consulta</title>
</head>

<body>

    <h1>Dados da Reserva</h1>

    <p><strong>Código:</strong> ${reserva.codigo}</p>

    <p><strong>Data:</strong> ${reserva.data}</p>

    <p><strong>Status:</strong> ${reserva.status}</p>

    <br>

    <a href="consultar-reserva.html">Consultar outra reserva</a>

    <br><br>

    <a href="index.html">Voltar ao início</a>

</body>

</html>
