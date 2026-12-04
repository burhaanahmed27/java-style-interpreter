package interpreter.truffle;

import interpreter.astNodes.Expression;
import interpreter.lexer.Lexer;
import interpreter.lexer.Token;
import interpreter.parser.Parser;
import interpreter.astNodes.Statement;

import java.util.List;

import com.oracle.truffle.api.Truffle;
import com.oracle.truffle.api.frame.FrameDescriptor;
import com.oracle.truffle.api.frame.FrameSlotKind;
import com.oracle.truffle.api.frame.VirtualFrame;

public class Main {

    public static void main(String[] args) {

        String source =
                "let x = 10;\n" +
                "let y = x * 2;\n" +
                "let z = x + y;\n" +
                "let a = z - y;\n" +
                "\n" +
                "print(x);\n" +
                "print(y);\n" +
                "print(z);\n" +
                "print(a);";

        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.scanTokens();

        Parser parser = new Parser(tokens);
        List<Statement> statements = parser.parse();

        ASTTranslator translator = new ASTTranslator();

        // Obtain the completed Truffle AST
        StatementNode[] statementNodes = translator.translateStatements(statements);

        // Obtain the completed Frame Descriptor
        FrameDescriptor frameDescriptor = translator.getFrameDescriptor();

        // Construct the root of the Truffle AST
        ProgramRootNode rootNode = new ProgramRootNode(
                statementNodes,
                frameDescriptor
        );

        // Execute the program
        rootNode.getCallTarget().call();
    }


}
