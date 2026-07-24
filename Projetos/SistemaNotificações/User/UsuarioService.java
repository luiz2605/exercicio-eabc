package SistemaNotificações.User;

import SistemaNotificações.Interface.Notificador;

public class UsuarioService {

    Notificador notificador;

    public UsuarioService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void registrar (String nome){
        System.out.println("Usuario " + nome + " registrado");
        notificador.enviarMensagem("Bem vindo" + nome);
    }
}
