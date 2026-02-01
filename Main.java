import javax.swing.*;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;
import java.util.Arrays;
import java.util.regex.Pattern;

public class Main {

    
    private static final String EMAIL_VALIDO = "karol@gmail.com";

    
    private static final String PASSWORD_HASH =
            "C9B/PfXRNOy06YK6GLgVz090D2ZYG/EOcb0glclrqrw=";

    private static final String SALT = "SaltSeguroAcademico";
    private static final int MAX_INTENTOS = 3;
    private static int intentos = 0;

    
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static void main(String[] args) {

        boolean sesionExitosa = false;

        while (!sesionExitosa) {

            String email = JOptionPane.showInputDialog(
                    null,
                    "Ingrese su correo electrónico:",
                    "Acceso al Sistema",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (email == null) {
                System.exit(0);
            }

            // Validación de formato de correo
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                JOptionPane.showMessageDialog(
                        null,
                        "❌ Formato de correo no válido.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            JPasswordField passwordField = new JPasswordField();
            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    passwordField,
                    "Ingrese la contraseña:",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (opcion != JOptionPane.OK_OPTION) {
                System.exit(0);
            }

            char[] password = passwordField.getPassword();

            boolean acceso = autenticar(email, password);

            if (acceso) {
                JOptionPane.showMessageDialog(
                        null,
                        "✅ Acceso concedido al sistema.",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                );
                sesionExitosa = true;
            } else {
                intentos++;
                JOptionPane.showMessageDialog(
                        null,
                        " Acceso rechazado. Intento " + intentos + " de " + MAX_INTENTOS,
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                if (intentos >= MAX_INTENTOS) {
                    JOptionPane.showMessageDialog(
                            null,
                            " Cuenta bloqueada por demasiados intentos.",
                            "Bloqueo",
                            JOptionPane.ERROR_MESSAGE
                    );
                    System.exit(0);
                }
            }

            Arrays.fill(password, '0');
        }
    }

    private static boolean autenticar(String email, char[] password) {

        if (!EMAIL_VALIDO.equalsIgnoreCase(email)) {
            return false;
        }

        try {
            String hashIngresado = hashPassword(password);
            return PASSWORD_HASH.equals(hashIngresado);
        } catch (Exception e) {
            return false;
        }
    }

    private static String hashPassword(char[] password)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        PBEKeySpec spec =
                new PBEKeySpec(password, SALT.getBytes(), 65536, 256);

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();
        return Base64.getEncoder().encodeToString(hash);
    }
}
