public class Token {
    public enum Tipo {
        PROGRAMA, DECLARE, LEIA, ESCREVA, FIMPROG,
        ID, NUMERO, ATRIBUICAO,
        MAIS, MENOS, MULT, DIV,
        ABRE_PAR, FECHA_PAR,
        PONTO, VIRGULA,
        EOF,
        ERRO
    }

    public final Tipo tipo;
    public final String lexema;

    public Token(Tipo tipo, String lexema) {
        this.tipo = tipo;
        this.lexema = lexema;
    }

    @Override
    public String toString() {
        return tipo + " (" + lexema + ")";
    }
}
