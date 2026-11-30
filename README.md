# Gerenciador de Tarefas em Java

Projeto de estudo desenvolvido com **Java 21**. É uma aplicação simples de terminal para praticar lógica de programação e conceitos básicos de orientação a objetos.

## Funcionalidades

- Adicionar tarefas
- Listar tarefas cadastradas
- Marcar tarefas como concluídas
- Remover tarefas pelo ID

## Tecnologias

- Java 21
- Maven
- Git e GitHub

## Como executar

É necessário ter o JDK 21 e o Maven instalados.

1. Clone este repositório:
   ```bash
   git clone https://github.com/SEU-USUARIO/gerenciador-de-tarefas-java.git
   ```
2. Entre na pasta do projeto:
   ```bash
   cd gerenciador-de-tarefas-java
   ```
3. Compile e execute:
   ```bash
   mvn compile
   java -cp target/classes br.com.thayron.gerenciadordetarefas.Main
   ```

Também é possível importar o projeto como **Existing Maven Project** no Eclipse IDE e executar a classe `Main`.

## Conceitos praticados

- Classes e objetos
- Atributos, métodos e encapsulamento
- Construtores
- Listas com `ArrayList`
- Estruturas condicionais (`if`, `switch`)
- Laços de repetição (`for`, `do-while`)
- Entrada de dados com `Scanner`
- Sobrescrita do método `toString`

## Próximas melhorias

- Salvar tarefas em arquivo para manter os dados após fechar o programa
- Adicionar data de vencimento
- Permitir editar a descrição de uma tarefa
- Criar testes automatizados com JUnit

---

Projeto criado para fins educacionais.
