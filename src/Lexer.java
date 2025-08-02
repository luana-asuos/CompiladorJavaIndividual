import java.util.*;

public class Lexer {
    private final String input;
    private int pos = 0;
    private char currentChar;

    public Lexer(String input) {
        this.input = input;
        this.currentChar = input.charAt(0);
    }

    private void advance() {
        pos++;
        if (pos >= input.length()) {
            currentChar = '\0';
        } else {
            currentChar = input.charAt(pos);
        }
    }

    private void skipWhitespace() {
        while (Character.isWhitespace(currentChar)) {
            advance();
        }
    }

    private String identifier() {
        StringBuilder sb = new StringBuilder();
        while (Character.isLetterOrDigit(currentChar)) {
            sb.append(currentChar);
            advance();
        }
        return sb.toString();
    }

    private String number() {
        StringBuilder sb = new StringBuilder();
        while (Character.isDigit(currentChar)) {
            sb.append(currentChar);
            advance();
        }
        if (currentChar == '.') {
            sb.append('.');
            advance();
            while (Character.isDigit(currentChar)) {
                sb.append(currentChar);
                advance();
            }
        }
        return sb.toString();
    }

    public Token nextToken() {
        skipWhitespace();

        if (currentChar == '\0')
            return new Token(Token.Tipo.EOF, "");

        if (Character.isLetter(currentChar)) {
            String id = identifier();
            return switch (id) {
                case "programa" -> new Token(Token.Tipo.PROGRAMA, id);
                case "declare" -> new Token(Token.Tipo.DECLARE, id);
                case "leia" -> new Token(Token.Tipo.LEIA, id);
                case "escreva" -> new Token(Token.Tipo.ESCREVA, id);
                case "fimprog" -> new Token(Token.Tipo.FIMPROG, id);
                default -> new Token(Token.Tipo.ID, id);
            };
        }

        if (Character.isDigit(currentChar)) {
            return new Token(Token.Tipo.NUMERO, number());
        }

        switch (currentChar) {
            case ':' -> {
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(Token.Tipo.ATRIBUICAO, ":=");
                }
                return new Token(Token.Tipo.ERRO, ":");
            }
            case '+' -> {
                advance();
                return new Token(Token.Tipo.MAIS, "+");
            }
            case '-' -> {
                advance();
                return new Token(Token.Tipo.MENOS, "-");
            }
            case '*' -> {
                advance();
                return new Token(Token.Tipo.MULT, "*");
            }
            case '/' -> {
                advance();
                return new Token(Token.Tipo.DIV, "/");
            }
            case '(' -> {
                advance();
                return new Token(Token.Tipo.ABRE_PAR, "(");
            }
            case ')' -> {
                advance();
                return new Token(Token.Tipo.FECHA_PAR, ")");
            }
            case '.' -> {
                advance();
                return new Token(Token.Tipo.PONTO, ".");
            }
            case ',' -> {
                advance();
                return new Token(Token.Tipo.VIRGULA, ",");
            }
        }

        char ch = currentChar;
        advance();
        return new Token(Token.Tipo.ERRO, Character.toString(ch));
    }
}
