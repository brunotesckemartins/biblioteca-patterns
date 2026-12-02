package br.edu.biblioteca.modelo;

public class Revista extends Item {

    public Revista(String titulo, String autor) {
        super(titulo, autor);
    }

    @Override
    public int getPrazoEmprestimoDias() {
        return 3;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }
}
