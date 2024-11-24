# BlockBuster

**BlockBuster** é um jogo inspirado no clássico **BreakOut**. A dinâmica principal do jogo gira em torno de três objetos essenciais:

- **Plataforma**: move-se horizontalmente e é controlada pelo jogador.
- **Blocos**: são destruídos ao serem atingidos.
- **Bola**: move-se constantemente numa trajetória linear.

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

Além disso, a velocidade da bola aumenta gradualmente, ao longo do jogo, tornando-o mais desafiante.

---
## UML

<img src="src/main/resources/BlockBuster.drawio2.png" alt="drawing" style="background-color:white;"/>

## Padrões de Desenho Implementados

O projeto utiliza vários padrões de desenho para melhorar a organização, o funcionamento e uma melhor flexibilidade do nosso software:

**MVC (Model-View-Controller)**

A arquitetura MVC facilita a estruturação do nosso software. Esta resulta na separação do nosso código em três componentes essenciais:

- **Model**: é responsável pela lógica do jogo, isto é, pela implementação das classes e métodos que influenciam o comportamento e estado dos elementos do jogo.


- **View**: é responsável pela apresentação dos elementos visuais do jogo. Utilizando a biblioteca Lanterna, atualizamos os elementos visuais
consoante as alterações no comportamento dos objetos resultante das mecânicas implementadas pelo **Model** e **Controller**.


- **Controller**: é responsável por receber o input do utilizador e implementa as ações dos jogadores em mecânicas que alteram o estado dos objetos presentes no
Model, e, consequentemente alteram o View.

Este modo de organização permite-nos ter uma maior flexibilidade, maior controlo e maior clareza do nosso código.

**Design Patterns**
- **Game Loop**: Controla o fluxo principal do jogo. 
Durante cada ciclo, este padrão processa as entradas do usuário, 
atualiza o estado do jogo e os elementos visuais, além de modificar o comportamento dos objetos no Model. 
Isso garante uma execução contínua e sincronizada das ações do jogo.


- **Singleton**: garante que o jogo `BlockBuster` apenas seja criado uma vez. 
Este design garante que não haja a possibilidade de ser criado múltiplas instâncias de `BlockBuster` 
ao longo da estruturação do código.


- **State Pattern**: Este design permite que um objeto altere o seu comportamento quando o seu estado interno muda. 
No nosso código este padrão facilita a criação de estados como `ArenaState`. 
Deste modo não há necessidade de modificar o código principal.
Com a presença de estados ocorre uma transição suave entre diferentes estados, 
e permite que nós possamos alterar de uma forma mais flexivel o comportamento dos objetos.



- **Factory Method Pattern**: Este design permite definir uma interface de criação de objetos e deixa que as subclasses definam qual classe específica chamar.
No contexto do jogo, a classe `ArenaState` utiliza o Factory Method para decidir qual implementação 
específica de Arena será criada, promovendo flexibilidade na construção de diferentes tipos de arenas.


---
