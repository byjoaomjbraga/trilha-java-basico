# DIO - Trilha Java Básico: Desafio `ContaTerminal`

Projeto simples de console (terminal) que recebe os dados de uma conta bancária e exibe uma mensagem de confirmação.

Autor do desafio original: [Gleyson Sampaio](https://github.com/glysns)

## Objetivo

Praticar os conceitos do módulo de **Sintaxe Java**:

- declaração de variáveis com tipos adequados;
- leitura de dados via terminal com `Scanner` e `main(args)`;
- concatenação de strings com `+`.

## Estrutura

```text
.
├── ContaTerminal.java   # código-fonte do programa
└── README.md            # esta documentação
```

## Atributos da conta

| Atributo      | Tipo    | Exemplo         | Variável no código |
| ------------- | ------- | --------------- | ------------------ |
| Numero        | Inteiro | `1021`          | `numero` (`int`)   |
| Agencia       | Texto   | `067-8`         | `agencia` (`String`) |
| Nome Cliente  | Texto   | `MARIO ANDRADE` | `nomeCliente` (`String`) |
| Saldo         | Decimal | `237.48`        | `saldo` (`double`) |

## Como compilar e executar

É necessário ter o **JDK** instalado (Java 8 ou superior).

```bash
# Compila
javac ContaTerminal.java

# Executa
java ContaTerminal
```

O programa solicita os dados nesta ordem:

1. Número da Conta
2. Número da Agência
3. Nome do Cliente
4. Saldo

### Exemplo de execução

Entrada:

```text
1021
067-8
MARIO ANDRADE
237.48
```

Saída:

```text
Por favor, digite o número da Conta!
Por favor, digite o número da Agência!
Por favor, digite o nome do Cliente!
Por favor, digite o saldo!
Olá MARIO ANDRADE, obrigado por criar uma conta em nosso banco, sua agência é 067-8, conta 1021 e seu saldo 237.48 já está disponível para saque
```

## Como o código funciona

### Leitura dos dados

```java
Scanner scanner = new Scanner(System.in);

numero = scanner.nextInt();      // inteiro
agencia = scanner.next();        // texto sem espaços
nomeCliente = scanner.nextLine(); // texto com espaços
saldo = Double.parseDouble(scanner.next().replace(',', '.'));
```

- `nextInt()` lê apenas números inteiros.
- `next()` lê até o próximo espaço (ideal para `067-8`).
- `nextLine()` lê a linha inteira, permitindo nomes como `MARIO ANDRADE`.
- É chamado um `nextLine()` extra após a agência para descartar a quebra de linha deixada pelo `next()`; sem isso, o nome viria vazio.

### Saldo e o detalhe do locale

O ambiente de execução está em `pt_BR`, onde o `Scanner` espera **vírgula** como separador decimal. Como o enunciado usa **ponto** (`237.48`), o código lê o saldo como texto e normaliza os dois formatos:

```java
String saldoTexto = scanner.next().replace(',', '.');
saldo = Double.parseDouble(saldoTexto);
```

Assim, tanto `237.48` quanto `237,48` são aceitos.

Na exibição, `String.format(Locale.US, "%.2f", saldo)` garante duas casas decimais com ponto, mantendo o formato esperado pelo desafio:

```java
String mensagem = "Olá " + nomeCliente
        + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia
        + ", conta " + numero + " e seu saldo "
        + String.format(Locale.US, "%.2f", saldo)
        + " já está disponível para saque";

System.out.println(mensagem);
```

> Se quiser exibir o saldo no padrão brasileiro (`237,48`), troque `Locale.US` por `Locale.getDefault()` no `String.format`.

### Boas práticas aplicadas

- Nomes de variáveis em `camelCase` (`nomeCliente`, em vez de `name`).
- `scanner.close()` ao final para liberar o recurso.
- Mensagens de solicitação claras para cada campo.

## Possíveis problemas

| Erro | Causa provável | Solução |
| ---- | -------------- | ------- |
| `InputMismatchException` | Digitou texto onde era esperado número | Informe um inteiro no campo "Conta" |
| Nome exibido vazio | `nextLine()` após `next()` sem descartar a quebra de linha | O código já inclui o `nextLine()` extra |
| Saldo com vírgula rejeitado | Locale do sistema | O código já normaliza `,` para `.` |
