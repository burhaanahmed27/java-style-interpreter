package interpreter.truffle;

import com.oracle.truffle.api.frame.VirtualFrame;
import interpreter.lexer.Token;
import interpreter.lexer.TokenType;

public class UnaryNode extends ExpressionNode{

    private final Token operator;
    @Child
    private ExpressionNode expression;

    public UnaryNode(Token operator, ExpressionNode expression){
        this.operator = operator;
        this.expression = expression;
    }

    @Override
    public int execute(VirtualFrame frame) {
        if (operator.type() == TokenType.MINUS){
            return -1*expression.execute(frame);
        } else {
            throw new RuntimeException("Unsupported expression");
        }
    }
}
