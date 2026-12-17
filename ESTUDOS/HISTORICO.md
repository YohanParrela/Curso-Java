# Histórico de sessões

Sessões mais recentes primeiro. Modelo de registro:

```
## AAAA-MM-DD — Aula ou assunto
- Atividades:
- Perguntas:
- Desempenho prático:
- Nível de ajuda:
- Próximos passos:
```

## 2026-12-17 — Aulas 74 a 76 (em andamento)

- Atividades: correção da sexta e da sétima versões do "Computador de bordo".
- Perguntas: por que `abastecer` é `void` e `viagem` retorna `String`? Resposta correta.
- Desempenho prático: quebra de linha corrigida. Ao remover a repetição, juntou as condições com `||` e acrescentou `return ""`. Dos 6 casos testados, 4 passaram; os 2 com distância igual à autonomia falharam (mensagem vazia e tanque sem alteração).
- Nível de ajuda: explicado que `==` entre dois `Double` compara os objetos, não os valores. Pergunta feita: quando o primeiro `if` é falso, que situações ainda são possíveis?
- Conclusão: na sétima versão o aluno trocou a condição por `>=` e os 6 casos passaram. Restou uma condição desnecessária em `viagem()`, registrada como melhoria. `FEEDBACK.md` criado.
- Próximos passos: revisar "Montar a conta a partir do enunciado" em outro contexto (vence em 2026-12-17). Recuperação ativa e revisão teórica das aulas 74 a 76 ainda não feitas.

## 2026-12-16 — Aulas 74 a 76 (em andamento)

- Atividades: exercício "Computador de bordo" criado a pedido do aluno, em `src/secao08/aula74a75a76/Exercicio_Fixacao`.
- Perguntas: a recuperação ativa e a revisão teórica ainda não foram feitas, pois o aluno pediu direto o exercício.
- Desempenho prático: primeira versão com classe, `autonomia()`, `abastecer()` e `toString` corretos. Segunda versão: `viagem()` passou a alterar o combustível, mas com a conta errada (`km / autonomia()`). Terceira versão: identificou que o dado certo é o consumo, mas o colocou na posição errada (`consumo / autonomia()`). Quinta versão: conta correta, com 6 casos testados e aprovados.
- Nível de ajuda: alta assistência na conta do combustível, nenhuma no restante da classe. Foram 1 pergunta direcionadora (comparar `abastecer` com `viagem` e calcular os litros gastos em um caso concreto) e 3 dicas (conferir as unidades da divisão; analogia das caixas de pizza; montar a divisão a partir de `24 / 8`), além da conta resolvida com números (`250 / 12.5`).
- Próximos passos: o aluno remove a repetição em `viagem()`, ajusta a quebra de linha e explica por que `abastecer` é `void` e `viagem` não. Depois, criar o `FEEDBACK.md`.

## 2026-12-16 — Configuração da tutoria

- Atividades: criação do `AGENTS.md` (instruções para qualquer IA) e da pasta `ESTUDOS`. Exercícios e desafios passam a ficar nas pastas das aulas e seções. Nenhum conteúdo foi avaliado.
- Próximos passos: o aluno informa qual aula deseja estudar.
