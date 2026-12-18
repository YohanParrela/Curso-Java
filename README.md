# Curso de Java

Meus exercícios de Java do curso do Nélio Alves (Udemy). O foco atual é Programação Orientada a Objetos.

## O que tem aqui

- `src/secaoNN/aulaNN/`: o código de cada aula. `application/Program.java` tem o `main` e `entities/` tem as classes.
- Exercícios de fixação ficam dentro da pasta da aula correspondente.
- `ESTUDOS/`: meu registro de estudo. Progresso por aula, dúvidas que tive, revisões programadas e histórico das sessões.

## Onde estou

Seção 8: classes, atributos, métodos, `this`, `toString` e membros estáticos.

O andamento detalhado está em [ESTUDOS/PROGRESSO.md](ESTUDOS/PROGRESSO.md).

## Como estudo

Assisto à aula e reproduzo o código à mão. Depois resolvo exercícios sem olhar a solução. Uso a IA como tutora: ela faz perguntas e aponta erros em vez de entregar a resposta. O nível de autonomia de cada exercício fica registrado em `ESTUDOS/`.

## Como rodar

Projeto do IntelliJ IDEA, sem Maven ou Gradle. Usa o JDK 25.

Abra a pasta no IntelliJ e rode o `Program.java` da aula. Pelo terminal, a partir da raiz:

```powershell
javac -encoding UTF-8 -d out src/secao08/aula73/application/Program.java src/secao08/aula73/entities/*.java
java -cp out secao08.aula73.application.Program
```
