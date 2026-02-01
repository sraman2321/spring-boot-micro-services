//package com.rs.users.security;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.security.KeyFactory;
//import java.security.interfaces.RSAPublicKey;
//import java.security.spec.X509EncodedKeySpec;
//import java.util.Base64;
//
//@Component
//public class SecurityKeys {
//
//    private static RSAPublicKey publicKey;
//
//    public SecurityKeys(@Value("${jwt.public-key}") String publicKeyPem) {
//        publicKey = parsePublicKey(publicKeyPem);
//    }
//
//    public static RSAPublicKey getPublicKey() {
//        if (publicKey == null) {
//            throw new IllegalStateException("RSA public key not initialized");
//        }
//        return publicKey;
//    }
//
//    private RSAPublicKey parsePublicKey(String pem) {
//        try {
//            String cleaned = pem
//                    .replace("-----BEGIN PUBLIC KEY-----", "")
//                    .replace("-----END PUBLIC KEY-----", "")
//                    .replaceAll("\\s", "");
//
//            byte[] decoded = Base64.getDecoder().decode(cleaned);
//            X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
//            KeyFactory kf = KeyFactory.getInstance("RSA");
//            return (RSAPublicKey) kf.generatePublic(spec);
//
//        } catch (Exception e) {
//            throw new IllegalStateException("Failed to parse RSA public key", e);
//        }
//    }
//}
