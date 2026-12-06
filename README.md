
# Kingdom Duel

Jogo de cartas e dados desenvolvido no âmbito da unidade
curricular de Programação Orientada a Objetos (2026/2027)
do Instituto Politécnico de Setúbal.

## Tecnologias

- Java 17
- JavaFX 17
- Maven

## Requisitos

- JDK 17
- Apache Maven

## Execução

Na pasta do projeto, execute:

```sh
mvn clean javafx:run
```

O jogo guarda o recorde em `scores.txt` na pasta de execução. O ficheiro é
criado no fim da primeira partida. Execute o jogo na mesma pasta para
consultar o recorde nas partidas seguintes.

## Testes do modelo

Execute `mvn test` e, em seguida, a classe de testes de consola:

- Windows: `java -cp "target/classes;target/test-classes" pt.ips.model.TestModel`
- Linux ou macOS: `java -cp "target/classes:target/test-classes" pt.ips.model.TestModel`

## Autores

- Abd Alrahim Abdi
- João Travanca
- Tiago Andrade

## Docente

Leandro Francisco
