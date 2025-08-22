# Sistema de Controle de Estoque Doméstico

Este é um projeto individual de aplicação de Padrões de Projeto, focado em um sistema simples de controle de estoque doméstico via terminal.

## Padrões de Projeto Aplicados

O projeto demonstra a aplicação dos seguintes padrões de projeto:

- **Singleton:** Para garantir uma única instância da classe `Estoque`, que gerencia todos os produtos.
- **Facade:** Para fornecer uma interface simplificada e unificada para o subsistema de estoque.
- **Strategy:** Para permitir a alternância entre diferentes algoritmos de ordenação na geração de relatórios.
- **Observer:** Para implementar um sistema de alerta sobre produtos com baixa quantidade, desacoplando a lógica de alerta da classe de estoque.

## Requisitos de Ambiente

Para executar este projeto, você precisará ter o **JDK (Java Development Kit)** instalado em sua máquina. Recomenda-se a versão 8 ou superior.

## Como Executar o Projeto

Siga os passos abaixo para compilar e executar o projeto em seu ambiente:

1.  **Estrutura de Pastas:**
    Certifique-se de que a estrutura de pastas do seu projeto está organizada da seguinte forma:
    ```
    .
    └── src
        └── main
            └── java
                ├── facade
                │   └── SistemaEstoqueFacade.java
                ├── main
                │   └── Main.java
                ├── model
                │   └── Produto.java
                ├── observer
                │   ├── AlertaDeQuantidadeBaixa.java
                │   ├── AlertaObserver.java
                │   └── EstoqueSubject.java
                ├── singleton
                │   └── Estoque.java
                └── strategy
                    ├── EstrategiaDeOrdenacao.java
                    ├── OrdenacaoPorCategoria.java
                    └── OrdenacaoPorDataDeValidade.java
    ```

2.  **Acessar o Terminal:**
    Abra um terminal e navegue até a pasta `src/main/java/` do projeto.

3.  **Compilar o Código:**
    Execute o seguinte comando para compilar todos os arquivos `.java`:
    ```bash
    javac */*.java
    ```
    Se o comando não funcionar, pode ser necessário compilar cada pacote individualmente:
    ```bash
    javac main/Main.java facade/SistemaEstoqueFacade.java model/Produto.java observer/*.java singleton/*.java strategy/*.java
    ```

4.  **Executar a Aplicação:**
    Após a compilação, execute a classe principal `Main` usando o seguinte comando:
    ```bash
    java main.Main
    ```

5.  **Interação:**
    O programa iniciará um menu interativo no terminal, permitindo que você adicione, remova, atualize e gere relatórios de produtos.

---



