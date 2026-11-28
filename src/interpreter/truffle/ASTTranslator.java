package interpreter.truffle;
import interpreter.astNodes.Expression;

public class ASTTranslator {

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

        throw new RuntimeException("Unsupported expression");
    }
}