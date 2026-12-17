# Feedback — Computador de bordo

Avaliado em 2026-12-17 · Aulas 74, 75 e 76

## Resultado da avaliação

**Concluído.** Todos os requisitos foram cumpridos. Seis casos testados e aprovados, incluindo os dois exemplos do enunciado e a viagem igual à autonomia (termina com 0.00 L).

## Pontos positivos

- A classe `Carro`, com `autonomia()`, `abastecer()` e `toString`, foi feita sem ajuda.
- A autonomia é calculada, não guardada em atributo.
- Todos os cálculos ficam na classe. O `Program` só lê e mostra.
- `this` foi usado corretamente para diferenciar o atributo do parâmetro.

## Erros identificados

Todos corrigidos por você durante o exercício.

- **Impediam o funcionamento:** `viagem` não tirava combustível do tanque; depois, a conta dos litros gastos estava errada.
- **Conceitual:** comparar dois `Double` com `==`. A comparação é entre objetos, não entre valores, e por isso a viagem igual à autonomia parou de acontecer em uma das versões.

## Melhorias recomendadas

- Em `viagem`, a segunda condição é sempre verdadeira quando o programa chega nela, e o `return ""` nunca é executado. Dá para simplificar.

## Boas práticas opcionais

- Remover as linhas em branco repetidas no `Program`.
- Mostrar um texto antes dos dados, como "Dados atualizados:".

## Conceitos demonstrados

- Classe com atributos e criação de objeto.
- Método com retorno e método `void` que altera o objeto, com explicação correta da diferença.
- Valor calculado a partir do estado do objeto.
- `this` e `toString`.

## Dificuldades encontradas

- Transformar o enunciado em conta (litros gastos na viagem). Resolver antes com números reais foi o que funcionou.
- Comparação entre `Double`.

## Nível de autonomia

- Estrutura da classe: **independente**.
- Cálculo do combustível gasto: **alta assistência**.
- Correção da comparação: **pouca assistência**.
