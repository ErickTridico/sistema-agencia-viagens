
package main.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class SenhaUtil {

    private static final int ITERACOES = 210000;
    private static final int TAMANHO_SALT = 16;
    private static final int TAMANHO_HASH = 256;

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";

    public static String gerarHash(char[] senha)
            throws GeneralSecurityException {

        byte[] salt = new byte[TAMANHO_SALT];
        new SecureRandom().nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
            senha,
            salt,
            ITERACOES,
            TAMANHO_HASH
        );

        try {
            SecretKeyFactory factory =
                SecretKeyFactory.getInstance(ALGORITMO);

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return "pbkdf2$" + ITERACOES + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    public static boolean verificarSenha(
            char[] senha,
            String hashArmazenado) throws GeneralSecurityException {

        if (hashArmazenado == null) {
            return false;
        }

        String[] partes = hashArmazenado.split("\\$");

        if (partes.length != 4 || !"pbkdf2".equals(partes[0])) {
            return false;
        }

        int iteracoes = Integer.parseInt(partes[1]);

        if (iteracoes <= 0 || iteracoes > 1000000) {
            return false;
        }

        byte[] salt = Base64.getDecoder().decode(partes[2]);
        byte[] hashOriginal = Base64.getDecoder().decode(partes[3]);

        PBEKeySpec spec = new PBEKeySpec(
            senha,
            salt,
            iteracoes,
            hashOriginal.length * 8
        );

        try {
            SecretKeyFactory factory =
                SecretKeyFactory.getInstance(ALGORITMO);

            byte[] hashCalculado =
                factory.generateSecret(spec).getEncoded();

            return MessageDigest.isEqual(
                hashOriginal,
                hashCalculado
            );

        } finally {
            spec.clearPassword();
        }
    }
}
