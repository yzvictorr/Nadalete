# Nadalete

Projeto desenvolvido para a disciplina utilizando Java, JUnit e TDD.

Repositório do projeto:

:contentReference[oaicite:0]{index=0}

---

# Tecnologias Utilizadas

- Java 21
- Maven 3.9.11
- JUnit 5
- JaCoCo
- VSCode

---

# Estrutura do Projeto

```txt
Nadalete/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── br/com/nadalete/
│   │           
│   │
│   └── test/
│       └── java/
│           └── br/com/nadalete/
│              
│
├── target/
│   └── site/
│       └── jacoco/
```

---

# Como Executar o Projeto

## Clonar o repositório

```bash
git clone https://github.com/yzvictorr/Nadalete.git
```

---

## Entrar na pasta do projeto

```bash
cd Nadalete
```

---

# Executar os Testes

```bash
mvn test
```

---

# Gerar Relatório de Cobertura

```bash
mvn clean test
```

O relatório será gerado em:

```txt
target/site/jacoco/index.html
```

Abrir no navegador:

```txt
file:///C:/Users/victor/Desktop/Nadalete/target/site/jacoco/index.html
```

---

# Exercício 1 — Triângulo

O programa identifica se três lados formam um:

- Triângulo Escaleno
- Triângulo Isósceles
- Triângulo Equilátero

Também foram implementadas validações para:

- Valor zero
- Valor negativo
- Soma de dois lados igual ao terceiro
- Soma de dois lados menor que o terceiro
- Permutações dos valores

## Casos de Teste Implementados

- Triângulo escaleno válido
- Triângulo isósceles válido
- Triângulo equilátero válido
- 3 permutações para triângulo isósceles
- Valor zero
- Valor negativo
- Soma igual ao terceiro lado
- Permutações da soma igual
- Soma menor que o terceiro lado
- Permutações da soma menor
- Todos os valores iguais a zero

---

# Exercício 2 — PersonDAO

Implementação utilizando TDD do método:

```java
isValidToInclude(Person p)
```

## Regras implementadas

- Nome deve possuir ao menos 2 partes
- Nome deve conter apenas letras
- Idade deve estar entre 1 e 200
- Pessoa deve possuir ao menos um email
- Email deve seguir o formato:

```txt
_____@____._____
```

---

# Exercício 3 — Calculadora de Salário

Implementação da calculadora de salário líquido de funcionários conforme regras:

| Cargo | Regra |
|---|---|
| DESENVOLVEDOR | 20% >= 3000, senão 10% |
| DBA | 25% >= 2000, senão 15% |
| TESTADOR | 25% >= 2000, senão 15% |
| GERENTE | 30% >= 5000, senão 20% |

---

# Cobertura de Código

Relatório gerado com JaCoCo.

## Resultado Obtido

- Instruction Coverage: 84%
- Branch Coverage: 76%

## Evidência de Cobertura

```md
![JaCoCo Coverage](./images/jacoco.png)
```

---

# Executando os Testes

Os testes automatizados foram implementados utilizando:

- JUnit 5
- TDD
- Maven Surefire Plugin

Para executar:

```bash
mvn test
```

---

# Autor

Victor Rodrigues