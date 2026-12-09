# Relatorio da atividade pratica

# Alunos
- Breno de Souza Guedes
- Marina Alves dos Santos

## Configuracao da investigacao

- Na execucao inicial, o codigo de producao foi preservado para identificar divergencias pelas especificacoes.
- Framework: JUnit 5.
- Cobertura: JaCoCo.
- Comando da execucao inicial: `mvn clean verify` (23 testes; 4 falhas).
- Na execucao inicial, o Maven parou na fase de testes por causa das falhas. O relatorio daquela execucao foi gerado com `mvn jacoco:report`.
- Relatorio HTML: `target/site/jacoco/index.html`.

## Cobertura antes dos testes

| Item | Cobertura |
|---|---:|
| Instruções | 0/57 (0%) |
| Ramos | 0/20 (0%) |
| Metodos | 0/5 (0%) |

## Casos e cobertura apos os testes

Foram executados 23 testes.

| Metodo | Tecnica/casos principais | Cobertura de instrucoes | Cobertura de ramos |
|---|---|---:|---:|
| `calcularDesconto` | Fronteiras 99,99; 100,00; 100,01; 199,99; 200,00; 200,01 | 100% (18/18) | 100% (4/4) |
| `calcularFrete` | Premium/comum abaixo de 300,00; limite 300,00; acima de 300,00 | 100% (12/12) | 100% (4/4) |
| `validarCupom` | Codigo correto/incorreto/minusculo, valor 99,99/100,00 e expirado/não expirado | 100% (14/14) | 100% (6/6) |
| `autorizarCompra` | Tabela completa das tres entradas booleanas | 100% (10/10) | 100% (6/6) |

Cobertura geral apos os testes: **100% de instrucoes (57/57), 100% de ramos (20/20), 100% de metodos (5/5)**.

## Questao 01 - Classes de equivalencia e fronteiras

| ID | Entrada | Resultado esperado | Tecnica |
|---|---:|---:|---|
| D01 | 99,99 | R$ 0,00 | Faixa abaixo de R$ 100,00 |
| D02 | 100,00 | R$ 5,00 | Limite de R$ 100,00 |
| D03 | 100,01 | R$ 5,0005 | Acima do limite de R$ 100,00 |
| D04 | 199,99 | R$ 9,9995 | Faixa intermediaria |
| D05 | 200,00 | R$ 20,00 | Limite de R$ 200,00 |
| D06 | 200,01 | R$ 20,001 | Acima do limite de R$ 200,00 |

## Questao 02 - Casos de frete

| ID | Valor | Premium | Resultado esperado | Tecnica |
|---|---:|:---:|---:|---|
| F01 | 299,99 | Sim | R$ 10,00 | Proximo do limite com premium |
| F02 | 299,99 | Nao | R$ 20,00 | Proximo do limite sem premium |
| F03 | 300,00 | Sim | R$ 0,00 | Limite de gratuidade |
| F04 | 300,01 | Nao | R$ 0,00 | Acima do limite |

## Questao 03 - Validacao de cupom

| ID | Codigo | Valor | Expirado | Resultado esperado |
|---|---|---:|:---:|:---:|
| C01 | PROMO10 | 100,00 | Nao | verdadeiro |
| C02 | OUTRO | 200,00 | Nao | falso |
| C03 | promo10 | 200,00 | Nao | falso |
| C04 | PROMO10 | 99,99 | Nao | falso |
| C05 | PROMO10 | 200,00 | Sim | falso |

A expressao usa curto-circuito: no codigo com `&&`, uma primeira condicao falsa impede a avaliacao das seguintes. Assim, por exemplo, um codigo incorreto impede que o valor e o estado de expiracao sejam avaliados. No terceiro caso, a implementacao espera o codigo exato, mas usa `equalsIgnoreCase`, por isso aceita minusculas indevidamente.

## Questao 04 - Tabela de decisao

| Autenticado | Estoque disponivel | Pagamento aprovado | Resultado esperado |
|:---:|:---:|:---:|:---:|
| verdadeiro | verdadeiro | verdadeiro | verdadeiro |
| verdadeiro | verdadeiro | falso | falso |
| verdadeiro | falso | verdadeiro | falso |
| verdadeiro | falso | falso | falso |
| falso | verdadeiro | verdadeiro | falso |
| falso | verdadeiro | falso | falso |
| falso | falso | verdadeiro | falso |
| falso | falso | falso | falso |

As oito regras foram implementadas como oito testes. Para cobrir os ramos da implementacao existem menos combinacoes que o numero completo da tabela, pois a tabela representa todas as regras de negocio e os ramos podem ser cobertos por uma selecao menor de valores booleanos.

## Divergencias encontradas

Na execucao inicial, o resultado do Maven foi: **23 testes executados, 4 falhas, 0 erros e 0 ignorados**. O build terminou com `BUILD FAILURE` porque as assercoes abaixo encontraram resultados divergentes:

| Teste que falhou | Entrada | Esperado | Obtido |
|---|---|---|---|
| `descontoNoLimiteDeDuzentosReaisDeveSerDezPorcento` | `calcularDesconto(200.00)` | R$ 20,00 | R$ 10,00 |
| `cupomComLetrasMinusculasDeveSerRejeitado` | `validarCupom("promo10", 200.00, false)` | `false` | `true` |
| `naoDeveAutorizarQuandoEstoqueEDisponivelMasPagamentoNaoEAprovado` | `autorizarCompra(true, true, false)` | `false` | `true` |
| `naoDeveAutorizarQuandoPagamentoEAprovadoMasEstoqueNaoEDisponivel` | `autorizarCompra(true, false, true)` | `false` | `true` |

As falhas indicam estes defeitos no codigo de producao original:

- `calcularDesconto` verifica `valor > 200.0`, mas a especificacao inclui R$ 200,00 na faixa de 10%;
- `validarCupom` usa `equalsIgnoreCase`, mas a especificacao exige o codigo exato `PROMO10`;
- `autorizarCompra` usa estoque **ou** pagamento, mas a especificacao exige ambos, alem da autenticacao.

O codigo de producao permanece sem essas correcoes nesta versao de investigacao, e os testes que documentam as divergencias foram mantidos. A atividade orienta corrigir em uma copia somente com autorizacao do professor. O relatorio JaCoCo desta execucao esta em `target/site/jacoco/index.html`.

## 100% de cobertura garante codigo correto?

Nao. Cobertura mede quais instrucoes e ramos foram executados, nao se os resultados correspondem a todas as especificacoes. Na execucao inicial, JaCoCo chegou a 100% de instrucoes e ramos mesmo com quatro testes falhando. Por exemplo, o caso de R$ 200,00 executava o ramo do metodo, mas a condicao `> 200.0` produzia R$ 10,00 em vez dos R$ 20,00 esperados. Portanto, cobertura alta ajuda a verificar execucao, mas nao substitui casos de teste baseados nas regras de negocio.
