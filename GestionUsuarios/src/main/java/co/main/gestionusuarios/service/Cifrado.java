package co.main.gestionusuarios.service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class Cifrado {
    private static final String ALGORITHM = "AES";
    private static final String CLAVE_SECRETA = "IAMPOWERFULLTHANGOD90000";
    public static String cifrar(String mensaje) throws Exception{
        SecretKeySpec secretKey = new SecretKeySpec(CLAVE_SECRETA.getBytes(), ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] mensajeBytes = mensaje.getBytes("UTF-8");
        byte[] mensajeCifrado = cipher.doFinal(mensajeBytes);
        return Base64.getEncoder().encodeToString(mensajeCifrado);
    }

    public static String descifrar(String mensajeCifrado) throws Exception{
        SecretKeySpec secretKey = new SecretKeySpec(CLAVE_SECRETA.getBytes(), ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] mensajeCifradoBytes = Base64.getDecoder().decode(mensajeCifrado);
        byte[] mensajeDescifrado = cipher.doFinal(mensajeCifradoBytes);
        return new String(mensajeDescifrado, "UTF-8");
    }
}
