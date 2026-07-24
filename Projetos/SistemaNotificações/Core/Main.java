package SistemaNotificações.Core;

import SistemaNotificações.System.EmailNotificador;
import SistemaNotificações.User.UsuarioService;

public class Main {

    public static void main(String[] args) {

        UsuarioService usuarioService1 = new UsuarioService(new EmailNotificador());
        usuarioService1.registrar("Luiz");

        UsuarioService usuarioService2 = new UsuarioService(new EmailNotificador());
        usuarioService2.registrar("Joao");

        UsuarioService usuarioService3 = new UsuarioService(new EmailNotificador());
        usuarioService3.registrar("Valentin");
    }
}
