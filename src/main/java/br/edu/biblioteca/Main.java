package br.edu.biblioteca;

import br.edu.biblioteca.factory.*;
import br.edu.biblioteca.modelo.*;
import br.edu.biblioteca.observer.*;

public class Main {
    public static void main(String[] args) {
        ItemFactory livroFactory = new LivroFisicoFactory();
        ItemFactory ebookFactory = new EbookFactory();
        ItemFactory revistaFactory = new RevistaFactory();
        Item livro = livroFactory.cadastrarItem("Dom Casmurro", "Machado de Assis");
        Item ebook = ebookFactory.cadastrarItem("O Alienista", "Machado de Assis");
        Item revista = revistaFactory.cadastrarItem("Superinteressante", "Editora Abril");
        Usuario usuario = new Usuario("Ana", "ana@example.com", "(48) 99999-0000");
        Observer email = new NotificadorEmail(usuario);
        Observer sms = new NotificadorSMS(usuario);
        Observer whatsapp = new NotificadorWhatsApp(usuario);

        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimo.adicionarObserver(email);
        emprestimo.adicionarObserver(sms);
        emprestimo.realizarEmprestimo();
        emprestimo.verificarAtraso();
        emprestimo.removerObserver(sms);
        emprestimo.devolver();
        System.out.println("Livro disponível: " + livro.isDisponivel());

        Emprestimo emprestimoEbook = new Emprestimo(ebook, usuario);
        emprestimoEbook.adicionarObserver(email);
        emprestimoEbook.realizarEmprestimo();
        emprestimoEbook.devolver();
        System.out.println("E-book disponível: " + ebook.isDisponivel());

        // Extensão (Parte 2): revista (prazo de 3 dias) notificada por e-mail e WhatsApp
        Emprestimo emprestimoRevista = new Emprestimo(revista, usuario);
        emprestimoRevista.adicionarObserver(email);
        emprestimoRevista.adicionarObserver(whatsapp);
        emprestimoRevista.realizarEmprestimo();
        emprestimoRevista.devolver();
        System.out.println("Revista disponível: " + revista.isDisponivel());
    }
}
