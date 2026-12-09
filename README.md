# Relatório da atividade prática

# Alunos
- Breno de Souza Guedes
- Marina Alves dos Santos

## Configuração da investigação

- Na execução inicial, o código de produção foi preservado para identificar divergências pelas especificações.
- Framework: JUnit 5.
- Cobertura: JaCoCo.
- O Maven executa os testes com `mvn test`; o relatório HTML JaCoCo fica em `target/site/jacoco/index.html`.

## Cobertura antes dos testes

| Item | Cobertura |
|---|---:|
| Instruções | 0/57 (0%) |
| Ramos | 0/20 (0%) |
| Métodos | 0/5 (0%) |

## Casos e cobertura após os testes

A suíte expandida contém 33 testes. Na execução validada, 29 passaram e quatro falharam por divergências entre a especificação e a implementação de produção.

| Método | Técnica/casos principais | Cobertura de instruções | Cobertura de ramos |
|---|---|---:|---:|
| `calcularDesconto` | Classes de equivalência e seis fronteiras | 100% (18/18) | 100% (4/4) |
| `calcularFrete` | Classes abaixo do limite, premium/comum e fronteiras | 100% (12/12) | 100% (4/4) |
| `validarCupom` | Código exato, valor mínimo, expiração e entradas inválidas combinadas | 100% (14/14) | 100% (6/6) |
| `autorizarCompra` | Tabela de decisão completa das três entradas booleanas | 100% (10/10) | 100% (6/6) |

Cobertura geral: **100% de instruções (57/57), 100% de ramos (20/20), 100% de métodos (5/5)**. Os dados correspondem ao relatório JaCoCo da suíte expandida.

## Questão 01 - Classes de equivalência e fronteiras

| ID | Entradas | Resultado Esperado | Técnica Utilizada |
|---|---|---|---|
| D01 | `valor=0,00` | R$ 0,00 | Representante do limite inferior da faixa `< R$ 100,00` |
| D02 | `valor=50,00` | R$ 0,00 | Particionamento em classes de equivalência: faixa `< R$ 100,00` |
| D03 | `valor=99,99` | R$ 0,00 | Análise de valor-limite: imediatamente abaixo de R$ 100,00 |
| D04 | `valor=100,00` | R$ 5,00 | Análise de valor-limite: fronteira de R$ 100,00 |
| D05 | `valor=100,01` | R$ 5,0005 | Análise de valor-limite: imediatamente acima de R$ 100,00 |
| D06 | `valor=150,00` | R$ 7,50 | Particionamento em classes de equivalência: faixa de R$ 100,00 a R$ 199,99 |
| D07 | `valor=199,99` | R$ 9,9995 | Análise de valor-limite: fronteira superior da faixa intermediária |
| D08 | `valor=200,00` | R$ 20,00 | Análise de valor-limite: fronteira de R$ 200,00 |
| D09 | `valor=250,00` | R$ 25,00 | Particionamento em classes de equivalência: faixa `>= R$ 200,00` |
| D10 | `valor=200,01` | R$ 20,001 | Análise de valor-limite: imediatamente acima de R$ 200,00 |

## Questão 02 - Casos de frete

| ID | Entradas | Resultado Esperado | Técnica Utilizada |
|---|---|---|---|
| F01 | `valor=100,00`, `clientePremium=true` | R$ 10,00 | Classe de equivalência abaixo de R$ 300,00; premium distante da fronteira |
| F02 | `valor=100,00`, `clientePremium=false` | R$ 20,00 | Classe de equivalência abaixo de R$ 300,00; comum distante da fronteira |
| F03 | `valor=299,99`, `clientePremium=true` | R$ 10,00 | Análise de valor-limite: imediatamente abaixo de R$ 300,00 |
| F04 | `valor=299,99`, `clientePremium=false` | R$ 20,00 | Análise de valor-limite: imediatamente abaixo, outra classe de cliente |
| F05 | `valor=300,00`, `clientePremium=true` | R$ 0,00 | Análise de valor-limite: fronteira de gratuidade |
| F06 | `valor=300,00`, `clientePremium=false` | R$ 0,00 | Análise de valor-limite: fronteira de gratuidade, cliente comum |
| F07 | `valor=300,01`, `clientePremium=false` | R$ 0,00 | Análise de valor-limite: imediatamente acima de R$ 300,00 |

## Questão 03 - Validação de cupom

| ID | Entradas | Resultado Esperado | Técnica Utilizada |
|---|---|---|---|
| C01 | `codigo="PROMO10"`, `valor=100,00`, `expirado=false` | `true` | Análise do valor-limite mínimo e caminho válido |
| C02 | `codigo="PROMO10"`, `valor=100,01`, `expirado=false` | `true` | Análise de valor-limite: imediatamente acima do mínimo |
| C03 | `codigo="OUTRO"`, `valor=200,00`, `expirado=false` | `false` | Particionamento em classes de equivalência: código inválido |
| C04 | `codigo="promo10"`, `valor=200,00`, `expirado=false` | `false` | Sensibilidade a maiúsculas/minúsculas |
| C05 | `codigo="PROMO10"`, `valor=99,99`, `expirado=false` | `false` | Análise de valor-limite: abaixo do mínimo |
| C06 | `codigo="PROMO10"`, `valor=200,00`, `expirado=true` | `false` | Particionamento em classes de equivalência: cupom expirado |
| C07 | `codigo="OUTRO"`, `valor=99,99`, `expirado=true` | `false` | Curto-circuito com código, valor e expiração inválidos |
| C08 | `codigo="PROMO10"`, `valor=99,99`, `expirado=true` | `false` | Curto-circuito: valor mínimo e expiração inválidos |

Os casos C07 e C08 combinam mais de uma condição falsa para exercitar entradas inválidas simultâneas. Na expressão com `&&`, a primeira condição falsa impede a avaliação das seguintes; em C08, o código é válido, mas o valor abaixo do mínimo impede avaliar a expiração. Os testes verificam a rejeição, enquanto a ordem de avaliação decorre da semântica de curto-circuito do Java. A especificação exige comparação case-sensitive, mas a implementação atual usa `equalsIgnoreCase`.

## Questão 04 - Tabela de decisão

| ID | Entradas | Resultado Esperado | Técnica Utilizada |
|---|---|---|---|
| A01 | `autenticado=true`, `estoqueDisponivel=true`, `pagamentoAprovado=true` | `true` | Tabela de decisão: regra 1 |
| A02 | `autenticado=true`, `estoqueDisponivel=true`, `pagamentoAprovado=false` | `false` | Tabela de decisão: regra 2 |
| A03 | `autenticado=true`, `estoqueDisponivel=false`, `pagamentoAprovado=true` | `false` | Tabela de decisão: regra 3 |
| A04 | `autenticado=true`, `estoqueDisponivel=false`, `pagamentoAprovado=false` | `false` | Tabela de decisão: regra 4 |
| A05 | `autenticado=false`, `estoqueDisponivel=true`, `pagamentoAprovado=true` | `false` | Tabela de decisão: regra 5 |
| A06 | `autenticado=false`, `estoqueDisponivel=true`, `pagamentoAprovado=false` | `false` | Tabela de decisão: regra 6 |
| A07 | `autenticado=false`, `estoqueDisponivel=false`, `pagamentoAprovado=true` | `false` | Tabela de decisão: regra 7 |
| A08 | `autenticado=false`, `estoqueDisponivel=false`, `pagamentoAprovado=false` | `false` | Tabela de decisão: regra 8 |

Três condições booleanas independentes geram `2^3 = 8` combinações; por isso, os oito testes são necessários para cobrir exaustivamente a tabela de decisão e validar todas as regras. Isso difere da cobertura de ramos da implementação atual `autenticado && (estoqueDisponivel || pagamentoAprovado)`, para a qual bastam **quatro casos**. Um caso com autenticação falsa cobre o ramo falso do `&&` externo. Com autenticação verdadeira, são necessários: um caso com estoque verdadeiro para o ramo verdadeiro do `||`, e dois casos com estoque falso e pagamento respectivamente verdadeiro e falso para cobrir os dois ramos do pagamento e do `||`. Logo, `1 + 1 + 2 = 4` casos bastam para cobrir os ramos, mas não testam todas as oito regras da especificação. A tabela completa foi mantida para validar o comportamento esperado, não apenas a execução dos ramos.

## Divergências encontradas

Execução da suíte expandida: **33 testes executados, 4 falhas, 0 erros e 0 ignorados**. O Maven terminou com `BUILD FAILURE` porque as asserções detectaram divergências:

| Método | Entrada | Resultado Esperado | Resultado Obtido |
|---|---|---|---|
| `calcularDesconto` | `valor=200,00` | R$ 20,00 | R$ 10,00 |
| `validarCupom` | `codigo="promo10"`, `valor=200,00`, `expirado=false` | `false` | `true` |
| `autorizarCompra` | `autenticado=true`, `estoqueDisponivel=true`, `pagamentoAprovado=false` | `false` | `true` |
| `autorizarCompra` | `autenticado=true`, `estoqueDisponivel=false`, `pagamentoAprovado=true` | `false` | `true` |

As falhas indicam estes defeitos no código de produção original:

- `calcularDesconto` verifica `valor > 200.0`, mas a especificação inclui R$ 200,00 na faixa de 10%;
- `validarCupom` usa `equalsIgnoreCase`, mas a especificação exige o código exato `PROMO10`;
- `autorizarCompra` usa estoque **ou** pagamento, mas a especificação exige ambos, além da autenticação.

O código de produção permanece sem essas correções nesta versão de investigação, e os testes que documentam as divergências foram mantidos. A atividade orienta corrigir em uma cópia somente com autorização do professor. O relatório JaCoCo está em `target/site/jacoco/index.html`.

## 100% de cobertura garante código correto?

Não. Cobertura mede quais instruções e ramos foram executados, não se os resultados correspondem a todas as especificações. Na execução expandida, JaCoCo chegou a 100% de instruções e ramos mesmo com quatro testes falhando. Por exemplo, o caso de R$ 200,00 executa o ramo do método, mas a condição `> 200.0` produz R$ 10,00 em vez dos R$ 20,00 esperados. Portanto, cobertura alta ajuda a verificar execução, mas não substitui casos de teste baseados nas regras de negócio.
