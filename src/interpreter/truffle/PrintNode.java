package interpreter.truffle;

import com.oracle.truffle.api.frame.VirtualFrame;

public class PrintNode extends StatementNode{

    @Child ExpressionNode expression;

    public PrintNode(ExpressionNode expression){
        this.expression = expression;
    }

    @Override
    public void execute(VirtualFrame frame){
        System.out.println(expression.execute(frame));
    }
    
}
