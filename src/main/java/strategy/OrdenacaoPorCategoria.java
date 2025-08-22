package strategy;

import model.Produto;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrdenacaoPorCategoria implements EstrategiaDeOrdenacao {
    @Override
    public List<Produto> ordenar(List<Produto> produtos) {
        // Implementação do algoritmo de ordenação por categoria.
        return produtos.stream()
                .sorted(Comparator.comparing(Produto::getCategoria))
                .collect(Collectors.toList());
    }
}