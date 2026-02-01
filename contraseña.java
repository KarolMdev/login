import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

public class contraseña {

    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    private static final String SALT = "SaltSeguroAcademico";

    public static String hashPassword(char[] password)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        PBEKeySpec spec =
                new PBEKeySpec(password, SALT.getBytes(), ITERATIONS, KEY_LENGTH);
        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();
        return Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verifyPassword(char[] password, String storedHash)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        return hashPassword(password).equals(storedHash);
    }
}
