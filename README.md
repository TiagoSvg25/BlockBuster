# BlockBuster

**BlockBuster** é um jogo inspirado no clássico **BreakOut**.


O objetivo do jogo consiste em destruir todos os blocos com uma bola. Quando começa o jogo, o jogador possui 2 vidas. Para alterar a direção da bola e fazê-la atingir os blocos, existe uma plataforma que pode ser movida através das setas do computador. Entre os blocos existem blocos especiais que possuem características que tornam o jogo mais interessante. Perde-se o jogo quando a bola colide com o limite inferior da Arena e se esgotam as vidas.

---

### Jogo
Ao iniciar o jogo, uma grelha aleatória de blocos é gerada no topo do ecrã, uma plataforma na zona inferior e uma bola na zona central.

<img src="src/main/resources/docs/Imagens/visaogeral.png" alt="drawing" width="300"/>

---

## Funcionalidades

- ### Menus conectados
O jogo possui vários menus, nos quais o utilizador pode navegar, desde ler as instruções até iniciar o jogo. Para além disso, o utilizador consegue pausar o jogo, abrindo um menu pausa que o permite reiniciar, continuar e até sair para o menu inicial.
#### Menu Inicial

<img src="src/main/resources/docs/Imagens/menuinicial.png" alt="drawing" width="300"/>

#### Menu de Instruções

<img src="src/main/resources/docs/Imagens/menuinstrucoes.png" alt="drawing" width="300"/>

#### Menu Pausa

<img src="src/main/resources/docs/Imagens/menupausa.png" alt="drawing" width="300"/>

#### Menu Perdeste

<img src="src/main/resources/docs/Imagens/menuperdeste.png" alt="drawing" width="300"/>

#### Menu Ganhaste

<img src="src/main/resources/docs/Imagens/menuganhaste.png" alt="drawing" width="300"/>

- ### Inputs de Teclado

O único método de interação entre o utilizador e o jogo é o teclado. As setas do teclado são usadas para mover a plataforma e navegar nos menus, o **enter** é usado para selecionar a opção pretendida no menu e o **esc** abre o menu pausa durante o jogo.

- ### Movimento e colisão da bola
 
A bola movimenta-se sem qualquer input.


Esta possui movimento linear e altera a sua direção com base em colisões:

**Limites laterais e superior**: a trajetória é refletida perpendicularmente.

**Blocos**: o bloco é destruído e a sua trajetória também é refletida.

**Plataforma**: o ângulo resultante depende da zona de impacto.


<img src="src/main/resources/docs/Gifs/gameplay.gif" alt="drawing" width="300"/>


- ### Características dos Blocos

A colisão da bola com os diferentes tipos de blocos causa diferentes comportamentos.

**Bloco Resistente**: requer duas colisões para ser destruído.

<img src="src/main/resources/docs/Gifs/hardblock.gif" alt="drawing" width="300"/>


**Bloco Explosivo**: elimina todos os blocos adjacentes ao ser atingido.

<img src="src/main/resources/docs/Gifs/explosiveblock.gif" alt="drawing" width="300"/>


**Bloco Vertical**: elimina todos os blocos na mesma coluna.

<img src="src/main/resources/docs/Gifs/verticalblock.gif" alt="drawing" width="300"/>


**Bloco Power**: permite que a bola atravesse e destrua vários blocos consecutivamente por um curto período.

<img src="src/main/resources/docs/Gifs/powerblock.gif" alt="drawing" width="300"/>


**Bloco Vida**: concede uma vida extra ao jogador.

<img src="src/main/resources/docs/Gifs/lifeblock.gif" alt="drawing" width="300"/>



---
## UML

<img src="src/main/resources/docs/Imagens/BlockBuster.drawio.final.png" alt="drawing" style="background-color:white;"/>

---

## Padrões de Desenho Implementados

O projeto utiliza vários padrões de desenho para melhorar a organização, o funcionamento e uma melhor flexibilidade do nosso software:

**MVC (Model-View-Control)**

- **Contexto de utilização**: Para o desenvolvimento do jogo foi necessário, por uma questão de organização, estruturar as nossas classes e as interações entre elas.


- **Padrão de desenho**: O modelo de arquitetura MVC, Model-View-Control, facilita a estruturação do nosso software. Esta resulta na separação do nosso código em três componentes essenciais:
Model (é responsável pela informação do jogo), View (é responsável pela apresentação dos elementos visuais do jogo) e Control (é responsável por receber o input do utilizador e implementa as ações dos jogadores em mecânicas que alteram o estado dos objetos presentes no
Model, e, consequentemente alteram o View).


- **Implementação**: Todos os elementos principais do nosso jogo foram separados nestas três componentes essenciais. 


-  **Consequência**: Este modo de organização permite-nos ter uma maior flexibilidade, maior controlo e maior clareza do nosso código. Respeita o Princípio da Responsabilidade Única.

### Design Patterns

**Game Loop**

- **Contexto de utilização**: É fundamental que o nosso código seja capaz de processar diversos eventos em cada passo do jogo num determinado tempo de processamento.


- **Padrão de desenho**: Este padrão consiste num loop que corre continuamente até ser interrompido. Este loop atualiza o estado do programa em execução.


- **Implementação**: Na classe "Game" implementamos um método "run" que corre continuamente com um ritmo preestabelecido. Este método a cada iteração processa as entradas do usuário,
  atualiza o estado do jogo e os elementos visuais, além de modificar o comportamento dos objetos no Model.

  
-  **Consequência**: Garante uma execução contínua e sincronizada das ações do jogo, permitindo assim ter um controlo maior na atualização dos estados dos objetos, através de um tempo definido.



**Singleton**

- **Contexto de utilização**: Ao iniciar o jogo não queremos que seja possível criar mais que uma instância da classe "Game".


- **Padrão de desenho**: Este padrão de desenho garante que existe apenas uma instância da classe em questão.


- **Implementação**: Tornamos o construtor da classe "Game" privado e através do método "getInstance" garantimos que obtemos sempre a mesma instância.


-  **Consequência**: Ao não ser possível criar uma nova instância desta classe em mais nenhuma parte do jogo, asseguramos a consistência dos dados.



**State Pattern**:

- **Contexto de utilização**: É fundamental que o joagador consiga alternar entre os diversos menus e o jogo em si. 


- **Padrão de desenho**: Este padrão permite que um objeto altere o seu comportamento quando o seu estado interno muda.


- **Implementação**: Criamos uma classe distinta para cada estado. Cada menu tem o seu estado, assim como a arena.


-  **Consequência**: Criamos uma separação clara entre os menus e o jogo.



**Factory Method Pattern**


- **Contexto de utilização**: No nosso jogo, possuímos diversos estados que possuem formas de criação específicas, pelo que necessitamos de criar uma abstração para esse fim.


- **Padrão de desenho**: Este padrão fornece uma metodologia para criar objetos numa superclasse, permitindo que as subclasses alterem o tipo de objetos que serão criados.


- **Implementação**: Criamos a superclasse "State\<T>", com os métodos "getController" e "getViewer" que ao serem chamados pelas subclasses criam um controller e um viewer do tipo a que devem estar associados.


-  **Consequência**: Respeita o Princípio da Responsabilidade Única e Open/Closed. Facilita a crição correta dos viewer e controllers.



**Command Pattern**


- **Contexto de utilização**: É necessário que todos os blocos possam ser destruídos de maneira eficiente, sem a necessecidade de saber qual o tipo de bloco em questão para executar a ação correta no jogo. É também fundamental que todos os blocos possam interagir uns com os outros (por exemplo, ao atingir um bloco explosivo que se encontra diretamente adjacente a um bloco de vida, queremos que o bloco de vida seja destruído e forneça mais uma vida ao jogador).


- **Padrão de desenho**: Este padrão transforma uma ação num objeto independente, que contém todas as informações sobre a ação em si.


- **Implementação**: Associamos a cada tipo de bloco uma instância da classe "BlockCollision" (do tipo correspondente), na qual é implementado o método que permite destruir o bloco atingido da maneira desejada.


-  **Consequência**: Respeita o Princípio da Responsabilidade Única e Open/Closed. Permite que todos os blocos interajam entre si e com a arena de uma maneira simples.


---

## Testing

No nosso jogo nem todas as classes necessitam de ser testadas, o que torna a cobertura total inexequível ou até desnecessária em determinadas situações. 

Da mesma forma, nos testes de mutação, nem todas as mutações no código são úteis para melhorar de forma relevante a sua robustez.

### Relatório de coverage

<img src="src/main/resources/docs/Imagens/coverage.png" alt="drawing" style="background-color:white;"/>

### Relatório de Pitest

<img src="src/main/resources/docs/Imagens/pitestcoverage.png" alt="drawing" style="background-color:white;"/>


---

## Code smells

- **Classes e métodos extensos**: Nas classes "BallController" e "GamePlayController", por serem responsáveis pelas mecânicas principais do nosso jogo tornaram-se mais extensas e talvez um pouco mais confusas.
- **Atributos longos**: Em alguns casos foi omitido o uso de variáveis, o que causou uma menor legibilidade no nosso código (por exemplo, na classe "ArenaBuilder", "arena.setPlatform(new Platform(getArena().getPosition().getX()+getArena().getWidth()/2-platSize/2, getArena().getPosition().getY()+ getArena().getHeight()-5, platSize))").
- **Dados duplicados**: Na construção da classe "Arena" são inicializados dois arrays ("blockCollisions" e "blocks"), com informação duplicada de cada bloco, 
visto que cada "BlockCollision" já contém uma instância de um objeto "Block". Esta foi a forma mais simples que encontramos para impedir 
que ao destruir um bloco especial (vertical ou explosivo), 
não ocorresse uma "NullPointerException", uma vez que, ao ser eliminado, a informação de que seria necessário eliminar outros blocos também era perdida.

---

## Autoavaliação

O trabalho foi dividido igualmente entre os vários elementos do grupo. Com este trabalho usamos boas práticas de design de software e desenvolvemos a capacidade de organanizar o nosso código e torná-lo mais flexível e coerente. Também nos permitiu entender melhor o funcionamento e manuseamento do Git. 

- up202305685, Nádia Silva: 33.3%
- up202306131, Tiago Valente: 33.3%
- up202307815, Tiago Arteiro: 33.3%
