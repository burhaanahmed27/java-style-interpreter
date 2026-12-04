package interpreter.truffle;

import com.oracle.truffle.api.frame.Frame;
import com.oracle.truffle.api.frame.FrameDescriptor;
import com.oracle.truffle.api.frame.FrameSlotKind;
import interpreter.astNodes.Expression;
import interpreter.astNodes.Statement;
import java.util.HashMap;
import java.util.List;

public class ASTTranslator {

    FrameDescriptor.Builder descriptor;
    HashMap<String, Integer> nameToSlotMapping = new HashMap<>();

    public ASTTranslator(){
        this.descriptor = FrameDescriptor.newBuilder();
    }

    /*
    Translating AST Nodes to Truffle Statement Nodes
     */
    public StatementNode translateStatement(Statement statement){
        if (statement instanceof Statement.Print print) {
            return new PrintNode(translateExpression(print.expression()));
        }

        if (statement instanceof Statement.Let let) {
            int slot = descriptor.addSlot(FrameSlotKind.Int, let.name(), null);
            nameToSlotMapping.put(let.name(), slot);
            return new LetNode(slot, let.name(), translateExpression(let.initializer()));
        }

        throw new RuntimeException("Unsupported Statement type");
    }

    public StatementNode[] translateStatements(List<Statement> statements){
        StatementNode[] truffleStatements = new StatementNode[statements.size()];
        for (int i = 0; i < statements.size(); i++){
            truffleStatements[i] = translateStatement(statements.get(i));
        }
        return truffleStatements;
    }

    public FrameDescriptor getFrameDescriptor() {
        return descriptor.build();
    }

    /*
    Translating AST Nodes to Truffle Expression Nodes
     */
    public ExpressionNode translateExpression(Expression expression) {

        if (expression instanceof Expression.Literal literal) {
            return new LiteralNode(literal.value());
        }

        if (expression instanceof Expression.Unary unary){
            return new UnaryNode(unary.operator(), translateExpression(unary.right()));
        }

        if (expression instanceof Expression.Binary binary){
            return new BinaryNode(translateExpression(binary.left()), binary.operator(), translateExpression(binary.right()));
        }

        if (expression instanceof Expression.Grouping grouping){
            return translateExpression(grouping.expression());
        }

        if (expression instanceof Expression.Variable variable){
            int slotOfVariable = nameToSlotMapping.get(variable.name());
            return new VariableNode(slotOfVariable);
        }

        throw new RuntimeException("Unsupported expression");
    }
}