package com.example.producto_service.security;

import org.springframework.stereotype.Component;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class JwtUtil {

    private static final String SECRET = "ClaveSecretaMpazPro2026SuperSeguraParaJwt!";
    private static final long EXPIRACION_MS = 86400000L; // 24 horas

    public String generarToken(String username) {
        long ahora = System.currentTimeMillis();
        long exp = ahora + EXPIRACION_MS;

        String header = base64Url("{\"alg\":\"HS256\",\"typ\":\"JWT\"}");
        String payload = base64Url("{\"sub\":\"" + username + "\",\"iat\":" + (ahora / 1000) + ",\"exp\":" + (exp / 1000) + "}");
        String firma = firmar(header + "." + payload);

        return header + "." + payload + "." + firma;
    }

    public boolean validarToken(String token) {
        try {
            String[] partes = token.split("\\.");
            if (partes.length != 3) return false;
            String firmaEsperada = firmar(partes[0] + "." + partes[1]);
            return firmaEsperada.equals(partes[2]);
        } catch (Exception e) {
            return false;
        }
    }

    private String firmar(String datos) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hash = mac.doFinal(datos.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error al firmar JWT", e);
        }
    }

    private String base64Url(String texto) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(texto.getBytes(StandardCharsets.UTF_8));
    }
}