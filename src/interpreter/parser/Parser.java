package interpreter.parser;
import interpreter.astNodes.Statement;
import interpreter.lexer.Token;
import interpreter.astNodes.Expression;
import interpreter.lexer.TokenType;

import java.util.ArrayList;
import java.util.List;

/* List<Tokens> -> AST */
public class Parser {

    private final List<Token> tokens;
    private int current = 0; // index of the next token

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    /*
     * Constructs the AST representation of the entire program.
     * Repeatedly calls statement() until all tokens have been consumed.
     * Returns a list of statement nodes, each containing its own subtree.
     * Each statement has its own AST!!
     */
    public List<Statement> parse() {
        List<Statement> statements = new ArrayList<>();

        while (!isAtEnd()) {
            statements.add(statement());
        }

        return statements;
    }

    /*
     * Constructs an AST node for an individual statement.
     * Currently supports variable declarations and print statements.
     *
     * Delegates to expression() to construct the expression subtree,
     * then connects it to the corresponding statement node
     *
     * let x = 5 + 2;
     *
     *           Statement.Let
     *            /         \
     *       name = "x"    Binary(+)
     *                     /       \
     *              Literal(5)    Literal(2)
     *
     * print(x + 10);
     *
     *           Statement.Print
     *                  |
     *              Binary(+)
     *              /       \
     *       Variable(x)   Literal(10)
     *
     */
    private Statement statement() {
        if (match(TokenType.LET)) {                         // if it's a LET
            Token name = consume(TokenType.IDENTIFIER);     // get the IDENTIFIER part of the token
            consume(TokenType.EQUAL);                       // consume the EQUAL part of the token
            Expression initializer = expression();          // Construct the AST for the expression being assigned
            consume(TokenType.SEMICOLON);                   // consume the semi-colon

            return new Statement.Let(name.lexeme(), initializer); // creates a Let node containing the variable name and expression subtree

        }

        if (match(TokenType.PRINT)) {
            consume(TokenType.LEFT_PAREN);
            Expression value = expression();
            consume(TokenType.RIGHT_PAREN);
            consume(TokenType.SEMICOLON);

            return new Statement.Print(value);
        }

        throw new RuntimeException(
                "Expected statement at " + peek().position()
        );
    }

    /*
    Constructs AST nodes for addition and subtraction.
    */
    private Expression expression() {
        Expression expr = term(); // consumes a number and creates an Expression.Literal node

        while (match(TokenType.PLUS, TokenType.MINUS)) { //
            Token operator = previous();
            Expression right = term();
            expr = new Expression.Binary(expr, operator, right);
        }

        return expr;
    }

    /*
    Constructs AST nodes for multiplication and division.
                         Binary(*)
                        /        \
         expr = Literal(5)        right = Literal(2)


     */
    private Expression term() {
        Expression expr = unary(); // Constructs the left operand's AST

        while (match(TokenType.STAR, TokenType.SLASH)) {
            Token operator = previous(); // storing the multiplication/division sign
            Expression right = unary(); // Constructs the right operand's AST
            // connects both operands into a new Binary Node
            expr = new Expression.Binary(expr, operator, right);
        }

        return expr;
    }

    /*
    Constructs AST nodes for negation, e.g. -5. Otherwise, it delegates to primary() and returns whatever that makes
    Firstly matches the MINUS token, stores that in operator
    Then right = unary() is a recursive call in case we have multiple negatives --5
    Then we create a Unary Node

    Unary(-)
           \ right
           Literal(5)

     */
    private Expression unary() {
        if (match(TokenType.MINUS)) {
            Token operator = previous();
            Expression right = unary();
            return new Expression.Unary(operator, right);
        }

        return primary();
    }

    /*
     * Constructs AST nodes for numbers, variables and parenthesised expressions.
     *
     * Numbers and variables are individual leaf nodes.
     * Parenthesised expressions delegate back to expression() to construct the inner subtree.
     */
    private Expression primary() {
        if (match(TokenType.NUMBER)) {
            return new Expression.Literal(
                    Integer.parseInt(previous().lexeme())
            );
        }

        if (match(TokenType.IDENTIFIER)) {
            return new Expression.Variable(previous().lexeme());
        }

        if (match(TokenType.LEFT_PAREN)) {
            Expression expr = expression();
            consume(TokenType.RIGHT_PAREN);
            return new Expression.Grouping(expr);
        }

        throw new RuntimeException(
                "Expected expression at " + peek().position()
        );
    }

    /*
    Checks whether the current token matches any of the supplied types.
    If so, consumes it and returns true.
     */
    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance();
                return true;
            }
        }
        return false;
    }

    /*
    Compares the current token to a tokenType and consumes it if they match.
    Throws exception if it doesn't match
     */
    private Token consume(TokenType type) {
        if (check(type)) return advance();

        throw new RuntimeException(
                "Expected " + type + " at " + peek().position()
        );
    }

    private boolean check(TokenType type) {
        return peek().type() == type;
    }

    /*
    Increments current and returns the token we've just consumed
     */
    private Token advance() {
        if (!isAtEnd()) current++;
        return previous();
    }

    private boolean isAtEnd() {
        return peek().type() == TokenType.EOF;
    }

    private Token peek() {
        return tokens.get(current);
    }

    private Token previous() {
        return tokens.get(current - 1);
    }
}
