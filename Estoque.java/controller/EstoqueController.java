package controller;

import br.com.estoque.model.Produto;
import br.com.estoque.view.EstoqueView;

public class EstoqueController {
    private final Produto produto;
    private final EstoqueView view;

    public EstoqueController(Produto produto, EstoqueView view) {
        this.produto = produto;
        this.view = view;
    }

    public void executar() {
        view.exibirTitulo();

        int codigo = view.lerInteiro("Codigo do produto: ");
        String nome = view.lerTexto("Nome do produto: ");
        double preco;
        do {
            preco = view.lerDecimal("Preco unitario: R$ ");
            if (preco < 0) {
                view.exibirMensagem("O preco nao pode ser negativo.");
            }
        } while (preco < 0);

        int estoqueInicial;
        do {
            estoqueInicial = view.lerInteiro("Estoque inicial: ");
            if (estoqueInicial < 0) {
                view.exibirMensagem("O estoque inicial nao pode ser negativo.");
            }
        } while (estoqueInicial < 0);

        produto.setCodigo(codigo);
        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setQuantidade(estoqueInicial);

        view.exibirMensagem("\nMovimentacao de estoque");
        int quantidadeEntrada;
        do {
            quantidadeEntrada = view.lerInteiro("Quantidade de entrada: ");
            if (quantidadeEntrada < 0) {
                view.exibirMensagem("A entrada nao pode ser negativa.");
            }
        } while (quantidadeEntrada < 0);
        produto.adicionarEstoque(quantidadeEntrada);

        int quantidadeSaida;
        do {
            quantidadeSaida = view.lerInteiro("Quantidade de saida: ");
            if (quantidadeSaida < 0 || quantidadeSaida > produto.getQuantidade()) {
                view.exibirMensagem("A saida deve estar entre 0 e o estoque disponivel.");
            }
        } while (quantidadeSaida < 0 || quantidadeSaida > produto.getQuantidade());
        produto.retirarEstoque(quantidadeSaida);

        int estoqueFinal = produto.getQuantidade();
        double valorTotal = produto.calcularValorTotal();
        view.exibirRelatorio(
                produto.getCodigo(),
                produto.getNome(),
                produto.getPreco(),
                estoqueInicial,
                quantidadeEntrada,
                quantidadeSaida,
                estoqueFinal,
                valorTotal);
    }
}
