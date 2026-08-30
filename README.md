# Biblioteca de Jogos

Sistema em Java para gerenciamento de uma locadora de jogos ("PlayGames"), desenvolvido em equipe como projeto da disciplina de Laboratório de Programação 2. Permite cadastrar clientes, registrar jogos de diferentes tipos e simular o fluxo de aluguel e devolução.

## 📋 Sobre o projeto

O projeto explora conceitos de Programação Orientada a Objetos, especialmente **herança e polimorfismo**: a classe base `Jogo` é especializada em três tipos concretos (`Videogame`, `Tabuleiro` e `Cartas`), cada um com atributos próprios, mantendo em comum as operações de aluguel, devolução e exibição de informações.

Um diagrama de classes UML está incluído no repositório, ilustrando o relacionamento entre as entidades do sistema.

## ✨ Funcionalidades

- Cadastro de clientes (nome, ID, e-mail, telefone).
- Cadastro de jogos de três tipos: **Videogame** (data de lançamento, classificação indicativa, plataforma), **Tabuleiro** (dimensões) e **Cartas** (número de cartas).
- Listagem de jogos disponíveis na biblioteca.
- Aluguel e devolução de jogos por cliente, com atualização automática de disponibilidade.
- Busca de jogos por título.
- Remoção de jogos do acervo.

## 🛠️ Tecnologias utilizadas

- **Java** (com suporte a módulos — `module-info.java`)
- Programação Orientada a Objetos (herança, polimorfismo, encapsulamento)
- Coleções (`ArrayList`)

## 📁 Estrutura do projeto

```
biblioteca-jogos/
├── src/
│   └── labp2/
│       ├── Jogo.java              # Classe base
│       ├── Videogame.java         # Especialização de Jogo
│       ├── Tabuleiro.java         # Especialização de Jogo
│       ├── Cartas.java            # Especialização de Jogo
│       ├── Cliente.java           # Cadastro e aluguéis do cliente
│       ├── Aluguel.java           # Registro de aluguel
│       ├── BibliotecaDeJogos.java # Gerenciamento do acervo e clientes
│       └── Main.java              # Simulação do fluxo completo
├── bin/                            # Arquivos compilados
└── Diagrama de Classes - Biblioteca de Jogos.jpg
```

## ▶️ Como executar

### Pré-requisitos
- JDK instalado

### Passos

1. Clone o repositório:
   ```bash
   git clone https://github.com/rui-fernando/biblioteca-jogos.git
   cd biblioteca-jogos
   ```
2. Compile e execute:
   ```bash
   javac -d bin src/labp2/*.java
   java -cp bin labp2.Main
   ```
3. A classe `Main` executa uma simulação completa: cadastro de clientes e jogos, aluguéis, devoluções, buscas e remoção.

## 👥 Autoria

Projeto desenvolvido em equipe por [Rui Fernando](https://github.com/rui-fernando) e colegas, como parte da disciplina de Laboratório de Programação 2 na Universidade Estadual da Paraíba (UEPB).
