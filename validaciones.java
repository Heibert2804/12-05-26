import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class validaciones {
     public static boolean esEmailValido(String email) {
        // Expresión regular para validar formato básico
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public static void main(String[] args) {
        String email = "ejemplo@correo.com";
        System.out.println("¿Es válido? " + esEmailValido(email)); // Retorna true
    }
}
