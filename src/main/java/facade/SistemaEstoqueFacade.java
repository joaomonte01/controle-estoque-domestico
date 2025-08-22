package facade;

import model.Produto;
import observer.AlertaDeQuantidadeBaixa;
import observer.AlertaObserver;
import singleton.Estoque;
import strategy.EstrategiaDeOrdenacao;
import java.util.List;

/**
 * Padrão de Projeto: Facade
 * * Onde foi aplicado:
 * Na classe `SistemaEstoqueFacade`.
 * * Como foi implementado:
 * A classe `SistemaEstoqueFacade` fornece uma interface unificada e simplificada para
 * um subsistema mais complexo, que neste caso é composto pelo Estoque (Singleton),
 * as Estratégias de Ordenação (Strategy) e os Alertas (Observer).
 * * Por que foi escolhido:
 * O Facade reduz a complexidade e as dependências para o cliente (a classe `Main`).
 * Em vez de a classe `Main` ter que interagir diretamente com o `Estoque`, as estratégias
 * e os observadores, ela simplesmente chama métodos de alto nível da fachada, como
 * `cadastrarProduto()` e `gerarRelatorio()`.
 */
public class SistemaEstoqueFacade {
    private Estoque estoque;

    public SistemaEstoqueFacade() {
        // O facade interage com a única instância do estoque.
        this.estoque = Estoque.getInstance();

        // Registra os observadores no estoque.
        AlertaObserver alertaQuantidade = new AlertaDeQuantidadeBaixa();
        this.estoque.addObserver(alertaQuantidade);
    }

    public void cadastrarProduto(Produto produto) {
        estoque.adicionarProduto(produto);
    }

    public void removerProduto(String nome) {
        estoque.removerProduto(nome);
    }

    public void atualizarProduto(String nome, int novaQuantidade, java.util.Date novaDataValidade) {
        estoque.atualizarProduto(nome, novaQuantidade, novaDataValidade);
    }

    public void gerarRelatorio(EstrategiaDeOrdenacao estrategia) {
        List<Produto> produtos = estoque.listarProdutos();
        List<Produto> produtosOrdenados = estrategia.ordenar(produtos);

        System.out.println("\n--- Relatório de Estoque ---");
        for (Produto p : produtosOrdenados) {
            System.out.println(p.toString());
        }
        System.out.println("---------------------------\n");
    }
}