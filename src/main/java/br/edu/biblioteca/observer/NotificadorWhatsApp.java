package br.edu.biblioteca.observer;

import br.edu.biblioteca.modelo.Usuario;

public class NotificadorWhatsApp implements Observer {
    private final Usuario usuario;

    public NotificadorWhatsApp(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void atualizar(String mensagem) {
        System.out.println("[WhatsApp] " + usuario.getTelefone() + ": " + mensagem);
    }
}
