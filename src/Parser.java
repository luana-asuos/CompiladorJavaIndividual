import java.util.*;

public class Parser {
    private final Lexer lexer;
    private Token current;
    private final Set<String> variaveisDeclaradas = new HashSet<>();

    public Parser(Lexer lexer) {
        this.lexer = lexer;
        this.current = lexer.nextToken();
    }

    private void eat(Token.Tipo tipo) {
        if (current.tipo == tipo) {
            System.out.println("Consumido: " + current);
            current = lexer.nextToken();
        } else {
            error("Esperado: " + tipo + " mas encontrado: " + current);
        }
    }

    private void error(String msg) {
        throw new RuntimeException("Erro de sintaxe: " + msg);
    }

    public void programa() {
        eat(Token.Tipo.PROGRAMA);
        declaracoes();
        comandos();
        eat(Token.Tipo.FIMPROG);
        eat(Token.Tipo.PONTO);
        System.out.println("Programa analisado com sucesso!");
    }

    private void declaracoes() {
        eat(Token.Tipo.DECLARE);
        if (current.tipo != Token.Tipo.ID) {
            error("Esperado identificador após 'declare'");
        }
        String nome = current.lexema;
        variaveisDeclaradas.add(nome);
        eat(Token.Tipo.ID);
        while (current.tipo == Token.Tipo.VIRGULA) {
            eat(Token.Tipo.VIRGULA);
            nome = current.lexema;
            variaveisDeclaradas.add(nome);
            eat(Token.Tipo.ID);
        }
        eat(Token.Tipo.PONTO);
    }

    private void comandos() {
        while (current.tipo == Token.Tipo.LEIA || current.tipo == Token.Tipo.ESCREVA || current.tipo == Token.Tipo.ID) {
            comando();
            eat(Token.Tipo.PONTO);
        }
    }

    private void comando() {
        switch (current.tipo) {
            case LEIA -> {
                eat(Token.Tipo.LEIA);
                eat(Token.Tipo.ABRE_PAR);
                verificaVariavel(current.lexema);
                eat(Token.Tipo.ID);
                eat(Token.Tipo.FECHA_PAR);
            }
            case ESCREVA -> {
                eat(Token.Tipo.ESCREVA);
                eat(Token.Tipo.ABRE_PAR);
                verificaVariavel(current.lexema);
                eat(Token.Tipo.ID);
                eat(Token.Tipo.FECHA_PAR);
            }
            case ID -> {
                verificaVariavel(current.lexema);
                eat(Token.Tipo.ID);
                eat(Token.Tipo.ATRIBUICAO);
                expressao();
            }
            default -> error("Comando inválido: " + current);
        }
    }

    private void verificaVariavel(String nome) {
        if (!variaveisDeclaradas.contains(nome)) {
            error("Variável '" + nome + "' não foi declarada.");
        }
    }

    private void expressao() {
        termo();
        while (current.tipo == Token.Tipo.MAIS || current.tipo == Token.Tipo.MENOS) {
            eat(current.tipo);
            termo();
        }
    }

    private void termo() {
        fator();
        while (current.tipo == Token.Tipo.MULT || current.tipo == Token.Tipo.DIV) {
            eat(current.tipo);
            fator();
        }
    }

    private void fator() {
        if (current.tipo == Token.Tipo.NUMERO) {
            eat(Token.Tipo.NUMERO);
        } else if (current.tipo == Token.Tipo.ID) {
            verificaVariavel(current.lexema);
            eat(Token.Tipo.ID);
        } else if (current.tipo == Token.Tipo.ABRE_PAR) {
            eat(Token.Tipo.ABRE_PAR);
            expressao();
            eat(Token.Tipo.FECHA_PAR);
        } else {
            error("Fator inválido: " + current);
        }
    }
}
