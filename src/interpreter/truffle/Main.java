package interpreter.truffle;

import interpreter.astNodes.Expression;
import interpreter.lexer.Lexer;
import interpreter.lexer.Token;
import interpreter.parser.Parser;
import interpreter.astNodes.Statement;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        String source = "print(---5);";

        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.scanTokens();

        Parser parser = new Parser(tokens);
        List<Statement> statements = parser.parse();

    // Extract the print statement produced by the parser
        Statement.Print print = (Statement.Print) statements.get(0);

    // Extract its expression subtree
        Expression expression = print.expression();

    // Translate the existing AST node into a Truffle node
        ASTTranslator translator = new ASTTranslator();
        ExpressionNode node = translator.translateExpression(expression);

    // Execute the Truffle node
        System.out.println(node.execute(null));
    }
}
