# BlockBuster

**BlockBuster** é um jogo inspirado no clássico **BreakOut**. A dinâmica principal do jogo gira em torno de três objetos essenciais:

- **Plataforma**: move-se horizontalmente e é controlada pelo jogador.
- **Blocos**: são destruídos ao serem atingidos.
- **Bola**: move-se constantemente em uma trajetória linear.

O objetivo principal é destruir todos os blocos, movimentando a plataforma de maneira que a bola não atinja a parte inferior do ecrã. O jogo termina quando todos os blocos são eliminados ou todas as bolas são perdidas.

---

## Funcionalidades

### Menu Inicial
O jogo começa com um menu inicial que oferece as seguintes opções:
- **Jogar**: abre-se a área de jogo.
- **Instruções**: exibe as regras e dinâmicas do jogo.
- **Sair**: encerra o jogo.

<img src="src/main/resources/MENU%20INICIAL.png" alt="drawing" width="300"/>

### Jogo
- Ao iniciar o jogo, uma grelha aleatória de blocos é gerada no topo do ecrã, enquanto a plataforma e a bola aparecem na zona inferior.
- Ao pressionar **Esc** abre um menu de pausa com opções para **retomar**, **reiniciar**, ou **sair**.

### Dinâmicas do Jogo
- A bola possui movimento linear e altera a sua direção com base em colisões:
  - **Limites laterais e superior**: a trajetória é refletida perpendicularmente.
  - **Blocos**: o bloco é destruído e a sua trajetória também é refletida.
  - **Plataforma**: o ângulo resultante depende da zona de impacto.
    <img src="src/main/resources/ball%20direction.png" alt="drawing" width="300" style="background-color:white;"/>



## Blocos Especiais

- **Bloco Resistente**: requer duas colisões para ser destruído.

  <img src="src/main/resources/hard%20block.png" alt="drawing" width="300" style="background-color:white;"/>
- **Bloco Explosivo**: elimina todos os blocos adjacentes ao ser atingido.

  <img src="src/main/resources/explosive%20block.png" alt="drawing" width="300" style="background-color:white;"/>
- **Bloco Horizontal**: elimina todos os blocos na mesma linha.

  <img src="src/main/resources/horizontal%20block.png" alt="drawing" width="300" style="background-color:white;"/>
- **Bloco Fogo**: permite que a bola atravesse e destrua vários blocos consecutivamente por um curto período.
  <img src="src/main/resources/fire%20block.png" alt="drawing" width="300" style="background-color:white;"/>

- **Bloco Vida**: concede uma bola extra ao jogador.

  <img src="src/main/resources/life%20block.png" alt="drawing" width="300" style="background-color:white;"/>

Além disso, a velocidade da bola aumenta gradualmente, tornando o jogo mais desafiante.

---
## UML

<img src="src/main/resources/BlockBuster.drawio2.png" alt="drawing" style="background-color:white;"/>

## Padrões de Design Implementados

O projeto utiliza vários padrões de design para garantir organização e escalabilidade:

- **MVC (Model-View-Controller)**: separa a lógica do jogo em componentes distintos.
- **Game Loop**: controla o fluxo principal do jogo.
- **Singleton**: garante que a classe principal `BlockBuster` tenha apenas uma instância.
- **State Pattern**: altera o comportamento de objetos conforme mudanças no estado interno.
- **Factory Method Pattern**: 

---
