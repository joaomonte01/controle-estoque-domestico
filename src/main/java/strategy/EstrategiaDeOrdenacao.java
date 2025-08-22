package strategy;

import model.Produto;
import java.util.List;

/**
 * Padrão de Projeto: Strategy
 * * Onde foi aplicado:
 * Na lógica de ordenação de produtos para a geração de relatórios.
 * * Como foi implementado:
 * A interface `EstrategiaDeOrdenacao` define a operação `ordenar()`.
 * Classes concretas como `OrdenacaoPorCategoria` e `OrdenacaoPorDataDeValidade`
 * implementam essa interface, cada uma encapsulando um algoritmo de ordenação diferente.
 * * Por que foi escolhido:
 * Permite ao sistema alternar dinamicamente entre diferentes lógicas de ordenação
 * sem alterar o código do relatório. Adicionar uma nova forma de ordenação no futuro
 * (por exemplo, por nome) seria tão simples quanto criar uma nova classe que implementa
 * a interface `EstrategiaDeOrdenacao`.
 */
public interface EstrategiaDeOrdenacao {
    List<Produto> ordenar(List<Produto> produtos);
}