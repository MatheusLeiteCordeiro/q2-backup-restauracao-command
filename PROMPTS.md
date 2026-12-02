# Registro de uso de IA

Ferramenta: Claude (Claude Code)

## Prompt — Pedido do passo a passo

> Me dê o passo a passo de como responder.

(seguido do enunciado da questão 2 — Backup e Restauração — e do diagrama de classes dos
dispositivos, ambos no [README](README.md))

## Resposta da IA — Passo a passo

Linguagem: **Java**. Cada etapa vira um commit. Os "pontos de atenção" são lugares onde
soluções geradas por IA costumam errar; se você ajustar algo, registre na seção de ajustes
no fim deste arquivo.

### Etapa 0 — Estrutura inicial

Enunciado e diagrama no README, `.gitignore` (incluindo o arquivo de histórico gerado) e
este registro de prompts.

Commit: `chore: adiciona enunciado, diagrama de classes e passo a passo`

### Etapa 1 — Dispositivos (os *receivers*)

Crie uma classe para cada dispositivo do diagrama: `Light`, `CeilingFan`, `GarageDoor`,
`Hottub`, `SecurityControl`, `Sound` e `TV`, com exatamente os métodos do diagrama. Cada
método só imprime o que aconteceu (ex.: `"Luz: ligada"`) e, quando faz sentido, guarda um
estado simples (velocidade do ventilador, volume, temperatura).

Pontos de atenção:
- Os dispositivos **não sabem nada** de comandos ou de controle remoto. São as classes que
  fazem o trabalho de verdade.
- `getSpeed()` só consulta o estado: não vira comando, porque não muda nada na casa.
- Métodos como `setVolume()`, `setTemperature()` e `setInputChannel()` precisam de um
  parâmetro (`int`), mesmo que o diagrama não mostre.

Commit: `feat: cria os dispositivos da casa (receivers)`

### Etapa 2 — Interface `Command` e os comandos de cada dispositivo

1. Interface `Command` com `void execute()`.
2. Um comando por ação que muda o dispositivo: `LightOnCommand`, `LightOffCommand`,
   `CeilingFanHighCommand`, ..., `TvSetVolumeCommand`. Cada comando guarda a referência ao
   dispositivo (e o parâmetro, se houver) e, no `execute()`, só chama o método dele.
3. Para não ter dezenas de arquivos, agrupe os comandos de cada dispositivo em um arquivo
   (ex.: `LightCommands.On`, `LightCommands.Off` como classes estáticas internas).

Pontos de atenção:
- Comandos com parâmetro (volume 11, temperatura 40 °C) precisam **guardar o valor** no
  próprio objeto. Senão, ao reexecutar depois da pane, o valor se perde.
- Evite implementar os comandos como lambdas: elas atrapalham a persistência na etapa 4 e
  escondem as classes do padrão na arguição.

Commit: `feat: adiciona a interface Command e os comandos de cada dispositivo`

### Etapa 3 — Invoker: controle remoto com histórico

Crie `RemoteControl` com um método `executar(Command c)` que chama `c.execute()` e adiciona o
comando a uma lista `historico`, na ordem de execução.

Pontos de atenção:
- O controle conhece só a interface `Command`, nunca as classes dos dispositivos: é isso que
  desacopla quem pede a ação de quem a executa.
- Registre o comando **depois** do `execute()`, para não gravar no histórico uma ação que
  falhou.

Commit: `feat: cria o controle remoto que executa e registra comandos`

### Etapa 4 — `store()` e `load()`

1. Faça `Command` (e os dispositivos) implementarem `Serializable`.
2. Adicione à interface `Command`:
   - `store(ObjectOutputStream out)`: grava o próprio comando no arquivo;
   - `load(ObjectInputStream in)` (estático): lê um comando do arquivo.
3. No `RemoteControl`: depois de cada `executar`, grave o histórico inteiro em
   `historico.dat` chamando `store()` de cada comando; e um método `recuperar()` que lê o
   arquivo com `load()` e chama `execute()` de cada comando **na ordem gravada**.

Pontos de atenção:
- Grave todos os comandos no **mesmo** `ObjectOutputStream`. Assim, comandos que apontam para
  o mesmo dispositivo continuam apontando para o mesmo objeto depois do `load()`. Com um
  stream por comando, cada comando voltaria com uma cópia diferente da luz, da TV etc.
- Não tente fazer *append* num arquivo de `ObjectOutputStream`: cada stream novo escreve um
  cabeçalho e o arquivo fica corrompido. É mais simples reescrever o histórico inteiro.
- Grave no disco a cada comando (não só no fim): a pane pode acontecer a qualquer momento.

Commit: `feat: adiciona store() e load() para persistir o histórico de comandos`

### Etapa 5 — Simulação da pane elétrica

`Main` com dois modos, executados como **dois processos diferentes** (é o que prova que os
dados vieram do disco e não da memória):
- `java -cp out Main configurar`: apaga o histórico antigo, configura a casa (liga a luz, põe o
  ventilador no médio, liga a TV no canal 3 com volume 15, etc.) e o programa termina — essa é
  a "pane elétrica";
- `java -cp out Main recuperar`: cria um controle novo, carrega `historico.dat` e reexecuta os
  comandos; a saída tem que repetir a configuração feita antes da pane.

Commit: `feat: simula a pane elétrica e a recuperação da casa`

### Etapa 6 — Documentação

README com como compilar e rodar, a saída esperada e onde está cada participante do padrão
(Command, ConcreteCommand, Receiver, Invoker, Client).

Commit: `docs: explica a solução e como executar`

### Perguntas prováveis na arguição

- Quem é Command, ConcreteCommand, Receiver, Invoker e Client no seu código?
- Por que guardar **comandos** e não o estado final dos dispositivos?
- Por que os comandos precisam ser `Serializable`? O que acontece com o dispositivo dentro dele?
- O que acontece se a pane ocorrer no meio da gravação do arquivo?
- Como você adicionaria um dispositivo novo sem mexer no `RemoteControl`?

## Ajustes meus sobre as respostas da IA

<!-- Para cada ajuste seu: o que a IA fez, por que não serviu totalmente,
     o que você mudou e por que sua mudança melhora a solução. -->
