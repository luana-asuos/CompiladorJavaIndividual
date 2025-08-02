public class Main {
    public static void main(String[] args) {
        String codigo = """
                    programa
                    declare x,y,z.
                    leia(x).
                    leia(y).
                    z := x + y * 2.5.
                    escreva(z).
                    fimprog.
                """;

        Lexer lexer = new Lexer(codigo);
        Parser parser = new Parser(lexer);
        parser.programa();
    }
}
