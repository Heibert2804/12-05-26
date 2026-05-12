import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        validaciones v = new validaciones();
        System.out.println("Ingrese su correo: ");
        String correo = sc.next();
        v.esEmailValido(correo);
        

    }
}
