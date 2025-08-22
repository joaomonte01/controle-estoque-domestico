package observer;

import singleton.Estoque;

/**
 * Padrão de Projeto: Observer
 * * Onde foi aplicado:
 * Na lógica de alertas de produtos.
 * * Como foi implementado:
 * A interface `EstoqueSubject` define os métodos para adicionar, remover e notificar observadores.
 * A interface `AlertaObserver` define o método `atualizar()`, que é chamado quando uma notificação ocorre.
 * A classe `Estoque` é o "sujeito" que notifica, e `AlertaDeQuantidadeBaixa` é o "observador" que reage à notificação.
 * * Por que foi escolhido:
 * Permite que a lógica de alertas seja desacoplada da lógica do estoque. O estoque
 * não precisa saber como os alertas são implementados; ele apenas os notifica de uma mudança,
 * e os observadores se encarregam de sua própria reação. Isso facilita a adição de novos
 * tipos de alertas no futuro (como alertas de validade) sem modificar a classe `Estoque`.
 */
public interface AlertaObserver {
    void atualizar(Estoque estoque);
}