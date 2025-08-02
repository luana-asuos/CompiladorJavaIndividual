````markdown
# 📊 Compilador Java – Calculadora Simples

Este projeto é um compilador simples, escrito em Java, que reconhece uma linguagem fictícia inspirada em uma calculadora. Ele realiza **análise léxica e sintática**, suporta variáveis, operações aritméticas com números reais e verifica se as variáveis foram declaradas antes do uso.

## 🛠️ Funcionalidades

- **Análise Léxica**: Identifica tokens como números, variáveis, operadores e comandos.
- **Análise Sintática**: Valida a estrutura do programa conforme a gramática definida.
- **Verificação de Variáveis**: Garante que toda variável usada tenha sido previamente declarada.
- **Operações Aritméticas**: Suporte a `+`, `-`, `*`, `/` com precedência correta.
- **Comandos suportados**: `programa`, `declare`, `leia`, `escreva`, `fimprog`.

## 📜 Gramática

A linguagem reconhecida segue a gramática abaixo:

```ebnf
Programa     → 'programa' Declaracoes Comandos 'fimprog' '.'
Declaracoes  → 'declare' ID (',' ID)* '.'
Comandos     → (Comando '.')+
Comando      → 'leia' '(' ID ')'
             | 'escreva' '(' ID ')'
             | ID ':=' Expressao
Expressao    → Termo (('+' | '-') Termo)*
Termo        → Fator (('*' | '/') Fator)*
Fator        → NUMERO | ID | '(' Expressao ')'
```
````

> ℹ️ Números podem ser reais. A precedência dos operadores é respeitada.

## 💾 Como compilar e executar

1. Clone o repositório ou baixe os arquivos `.java`.
2. Navegue até a pasta `src/` onde estão as classes.
3. Compile os arquivos com:

```bash
javac *.java
```

4. Execute com:

```bash
java Main
```

---

## 📋 Exemplo de Código

```plaintext
programa
declare x,y,z.
leia(x).
leia(y).
z := x + y * 2.5.
escreva(z).
fimprog.
```

## 🔍 Exemplo de Saída

```bash
Consumido: PROGRAMA (programa)
Consumido: DECLARE (declare)
Consumido: ID (x)
Consumido: VIRGULA (,)
Consumido: ID (y)
Consumido: VIRGULA (,)
Consumido: ID (z)
Consumido: PONTO (.)
Consumido: LEIA (leia)
Consumido: ABRE_PAR (()
Consumido: ID (x)
Consumido: FECHA_PAR ())
Consumido: PONTO (.)
Consumido: LEIA (leia)
Consumido: ABRE_PAR (()
Consumido: ID (y)
Consumido: FECHA_PAR ())
Consumido: PONTO (.)
Consumido: ID (z)
Consumido: ATRIBUICAO (:=)
Consumido: ID (x)
Consumido: MAIS (+)
Consumido: ID (y)
Consumido: MULT (*)
Consumido: NUMERO (2.5)
Consumido: PONTO (.)
Consumido: ESCREVA (escreva)
Consumido: ABRE_PAR (()
Consumido: ID (z)
Consumido: FECHA_PAR ())
Consumido: PONTO (.)
Consumido: FIMPROG (fimprog)
Consumido: PONTO (.)
Programa analisado com sucesso!
```

---

## ℹ️ Observações

- ✅ Não utiliza bibliotecas externas (ANTLR etc).
- ⚠️ A avaliação matemática (execução dos cálculos) **não foi implementada**, pois não é obrigatória para a modalidade individual do trabalho.
- 📌 O foco está na **análise léxica, sintática e verificação semântica simples** (declaração de variáveis).

---

## 📁 Estrutura do Projeto

```
CompiladorJavaIndividual/
├── src/
│   ├── Lexer.java
│   ├── Parser.java
│   ├── Main.java
│   ├── Token.java
├── README.md
```

---

## 👩‍💻 Autora

- **Nome**: Luana de Sousa Silva
- **Modalidade**: Trabalho de Compiladores – Individual (1)
- **Professor**: Valério

---

🎉 Obrigada por visitar o projeto! Dúvidas e sugestões são bem-vindas.

```

```
