package SistemaNotificações.System;

import SistemaNotificações.Interface.Notificador;

public class EmailNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}
