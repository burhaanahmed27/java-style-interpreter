package interpreter.truffle;
import com.oracle.truffle.api.frame.VirtualFrame;

public class LiteralNode extends ExpressionNode {

    private final int value;

    public LiteralNode(int value) {
        this.value = value;
    }

    @Override
    public int execute(VirtualFrame frame) {
        return value;
    }
}