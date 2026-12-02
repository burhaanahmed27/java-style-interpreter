package interpreter.truffle;
import interpreter.astNodes.Expression;

public class ASTTranslator {

    int counter = 0;

    /*
    Translating AST Nodes to Truffle Nodes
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
            translateExpression(grouping.expression());
        }

        if (expression instanceof Expression.Variable){
            counter = counter + 1;
            return new VariableNode(counter-1);
        }

        throw new RuntimeException("Unsupported expression");
    }
}