package interpreter.truffle;

import com.oracle.truffle.api.frame.VirtualFrame;

public class LetNode extends StatementNode{

    int slot;
    String name;
    @Child ExpressionNode expression;

    public LetNode(int slot, String name, ExpressionNode expression){
        this.slot = slot;
        this.name = name;
        this.expression = expression;
    }

    @Override
    public void execute(VirtualFrame frame) {
        int value = expression.execute(frame);
        frame.setInt(slot, value);
    }
}
