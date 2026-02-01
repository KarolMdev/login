import java.util.Arrays;

public class autenticacion {

    // Usuario fijo (simulación)
    private static final String USUARIO_VALIDO = "karol";

    
    private static final String PASSWORD_HASH =
            "C9B/PfXRNOy06YK6GLgVz090D2ZYG/EOcb0glclrqrw=";

    private static final int MAX_INTENTOS = 3;
    private int intentos = 0;
    private boolean bloqueado = false;

    public boolean autenticar(String usuario, char[] password) {

        if (bloqueado) {
            return false;
        }

        if (!USUARIO_VALIDO.equals(usuario)) {
            intentos++;
            bloquearSiEsNecesario();
            return false;
        }

        try {
            boolean correcto =
                    contraseña.verifyPassword(password, PASSWORD_HASH);

            if (correcto) {
                intentos = 0;
                return true;
            } else {
                intentos++;
                bloquearSiEsNecesario();
                return false;
            }

        } catch (Exception e) {
            return false;
        } finally {
            Arrays.fill(password, '0');
        }
    }

    private void bloquearSiEsNecesario() {
        if (intentos >= MAX_INTENTOS) {
            bloqueado = true;
        }
    }

    public boolean isBloqueado() {
        return bloqueado;
    }
}
