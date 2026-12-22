# 📦 Sistema de Controle de Estoque

Projeto em **Java** para iniciantes. Roda no console, cadastra um produto, registra entrada e saída e mostra um relatório.

## ✨ O que o sistema faz

- Cadastra código, nome, preço e estoque inicial
- Registra entrada e saída de produtos
- Calcula o estoque final e o valor total
- Exibe um relatório

## 🗂️ Estrutura do projeto

```
ControlerEstoque
└── src
    ├── br.com.estoque.app
    │   └── Main.java               → inicia o programa
    ├── br.com.estoque.controller
    │   └── EstoqueController.java  → controla o fluxo
    ├── br.com.estoque.model
    │   └── Produto.java            → dados e regras
    └── br.com.estoque.view
        └── EstoqueView.java        → entrada e saída na tela
```

Se o projeto usar módulos, há também o `src/module-info.java`.

## ▶️ Como executar (Eclipse)

1. Instale o **JDK** e o **Eclipse**.
2. Abra o projeto em **File → Open Projects from File System**.
3. Clique com o botão direito em `Main.java`.
4. Escolha **Run As → Java Application**.

## 🧪 Exemplo de teste

| Campo | Valor digitado |
|---|---|
| Código | 1 |
| Nome | Caderno |
| Preço | 2,50 |
| Estoque inicial | 10 |
| Entrada | 5 |
| Saída | 3 |

**Resultado esperado:** estoque final `12` e valor total `R$ 30,00`.

> ⚠️ Digite o preço com **vírgula**, pois o programa usa o padrão brasileiro.

## 📚 Conceitos praticados

- **Classes e objetos:** `Produto` representa um item do estoque
- **Encapsulamento:** atributos `private` com *getters* e *setters*
- **Pacotes:** organizam os arquivos por responsabilidade
- **MVC:** separa dados (*model*), tela (*view*) e controle (*controller*)
- **Scanner:** lê o que o usuário digita

## 🚀 Próximas melhorias

- [ ] Impedir saída maior que o estoque
- [ ] Não aceitar valores negativos
- [ ] Cadastrar vários produtos com `ArrayList`
- [ ] Criar um menu de opções

## 👤 Autor

**Marcus Paulo de Oliveira Sousa**
Estudante de Análise de Sistemas e Engenharia de Software
