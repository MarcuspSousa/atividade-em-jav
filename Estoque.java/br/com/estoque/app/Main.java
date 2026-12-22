package br.com.estoque.app;

import br.com.estoque.model.Produto;
import controller.EstoqueController;
import br.com.estoque.view.EstoqueView;


public class Main {

    public static void main(String[] args) {
        Produto produto = new Produto();
        EstoqueView view = new EstoqueView();
        EstoqueController controller = new EstoqueController(produto, view);
        try {
            controller.executar();
        } finally {
            view.fechar();
        }
    }

}