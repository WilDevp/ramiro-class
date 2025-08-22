import com.udigital.principiossolid.srp.buenaspracticas.data.ValidarUsuario;
import com.udigital.principiossolid.srp.buenaspracticas.model.Usuario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nombre = "";
        String email = "";
        Usuario usuario;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el nombre del usuario");
        nombre = sc.nextLine();
        System.out.println("Introduzca el email del usuario");
        email = sc.nextLine();
        sc.close();
        usuario = new Usuario(nombre, email);

        ValidarUsuario validarUsuario = new ValidarUsuario();
        validarUsuario.validarEmail(usuario.getEmail());
        validarUsuario.validarNombre(usuario.getNombre());
        System.out.println("clase de validacion de email " + validarUsuario.validarEmail(usuario.getEmail()) + "\n nombre: " + validarUsuario.validarNombre(usuario.getNombre()));

    }
}
