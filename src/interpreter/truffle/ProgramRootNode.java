package interpreter.truffle;

import com.oracle.truffle.api.frame.FrameDescriptor;
import com.oracle.truffle.api.frame.VirtualFrame;
import com.oracle.truffle.api.nodes.RootNode;
import interpreter.astNodes.Statement;
import java.util.List;

/*
The top level node that acts as the entry point for the interpreter
 */
public class ProgramRootNode extends RootNode {

    @Children StatementNode[] statementNodes;

    public ProgramRootNode(StatementNode[] statementNodes, FrameDescriptor frameDescriptor) {
        super(null, frameDescriptor); // supplying my own frame descriptor that's already made before execution
        this.statementNodes = statementNodes;
    }
    @Override
    public Object execute(VirtualFrame frame) {
        for (StatementNode statement : statementNodes) {
            statement.execute(frame);
        }
        return null;
    }
}
