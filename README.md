[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/rUa5vdmg)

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

### Jogo
- Ao iniciar o jogo, uma grelha aleatória de blocos é gerada no topo do ecrã, enquanto a plataforma e a bola aparecem na zona inferior.
- Ao pressionar **Esc** abre um menu de pausa com opções para **retomar**, **reiniciar**, ou **sair**.

### Dinâmicas do Jogo
- A bola possui movimento linear e altera a sua direção com base em colisões:
  - **Limites laterais e superior**: a trajetória é refletida perpendicularmente.
  - **Blocos**: o bloco é destruído e a sua trajetória também é refletida.
  - **Plataforma**: o ângulo resultante depende da zona de impacto.

---

## Blocos Especiais

- **Bloco Resistente**: requer duas colisões para ser destruído.
- **Bloco Explosivo**: elimina todos os blocos adjacentes ao ser atingido.
- **Bloco Horizontal**: elimina todos os blocos na mesma linha.
- **Bloco Fogo**: permite que a bola atravesse e destrua vários blocos consecutivamente por um curto período.
- **Bloco Vida**: concede uma bola extra ao jogador.

Além disso, a velocidade da bola aumenta gradualmente, tornando o jogo mais desafiante.

---

## Padrões de Design Implementados

O projeto utiliza vários padrões de design para melhorar a organização, o funcionamento e uma melhor flexibilidade do nosso software:

**MVC (Model-View-Controller)**
Arquitetura que facilita na estruturação do nosso software. Esta resulta na separação do nosso código em três componentes essenciais:

- Model: contêm as definições e implementações das classes que definem o nosso jogo, como a classe "Arena", "Bola" ou "Plataforma".
- View: contêm o software que permite a visualização dos componentes do nosso jogo.
- Controller: contêm as mecânicas dos componentes do jogo

**Design Patterns**
- **Game Loop**: controla o fluxo principal do jogo.
- **Singleton**: garante que a classe principal `BlockBuster` tenha apenas uma instância.
- **State Pattern**: altera o comportamento de objetos conforme mudanças no estado interno.
- **Factory Method Pattern**: 

---
