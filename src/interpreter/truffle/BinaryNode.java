package interpreter.truffle;

import com.oracle.truffle.api.frame.VirtualFrame;
import interpreter.lexer.Token;

public class BinaryNode extends ExpressionNode {

    @Child
    private ExpressionNode left;

    private Token operator;

    @Child
    private ExpressionNode right; 

    public BinaryNode(ExpressionNode left, Token operator, ExpressionNode right){
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public int execute(VirtualFrame frame) {
        return switch (operator.type()) {
            case PLUS -> left.execute(frame) + right.execute(frame);
            case MINUS -> left.execute(frame) - right.execute(frame);
            case STAR -> left.execute(frame) * right.execute(frame);
            case SLASH -> left.execute(frame)/right.execute(frame);
            default -> throw new RuntimeException("Unsupported operator");
        };
    }
}
