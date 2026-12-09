# Relatório da atividade prática

# Alunos
- Breno de Souza Guedes
- Marina Alves dos Santos

## Configuração da investigação

- Na execução inicial, o código de produção foi preservado para identificar divergências pelas especificações.
- Framework: JUnit 5.
- Cobertura: JaCoCo.
- Comando da execução inicial, antes de incluir o teste F04: `mvn clean verify` (23 testes; 4 falhas).
- Na execução inicial, o Maven parou na fase de testes por causa das falhas. O relatório daquela execução foi gerado com `mvn jacoco:report`.
- Relatório HTML: `target/site/jacoco/index.html`.

## Cobertura antes dos testes

| Item | Cobertura |
|---|---:|
| Instruções | 0/57 (0%) |
| Ramos | 0/20 (0%) |
| Métodos | 0/5 (0%) |

## Casos e cobertura após os testes

Foram executados 24 testes.

| Método | Técnica/casos principais | Cobertura de instruções | Cobertura de ramos |
|---|---|---:|---:|
| `calcularDesconto` | Fronteiras 99,99; 100,00; 100,01; 199,99; 200,00; 200,01 | 100% (18/18) | 100% (4/4) |
| `calcularFrete` | Premium/comum abaixo de 300,00; limite 300,00; acima de 300,00 | 100% (12/12) | 100% (4/4) |
| `validarCupom` | Código correto/incorreto/minúsculo, valor 99,99/100,00 e expirado/não expirado | 100% (14/14) | 100% (6/6) |
| `autorizarCompra` | Tabela completa das três entradas booleanas | 100% (10/10) | 100% (6/6) |

Cobertura geral após os testes: **100% de instruções (57/57), 100% de ramos (20/20), 100% de métodos (5/5)**.

## Questão 01 - Classes de equivalência e fronteiras

| ID | Entrada | Resultado esperado | Técnica |
|---|---:|---:|---|
| D01 | 99,99 | R$ 0,00 | Faixa abaixo de R$ 100,00 |
| D02 | 100,00 | R$ 5,00 | Limite de R$ 100,00 |
| D03 | 100,01 | R$ 5,0005 | Acima do limite de R$ 100,00 |
| D04 | 199,99 | R$ 9,9995 | Faixa intermediária |
| D05 | 200,00 | R$ 20,00 | Limite de R$ 200,00 |
| D06 | 200,01 | R$ 20,001 | Acima do limite de R$ 200,00 |

## Questão 02 - Casos de frete

| ID | Valor | Premium | Resultado esperado | Técnica |
|---|---:|:---:|---:|---|
| F01 | 299,99 | Sim | R$ 10,00 | Próximo do limite com premium |
| F02 | 299,99 | Não | R$ 20,00 | Próximo do limite sem premium |
| F03 | 300,00 | Sim | R$ 0,00 | Limite de gratuidade |
| F04 | 300,00 | Não | R$ 0,00 | Limite de gratuidade para cliente comum |
| F05 | 300,01 | Não | R$ 0,00 | Acima do limite |

## Questão 03 - Validação de cupom

| ID | Código | Valor | Expirado | Resultado esperado |
|---|---|---:|:---:|:---:|
| C01 | PROMO10 | 100,00 | Não | verdadeiro |
| C02 | OUTRO | 200,00 | Não | falso |
| C03 | promo10 | 200,00 | Não | falso |
| C04 | PROMO10 | 99,99 | Não | falso |
| C05 | PROMO10 | 200,00 | Sim | falso |

A expressão usa curto-circuito: no código com `&&`, uma primeira condição falsa impede a avaliação das seguintes. Assim, por exemplo, um código incorreto impede que o valor e o estado de expiração sejam avaliados. No terceiro caso, a implementação espera o código exato, mas usa `equalsIgnoreCase`, por isso aceita minúsculas indevidamente.

## Questão 04 - Tabela de decisão

| Autenticado | Estoque disponível | Pagamento aprovado | Resultado esperado |
|:---:|:---:|:---:|:---:|
| verdadeiro | verdadeiro | verdadeiro | verdadeiro |
| verdadeiro | verdadeiro | falso | falso |
| verdadeiro | falso | verdadeiro | falso |
| verdadeiro | falso | falso | falso |
| falso | verdadeiro | verdadeiro | falso |
| falso | verdadeiro | falso | falso |
| falso | falso | verdadeiro | falso |
| falso | falso | falso | falso |

As oito regras foram implementadas como oito testes. Para cobrir os ramos da implementação existem menos combinações que o número completo da tabela, pois a tabela representa todas as regras de negócio e os ramos podem ser cobertos por uma seleção menor de valores booleanos.

## Divergências encontradas

Na execução inicial, antes da inclusão do teste F04, o resultado foi: **24 testes executados, 4 falhas, 0 erros e 0 ignorados**. O build terminou com `BUILD FAILURE` porque as asserções encontraram resultados divergentes:

| Teste que falhou | Entrada | Esperado | Obtido |
|---|---|---|---|
| `descontoNoLimiteDeDuzentosReaisDeveSerDezPorcento` | `calcularDesconto(200.00)` | R$ 20,00 | R$ 10,00 |
| `cupomComLetrasMinusculasDeveSerRejeitado` | `validarCupom("promo10", 200.00, false)` | `false` | `true` |
| `naoDeveAutorizarQuandoEstoqueEDisponivelMasPagamentoNaoEAprovado` | `autorizarCompra(true, true, false)` | `false` | `true` |
| `naoDeveAutorizarQuandoPagamentoEAprovadoMasEstoqueNaoEDisponivel` | `autorizarCompra(true, false, true)` | `false` | `true` |

As falhas indicam estes defeitos no código de produção original:

- `calcularDesconto` verifica `valor > 200.0`, mas a especificação inclui R$ 200,00 na faixa de 10%;
- `validarCupom` usa `equalsIgnoreCase`, mas a especificação exige o código exato `PROMO10`;
- `autorizarCompra` usa estoque **ou** pagamento, mas a especificação exige ambos, além da autenticação.

O código de produção permanece sem essas correções nesta versão de investigação, e os testes que documentam as divergências foram mantidos. A atividade orienta corrigir em uma cópia somente com autorização do professor. O relatório JaCoCo desta execução está em `target/site/jacoco/index.html`.

## 100% de cobertura garante código correto?

Não. Cobertura mede quais instruções e ramos foram executados, não se os resultados correspondem a todas as especificações. Na execução inicial, JaCoCo chegou a 100% de instruções e ramos mesmo com quatro testes falhando. Por exemplo, o caso de R$ 200,00 executava o ramo do método, mas a condição `> 200.0` produzia R$ 10,00 em vez dos R$ 20,00 esperados. Portanto, cobertura alta ajuda a verificar execução, mas não substitui casos de teste baseados nas regras de negócio.
