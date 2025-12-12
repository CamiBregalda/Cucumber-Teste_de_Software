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
    Then o resultado da multiplicação deve ser <resultado>
    Examples:
      | a | b | resultado |
      | 2 | 3 | 6         |
      | 5 | 5 | 25        |
      | 7 | 8 | 56        |
