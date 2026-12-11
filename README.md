# Simulador de Navegação de Robô (BFS)

Aplicação desktop em **Java Swing** que simula a navegação de um robô em um cenário de fábrica representado por uma grade **6×6** com obstáculos. O ambiente é modelado como um grafo e utiliza **Busca em Largura (BFS)** para encontrar o menor caminho até um destino, exibindo lado a lado o mapa do cenário e a visualização animada do grafo.

## Funcionalidades

- **Posicionamento por coordenadas:** insira o robô e obstáculos informando linha (`X`) e coluna (`Y`), de `1` a `6`.
- **Movimentação manual:** controle o robô passo a passo (cima, baixo, esquerda e direita) com verificação de obstáculos.
- **Navegação automática (BFS):** informe uma coordenada de destino para calcular o menor caminho evitando obstáculos.
- **Visualização animada do grafo:** acompanha em tempo real os vértices visitados durante a busca em largura e, em seguida, anima o deslocamento do robô até o alvo.
  - **Laranja:** posição atual do robô
  - **Verde:** destino selecionado
  - **Cinza escuro:** vértices visitados durante a BFS
  - **Azul:** demais vértices do grafo (arestas removidas ao redor de obstáculos)

## Tecnologias

- Java 11
- Java Swing / AWT
- Apache Maven

## Estrutura do Projeto

```text
├── pom.xml
└── src/main/
    ├── java/com/mycompany/fabrica/
    │   ├── Fabrica.java       # Ponto de entrada da aplicação
    │   ├── MainFrame.java     # Interface gráfica (Swing) e animações
    │   ├── MainFrame.form     # Layout do formulário (NetBeans GUI Builder)
    │   ├── Sala.java          # Representação da matriz 6×6 do cenário
    │   ├── Robo.java          # Estado e movimentação do robô
    │   ├── Obstaculos.java    # Posicionamento de obstáculos
    │   ├── Navegacao.java     # Construção do grafo e algoritmo BFS
    │   └── PintarGrafo.java   # Renderização visual do grafo
    └── resources/images/      # Ícones do robô e obstáculos
```

## Como Executar

### Pré-requisitos

- **JDK 11** ou superior
- **Apache Maven** (ou uma IDE com suporte a Maven, como IntelliJ IDEA ou NetBeans)

### Pelo terminal

```bash
mvn compile exec:java
```

Ou compilando e executando diretamente com `java`:

```bash
mvn compile
java -cp target/classes com.mycompany.fabrica.Fabrica
```

### Pela IDE

1. Abra ou importe a pasta do projeto como um **projeto Maven** (`pom.xml`).
2. Execute a classe principal `com.mycompany.fabrica.Fabrica`.
