# Exercício de fixação — Computador de bordo

Aulas 74, 75 e 76 · Tempo estimado: 10 minutos

## Objetivo

Praticar a criação de uma classe que guarda seus próprios dados, sabe calcular a partir deles, muda de estado e sabe se apresentar como texto.

## Enunciado

Uma montadora quer testar o computador de bordo de um carro. O programa deve:

1. Ler o modelo do carro, o consumo médio (em km por litro) e a quantidade de combustível no tanque (em litros).
2. Mostrar os dados do carro, incluindo a autonomia: quantos quilômetros ele consegue rodar com o combustível que tem.
3. Ler uma quantidade de litros para abastecer e mostrar os dados atualizados.
4. Ler a distância de uma viagem, em km:
   - se o combustível for suficiente, a viagem acontece e o combustível gasto sai do tanque;
   - se não for suficiente, o programa avisa e o tanque não muda.
5. Mostrar os dados finais do carro.

## Requisitos

- Crie uma classe para representar o carro, separada do `Program`.
- Todos os cálculos ficam na classe do carro. O `Program` cuida apenas da leitura e da exibição.
- A autonomia não deve ser guardada em um atributo.
- A linha com os dados do carro deve vir do `toString`.
- O modelo pode ter mais de uma palavra.
- Se a distância for exatamente igual à autonomia, a viagem acontece.
- Mostre litros e quilômetros com duas casas decimais.

Considere que o usuário só digita números positivos. Os textos das mensagens podem ser diferentes dos exemplos, mas os valores devem ser iguais.

## Exemplo 1 — combustível suficiente

```
Modelo: Gol 1.6
Consumo (km/l): 12.5
Combustível (litros): 10
Dados do carro: Gol 1.6, 10.00 L, autonomia: 125.00 km

Litros para abastecer: 20
Dados atualizados: Gol 1.6, 30.00 L, autonomia: 375.00 km

Distância da viagem (km): 250
Viagem realizada!
Dados atualizados: Gol 1.6, 10.00 L, autonomia: 125.00 km
```

## Exemplo 2 — combustível insuficiente

```
Modelo: Fusca
Consumo (km/l): 8
Combustível (litros): 5
Dados do carro: Fusca, 5.00 L, autonomia: 40.00 km

Litros para abastecer: 10
Dados atualizados: Fusca, 15.00 L, autonomia: 120.00 km

Distância da viagem (km): 200
Combustível insuficiente para a viagem.
Dados atualizados: Fusca, 15.00 L, autonomia: 120.00 km
```

## Critérios de conclusão

- [ ] Os dois exemplos produzem os mesmos valores.
- [ ] Uma viagem com distância igual à autonomia termina com 0.00 L no tanque.
- [ ] Não há cálculos de combustível ou autonomia no `Program`.
- [ ] Você consegue explicar por que cada método retorna um valor ou é `void`.
