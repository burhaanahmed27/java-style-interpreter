package interpreter.astNodes;
import interpreter.lexer.Token;

public sealed interface Expression
        permits Expression.Literal, Expression.Binary,
        Expression.Unary, Expression.Variable, Expression.Grouping {

    // A number like 10
    record Literal(int value) implements Expression {}

    // Binary operation like addition
    record Binary(
            Expression left,
            Token operator,
            Expression right
    ) implements Expression {}

    // Unary operation like -5
    record Unary(
            Token operator,
            Expression right
    ) implements Expression {}

    // Variable reference
    record Variable(String name) implements Expression {}

    // Parenthesised expression
    record Grouping(Expression expression) implements Expression {}
}

