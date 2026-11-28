package interpreter.truffle;
import com.oracle.truffle.api.nodes.Node;
import com.oracle.truffle.api.frame.VirtualFrame;

public abstract class ExpressionNode extends Node {

    public abstract int execute(VirtualFrame frame);

}