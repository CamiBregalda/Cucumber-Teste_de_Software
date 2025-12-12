# Cucumber – Teste de Software

Este repositório apresenta um exemplo prático de automação de testes utilizando Cucumber, Java, JUnit e Maven. O objetivo é demonstrar a escrita de cenários BDD com Gherkin e sua implementação em testes automatizados.

---

## Objetivo

Este projeto tem como finalidade:

- Demonstrar a utilização de BDD (Behavior-Driven Development).
- Criar features em Gherkin seguindo o padrão Given/When/Then.
- Implementar step definitions em Java.
- Executar testes automatizados com Cucumber e JUnit.
- Aplicar boas práticas de testes e automação.

---

## Tecnologias Utilizadas

- Java 21
- Maven
- JUnit 5
- Cucumber JVM

---

## Estrutura do Projeto

```bash
Cucumber-Teste_de_Software/
├── src/
│   ├── main/java/
│   │   └── calculadora/
│   │       └── Calculadora.java
│
│   └── test/java/
│       ├── steps/
│       │   └── CalculadoraSteps.java
│       ├── runner/
│       │   └── RunCucumberTest.java
│       └── features/
│           └── calculadora.feature
│
├── pom.xml
└── README.md
```


 ## Como Executar o Projeto

### 1. Clonar o repositório

Para obter o código em sua máquina, execute:
```bash
git clone https://github.com/CamiBregalda/Cucumber-Teste_de_Software.git
cd Cucumber-Teste_de_Software
```

### 2. Instale as dependências e execute os testes

Certifique-se de que o Maven está instalado e execute:

```bash
mvn clean compile install
mvn test
```

### 3. Opcional

- Abra o IntelliJ IDEA
- Vá em File > Open
- Selecione a pasta do projeto
- Aguarde o IntelliJ carregar as dependências do Maven
- Execute as features direto pelo runner do IntelliJ caso desejar
