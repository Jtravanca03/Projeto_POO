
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

## Créditos e recursos gráficos

### Imagens e ilustrações

- Fundo do menu principal: [A fantasy Castle](https://www.deviantart.com/pikswell/art/A-fantasy-Castle-949820428), de Pikswell (2023), sob a licença [CC BY-NC-ND 3.0](https://creativecommons.org/licenses/by-nc-nd/3.0/).
- Ilustrações das personagens, cartas, arena e outros elementos gráficos: gerados com recurso ao ChatGPT (OpenAI).

### Design

- Interface gráfica desenvolvida pelo grupo através do Figma.

### Tipografia

- [Irish Grover](https://fonts.google.com/specimen/Irish+Grover)
- [Inika](https://fonts.google.com/specimen/Inika)

O projeto foi desenvolvido para fins académicos e não comerciais.
