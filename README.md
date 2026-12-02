# Questão 2 — Backup e Restauração (Padrão Command)

Lista 2 de Padrões de Projeto.

## Enunciado

Algumas aplicações exigem que registremos todas as ações que foram executadas, e sejamos
capazes de nos recuperar após uma falha, invocando novamente essas ações. O padrão Command
pode suportar essas funcionalidades com a adição de dois métodos: `store()` e `load()`.
À medida que executamos comandos, armazenamos um histórico deles no disco (através do método
`store()`, em algum arquivo, por exemplo). Quando ocorre uma falha, recarregamos os objetos
de comando (através do método `load()`) e invocamos os métodos `execute()` de cada comando
na ordem em que foram armazenados.

Considerando o exemplo do controle remoto universal visto em aula, imagine que você
automatizou todos os dispositivos eletrônicos de sua residência. Após uma pane elétrica,
você gostaria que os seus dispositivos reiniciassem exatamente da forma que foram
configurados antes da pane elétrica.

- Simular essa solução de recuperação usando o padrão Command com as novas funcionalidades
  de `store()` e `load()`.
- Implementar os dispositivos e seus comandos (similar ao que foi feito em sala de aula)
  para todos os dispositivos do diagrama de classes abaixo.
- Os artefatos (código e simulação) devem ser tão simples quanto possível, servindo apenas
  para ilustrar a situação descrita com o emprego do padrão de projeto solicitado.

![Diagrama de classes dos dispositivos](docs/diagrama-classes.png)

| Dispositivo | Métodos |
|---|---|
| Light | `on()`, `off()` |
| CeilingFan | `high()`, `medium()`, `low()`, `off()`, `getSpeed()` |
| GarageDoor | `up()`, `down()`, `stop()` |
| Hottub | `circulate()`, `jetsOn()`, `jetsOff()`, `setTemperature()` |
| SecurityControl | `arm()`, `disarm()` |
| Sound | `on()`, `off()`, `setCd()`, `setDvd()`, `setRadio()`, `setVolume()` |
| TV | `on()`, `off()`, `setInputChannel()`, `setVolume()` |

## Uso de IA

O prompt usado e o passo a passo gerado pela IA estão em [`PROMPTS.md`](PROMPTS.md). Cada
etapa do passo a passo corresponde a um commit: leia o histórico (`git log --reverse`) para
acompanhar a evolução da solução.

## Onde está o padrão Command

| Participante | No código |
|---|---|
| Command | [`Command`](src/Command.java): `execute()`, `store()` e `load()` |
| ConcreteCommand | records em `LightCommands`, `CeilingFanCommands`, `GarageDoorCommands`, `HottubCommands`, `SecurityControlCommands`, `SoundCommands`, `TVCommands` |
| Receiver | `Light`, `CeilingFan`, `GarageDoor`, `Hottub`, `SecurityControl`, `Sound`, `TV` |
| Invoker | [`RemoteControl`](src/RemoteControl.java): `executar()` grava o histórico, `recuperar()` reexecuta |
| Client | [`Main`](src/Main.java): cria dispositivos e comandos e entrega ao controle |

## Como o padrão resolve o problema

Cada ação na casa é um **objeto** (`Command`), não uma chamada de método solta. Por ser
objeto, a ação pode ser guardada: o controle grava cada comando executado no disco com
`store()`. Depois da pane, `load()` traz os mesmos objetos de volta e o controle chama
`execute()` de cada um na ordem original, levando todos os dispositivos ao estado de antes.
O controle não conhece nenhum dispositivo: um dispositivo novo só precisa de seus comandos.
