package interpreter.lexer;

public record Token(
        TokenType type,
        String lexeme, // the entire source code
        int position // the index that the token begins at
) {}
