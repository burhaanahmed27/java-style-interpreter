package interpreter.lexer;

public enum TokenType {
    // Single character tokens
    PLUS, MINUS, STAR, SLASH,
    EQUAL, SEMICOLON,
    LEFT_PAREN, RIGHT_PAREN,

    // Literals and identifiers
    NUMBER, IDENTIFIER,

    // Keywords
    LET, PRINT,

    EOF
}
