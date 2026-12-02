
package main.util;

import java.security.GeneralSecurityException;

import javax.swing.JPasswordField;
import javax.swing.JOptionPane;

public class GerarHashSenha {

    public static void main(String[] args) {

        JPasswordField campoSenha = new JPasswordField();

        int opcao = JOptionPane.showConfirmDialog(
            null,
            campoSenha,
            "Definir senha administrativa",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (opcao != JOptionPane.OK_OPTION) {
            System.out.println("Operação cancelada.");
            return;
        }

        char[] senha = campoSenha.getPassword();

        try {
            if (senha.length < 8) {
                JOptionPane.showMessageDialog(
                    null,
                    "A senha precisa ter pelo menos 8 caracteres."
                );
                return;
            }

            String hash = SenhaUtil.gerarHash(senha);

            System.out.println();
            System.out.println("HASH GERADO COM SUCESSO!");
            System.out.println();
            System.out.println("Execute este comando no MySQL Workbench:");
            System.out.println();
            System.out.println(
                "UPDATE usuario SET senha_hash = '" + hash
                + "' WHERE id_usuario = 1;"
            );

            JOptionPane.showMessageDialog(
                null,
                "Hash gerado! Consulte o Console do Eclipse."
            );

        } catch (GeneralSecurityException e) {
            JOptionPane.showMessageDialog(
                null,
                "Erro ao gerar hash: " + e.getMessage()
            );

        } finally {
            java.util.Arrays.fill(senha, '\0');
            campoSenha.setText("");
        }
    }
}
