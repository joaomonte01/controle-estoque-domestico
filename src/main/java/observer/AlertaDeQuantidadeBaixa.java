package observer;

import model.Produto;
import singleton.Estoque;
import java.util.List;

public class AlertaDeQuantidadeBaixa implements AlertaObserver {
    private final int QUANTIDADE_MINIMA = 3;

    @Override
    public void atualizar(Estoque estoque) {
        List<Produto> produtos = estoque.listarProdutos();
        System.out.println("--- Verificando produtos com baixa quantidade... ---");
        for (Produto p : produtos) {
            if (p.getQuantidade() <= QUANTIDADE_MINIMA) {
                System.out.println("!!! ALERTA: " + p.getNome() + " está com a quantidade baixa (" + p.getQuantidade() + ") !!!");
            }
        }
    }
}