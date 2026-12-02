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
        // 1. Create the Frame descriptor which maps slot_number -> names
        FrameDescriptor.Builder builder = FrameDescriptor.newBuilder();
        int slot = builder.addSlot(FrameSlotKind.Int, "x", null);
        FrameDescriptor descriptor = builder.build();

        // 2. Create the Virtual Frame whichs maps slot_number -> values
        VirtualFrame frame = Truffle.getRuntime()
        .createVirtualFrame(new Object[0], descriptor);
        
        // 3. Store a value inside the frame
        frame.setInt(slot, 10); 
        
        String source = "print(x + 5);";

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
        System.out.println(node.execute(frame));
    }


}
