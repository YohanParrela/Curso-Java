# Dificuldades

## Pontos a investigar

- **Aula 73**: com a mesma entrada (`3 4 5` e `7.5 4.5 4.02`), a aula 72 mostra as áreas 6.0000 e 7.5638, e a aula 73 mostra 12.7279 e 1.0308. Encontrar a causa é tarefa do aluno. (Observado em 2026-12-16)
- **Aulas 74 a 76**: o nome de um dos métodos de `Product` foge da convenção do Java. Encontrar qual é tarefa do aluno. (Observado em 2026-12-16)

## Dificuldades conceituais

- **Valor calculado e estado do objeto** (aulas 74 a 76): dúvida sobre como fazer a autonomia mudar no `toString`, sem perceber que ela depende do combustível. Corrigido pelo aluno após uma pergunta direcionadora. (2026-12-16) Explicou corretamente por que `abastecer` é `void` e `viagem` retorna valor. (2026-12-17)

## Erros recorrentes

Nenhum registrado.

## Problemas de raciocínio

- **Traduzir o problema em conta** (aulas 74 a 76): calculou os litros gastos como `km / autonomia()`, que dá uma fração do tanque, e depois como `consumo / autonomia()`. Chegou a `km / consumo` com a conta resolvida em números. Reavaliar em outro contexto. (2026-12-16)

## Assuntos que precisam de reforço

- Comparação de `Double` com `==`: usada em `Carro.viagem()`. Era inofensiva enquanto havia um `else` com o mesmo código; ao juntar as condições com `||`, a viagem igual à autonomia parou de acontecer. Conceito explicado e erro corrigido pelo aluno em 2026-12-17. Falta verificar em outro contexto.

## Estratégias que funcionaram

- Resolver a conta com números reais antes de escrever o código. Funcionou melhor que a dica sobre unidades. (2026-12-16)

## Dificuldades superadas

Nenhuma registrada.
