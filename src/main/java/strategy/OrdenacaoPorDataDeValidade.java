package strategy;

import model.Produto;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrdenacaoPorDataDeValidade implements EstrategiaDeOrdenacao {
    @Override
    public List<Produto> ordenar(List<Produto> produtos) {
        // Implementação do algoritmo de ordenação por data de validade.
        return produtos.stream()
                .sorted(Comparator.comparing(Produto::getDataValidade))
                .collect(Collectors.toList());
    }
}