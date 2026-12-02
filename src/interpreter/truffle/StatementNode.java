package interpreter.truffle;
import com.oracle.truffle.api.nodes.Node;
import com.oracle.truffle.api.frame.VirtualFrame;

public abstract class StatementNode extends Node {

    public abstract void execute(VirtualFrame frame);

}