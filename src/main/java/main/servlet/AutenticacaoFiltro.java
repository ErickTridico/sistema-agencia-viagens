
package main.servlet;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import main.Funcionario;

@WebFilter(urlPatterns = {
    "/admin/*",
    "/cliente",
    "/funcionario",
    "/pacote",
    "/reserva",
    "/gerenciar-reserva",
    "/consultar-reserva"
})
public class AutenticacaoFiltro implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest requisicao =
            (HttpServletRequest) request;

        HttpServletResponse resposta =
            (HttpServletResponse) response;

        resposta.setHeader("Cache-Control", "no-store");
        resposta.setHeader("Pragma", "no-cache");
        resposta.setDateHeader("Expires", 0);

        HttpSession sessao = requisicao.getSession(false);

        Object usuarioLogado = sessao == null
            ? null
            : sessao.getAttribute("funcionarioLogado");

        if (!(usuarioLogado instanceof Funcionario)) {

            resposta.sendRedirect(
                requisicao.getContextPath()
                + "/login.html?erro=acesso"
            );

            return;
        }

        Funcionario funcionario = (Funcionario) usuarioLogado;

        String caminho = requisicao.getRequestURI()
            .substring(requisicao.getContextPath().length());

        boolean acessoCadastroFuncionario =
            caminho.equals("/admin/cadastro-funcionario.html")
            || caminho.equals("/funcionario");

        boolean gerente =
            funcionario.getCargo() != null
            && funcionario.getCargo().trim()
                .equalsIgnoreCase("Gerente");

        if (acessoCadastroFuncionario && !gerente) {

            resposta.sendRedirect(
                requisicao.getContextPath()
                + "/admin/index.jsp?erro=permissao"
            );

            return;
        }

        chain.doFilter(request, response);
    }
}
