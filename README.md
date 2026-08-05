# space-invaders-java

## Space Invaders (Java)

Jogo inspirado em Space Invaders, desenvolvido em Java puro, rodando via terminal (modo texto). O jogador controla uma nave que se move entre linhas para atacar invasores organizados em um campo de batalha, com rodadas sucessivas e detecção de derrota.

## Como jogar

O jogo é executado via console. A cada rodada, o menu apresenta as seguintes ações:

```
1) Subir linha
2) Descer linha
3) Atacar linha atual
4) Usar módulo especial (ordenar)
5) Próxima rodada
6) Mostrar estatísticas
0) Sair
```

O objetivo é eliminar os invasores antes que eles avancem até a posição da nave.

## Estrutura do projeto

| Classe | Responsabilidade |
|---|---|
| `Main` | Ponto de entrada da aplicação |
| `Jogo` | Controla o loop principal, menu e processamento das ações do jogador |
| `CampoBatalha` | Gera e gerencia os invasores, movimentação e detecção de derrota |
| `Nave` | Controla a posição e os ataques da nave do jogador |
| `Ordenadores` | Lógica de ordenação/organização utilizada no módulo especial |
| `Estatisticas` | Estatísticas da partida |

## Como executar

Com o JDK instalado, a partir da pasta do projeto:

```bash
javac *.java
java Main
```

## Tecnologias

- Java

## Autores

Brunno Alves de Campos, Cauã Oliveira Prado, Daniel Augusto
