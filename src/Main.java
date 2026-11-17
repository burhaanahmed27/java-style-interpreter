public class Main {

    public static void main(String[] args) {

        String source = """
            let x = 10;
            let y = 20;
            print(x + y * 2);
            """;

        Lexer lexer = new Lexer(source);

        for (Token token : lexer.scanTokens()) {
            System.out.println(token);
        }
    }
}
