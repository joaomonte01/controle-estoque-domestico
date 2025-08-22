package singleton;

import model.Produto;
import observer.AlertaObserver;
import observer.EstoqueSubject;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Padrão de Projeto: Singleton
 * * Onde foi aplicado:
 * Na classe Estoque.
 * * Como foi implementado:
 * O construtor é privado, o que impede a criação de instâncias de forma direta.
 * O acesso à única instância da classe é feito através do método estático `getInstance()`.
 * Este método verifica se a instância já existe; se não, a cria e a retorna.
 * * Por que foi escolhido:
 * O sistema de controle de estoque doméstico deve ter um único ponto de acesso e controle sobre os produtos.
 * O padrão Singleton garante que toda a aplicação trabalhe com a mesma e única lista de produtos,
 * evitando inconsistências de dados e duplicidade de gerenciamento.
 */
public class Estoque implements EstoqueSubject {

    // Onde o padrão Singleton é aplicado.
    // A única instância da classe Estoque.
    private static Estoque instance;
    private List<Produto> produtos;
    private List<AlertaObserver> observers;

    // Construtor privado para evitar a criação de instâncias externas.
    private Estoque() {
        this.produtos = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    // O método estático getInstance() é o ponto de acesso global.
    public static Estoque getInstance() {
        if (instance == null) {
            instance = new Estoque();
        }
        return instance;
    }

    // Métodos para o padrão Observer
    @Override
    public void addObserver(AlertaObserver observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(AlertaObserver observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (AlertaObserver observer : observers) {
            observer.atualizar(this);
        }
    }

    // Métodos de negócio do Estoque
    public void adicionarProduto(Produto produto) {
        this.produtos.add(produto);
        System.out.println("Produto adicionado: " + produto.getNome());
        // Notifica os observadores sobre a mudança.
        notifyObservers();
    }

    public void removerProduto(String nomeProduto) {
        this.produtos.removeIf(p -> p.getNome().equalsIgnoreCase(nomeProduto));
        System.out.println("Produto removido: " + nomeProduto);
        notifyObservers();
    }

    public void atualizarProduto(String nomeProduto, int novaQuantidade, Date novaDataValidade) {
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                produto.setQuantidade(novaQuantidade);
                produto.setDataValidade(novaDataValidade);
                System.out.println("Produto atualizado: " + produto.getNome());
                notifyObservers();
                return;
            }
        }
    }


    public List<Produto> listarProdutos() {
        return new ArrayList<>(this.produtos);
    }
}