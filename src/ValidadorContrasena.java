// Excepción personalizada
class PasswordException extends Exception {
    public PasswordException(String mensaje) {
        super(mensaje);
    }
}

public class ValidadorContrasena {

    // Método que valida la contraseña
    public static void validarPassword(String pass) throws PasswordException {
        if (pass == null || pass.isEmpty()) {
            throw new PasswordException("La contraseña no puede estar vacía.");
        }

        if (pass.length() < 8) {
            throw new PasswordException("La contraseña debe tener al menos 8 caracteres.");
        }

        if (!pass.matches(".\\d.")) { // verifica que contenga un número
            throw new PasswordException("La contraseña debe contener al menos un número.");
        }
    }

    // Programa principal
    public static void main(String[] args) {
        String[] contrasenas = {"hola", "segura123", "abcdefghi", ""};

        for (String pass : contrasenas) {
            try {
                System.out.println("Probando contraseña: " + pass);
                validarPassword(pass);
                System.out.println(" Contraseña válida\n");
            } catch (PasswordException e) {
                System.out.println(" Error: " + e.getMessage() + "\n");
            }
        }
    }
}