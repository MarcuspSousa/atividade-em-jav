package br.com.estoque.model;

public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int quantidade;


    public int getCodigo() { return codigo;}
    public String getNome() {return nome;}
    public double getPreco() {return preco; }
    public int getQuantidade() {return quantidade; }

    public void setCodigo(int codigo) { this.codigo = codigo;}
    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preco nao pode ser negativo.");
        }
        this.preco = preco;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("O estoque nao pode ser negativo.");
        }
        this.quantidade = quantidade;
    }


    //regras de negocio
    public void adicionarEstoque(int entrada) {
        if (entrada < 0) {
            throw new IllegalArgumentException("A entrada nao pode ser negativa.");
        }
        quantidade = quantidade + entrada;

    }

    public void retirarEstoque(int saida) {
        if (saida < 0 || saida > quantidade) {
            throw new IllegalArgumentException("Quantidade de saida invalida.");
        }
        quantidade = quantidade - saida;
    }

    public double calcularValorTotal() {
        double valorTotal;
        valorTotal = quantidade * preco;
        return valorTotal;

    }

}