package br.com.estoque.view;

import java.util.Scanner;
import java.util.Locale;

public class EstoqueView {
    private Scanner entrada = new Scanner(System.in)
            .useLocale(Locale.forLanguageTag("pt-BR"));

    public void exibirTitulo() {
        System.out.println("===================================");
        System.out.println(" SISTEMA DE CONTROLE DE ESTOQUE ");
        System.out.println("===================================");

    }

    public int lerInteiro(String mensagem) {
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        entrada.nextLine();
        return valor;
    }

    public String lerTexto(String mensagem) {
        String texto;
        System.out.print(mensagem);
        texto = entrada.nextLine();
        return texto;

    }

    public double lerDecimal(String mensagem) {
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        entrada.nextLine();
        return valor;

    }
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);

    }

    public void exibirRelatorio(int codigo, String nome, double preco, int estoqueInicial, int quantidadeEntrada, int quantidadeSaida, int estoqueFinal, double valorTotal) {
        System.out.println("\n========================================");
        System.out.println("  Relatorio de Estoque");
        System.out.println("===========================================");
        System.out.println("codigo:" + codigo);
        System.out.println("produto: " + nome);
        System.out.printf(Locale.forLanguageTag("pt-BR"),"preco unitario: R$ %.2f%n", preco);
        System.out.println("EStoque inicial: " + estoqueInicial);
        System.out.println("Entradas: " + quantidadeEntrada);
        System.out.println("Saidas: " + quantidadeSaida);
        System.out.println("Estoque final: " + estoqueFinal);
        System.out.printf(Locale.forLanguageTag("pt-BR"), "valor total: R$ %.2f%n", valorTotal);
        System.out.println("===============================================================================");
    }

    public void fechar() {
        entrada.close();
    }



    }