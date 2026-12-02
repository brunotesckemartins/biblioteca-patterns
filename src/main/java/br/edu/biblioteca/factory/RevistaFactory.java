package br.edu.biblioteca.factory;

import br.edu.biblioteca.modelo.Item;
import br.edu.biblioteca.modelo.Revista;

public class RevistaFactory extends ItemFactory {

    @Override
    protected Item criarItem(String titulo, String autor) {
        return new Revista(titulo, autor);
    }
}
