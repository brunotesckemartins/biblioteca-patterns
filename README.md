# Biblioteca Patterns

Projeto acadêmico em Java que demonstra os padrões de projeto Factory Method e Observer em um sistema de biblioteca.

## Factory Method

Delega a criação dos itens às subclasses de `ItemFactory`, mantendo a lógica comum de cadastro no método `cadastrarItem`.

- `Item`: classe abstrata dos itens do acervo.
- `LivroFisico` e `Ebook`: itens concretos, com prazos de empréstimo de 14 e 7 dias, respectivamente.
- `ItemFactory`: fábrica abstrata que define o método `criarItem`.
- `LivroFisicoFactory` e `EbookFactory`: fábricas concretas.

## Observer

Permite notificar diferentes observadores sobre eventos de empréstimo sem depender de notificadores concretos.

- `Subject`: interface para adicionar, remover e notificar observadores.
- `Observer`: interface que define o método `atualizar`.
- `Emprestimo`: objeto observado, responsável por realizar empréstimos, devoluções e verificar atrasos.
- `NotificadorEmail` e `NotificadorSMS`: observadores concretos que simulam notificações no console, sem envio real.

## Estrutura

- `factory`: fábricas de itens.
- `modelo`: itens, usuário e empréstimo.
- `observer`: interfaces e notificadores.
- `Main`: demonstração dos dois padrões integrados.

## Como executar

Requisitos: Java 17 e Maven. Na raiz do projeto, execute:

```bash
mvn compile exec:java
```

O programa cadastra um livro físico e um e-book usando as fábricas, realiza empréstimos e devoluções e demonstra o cadastro e a remoção de observadores. Após remover o observador de SMS do empréstimo do livro, apenas o e-mail recebe a notificação de devolução. Os prazos são calculados conforme o tipo de item. A verificação de atraso só notifica se a data prevista já tiver passado; a execução normal não simula a passagem do tempo.

## Extensão (Parte 2)

### Factory Method estendido

O padrão Factory Method foi estendido para suportar um novo tipo de item do acervo sem alterar o código das classes existentes (`Item`, `ItemFactory`, `LivroFisico`, `Ebook` e suas fábricas):

- `Revista`: novo item concreto em `modelo` que estende `Item`, com prazo de empréstimo de 3 dias e tipo `"Revista"`.
- `RevistaFactory`: nova fábrica concreta em `factory` que estende `ItemFactory` e implementa `criarItem` retornando uma instância de `Revista`, reaproveitando a lógica comum de `cadastrarItem`.

### Observer estendido

O padrão Observer foi estendido com um novo canal de notificação, sem alterar `Subject`, `Observer`, `Emprestimo` nem os notificadores existentes:

- `NotificadorWhatsApp`: novo observador concreto em `observer` que implementa `Observer`. No método `atualizar`, simula o envio da mensagem pelo WhatsApp para o telefone do `Usuario`, assim como os outros notificadores, sem envio real.

Como o `Emprestimo` conhece apenas a interface `Observer`, basta registrar o novo notificador com `adicionarObserver` para que ele passe a receber os avisos de empréstimo, devolução e atraso.

### Como executar e testar

Requisitos: Java 17 e Maven. Na raiz do projeto, execute:

```bash
mvn compile exec:java
```

Na saída do console, verifique:

1. O cadastro de um item do tipo `Revista` via `RevistaFactory` com prazo de empréstimo de 3 dias.
2. O empréstimo e a devolução da revista disparando notificações para os observadores cadastrados (incluindo e-mail, SMS e WhatsApp).
3. A manutenção do comportamento original para `LivroFisico` (14 dias) e `Ebook` (7 dias), sem alteração nas classes existentes de fábrica e notificação.

### Contribuições

| Integrante | Contribuição |
| --- | --- |
| Bernardo Marchioro | Criação da classe `Revista` (`modelo`) e documentação do trecho "Factory Method estendido" no README |
| Arthur Locks | Criação da classe `RevistaFactory` (`factory`) e documentação do trecho "Como executar e testar" no README |
| Mateus Inácio | Criação da classe `NotificadorWhatsApp` (`observer`) e documentação do trecho "Observer estendido" no README |
| Luiz Coral | Integração no `Main.java`: cadastro da revista pela `RevistaFactory`, empréstimo com e-mail e WhatsApp como observers e devolução; tabela de contribuições da Parte 2 no README |

