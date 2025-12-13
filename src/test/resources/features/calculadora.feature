Feature: Operações básicas da calculadora

  Como um usuário
  Quero realizar operações matemáticas
  Para obter resultados automaticamente

  Scenario: Somar dois números
    Given que a calculadora está ligada
    When eu somo 3 e 5
    Then o resultado deve ser 8

  Scenario: Subtrair dois números
    Given que a calculadora está ligada
    When eu subtraio 10 e 4
    Then o resultado deve ser 6

  Scenario Outline: Multiplicar dois números
    Given que a calculadora está ligada
    When eu multiplico <a> e <b>
    Then o resultado deve ser <resultado>
    Examples:
      | a | b | resultado |
      | 2 | 3 | 6         |
      | 5 | 5 | 25        |
      | 7 | 8 | 56        |

  Scenario: Dividir dois números
    Given que a calculadora está ligada
    When eu divido 20 por 4
    Then o resultado deve ser 5

  Scenario: Dividir por zero
    Given que a calculadora está ligada
    When eu divido 10 por 0
    Then deve exibir uma mensagem de erro "Divisão por zero não é permitida"

  Scenario Outline: Potenciação de um número
    Given que a calculadora está ligada
    When eu elevo <base> à potência de <expoente>
    Then o resultado deve ser <resultado>
    Examples:
      | base | expoente | resultado |
      | 2    | 3        | 8         |
      | 5    | 2        | 25        |
      | 3    | 4        | 81        |