package interpreter.lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private final String source; // entire source code
    private final List<Token> tokens = new ArrayList<>();

    private int start = 0; // index where the token currently being scanned begins
    private int current = 0; // index of the next character to examine

    public Lexer(String source) {
        this.source = source;
    }

    /* Main Entry Point. Scans through the source code and creates all the tokens */
    public List<Token> scanTokens() {
        while (!isAtEnd()) {
            start = current; // next token begins at out current position
            scanToken();
        }

        tokens.add(new Token(TokenType.EOF, "", current));
        return tokens;
    }

    /* Consumes the next character and determines what type of character we're dealing with */
    private void scanToken() {
        char c = advance();

        // Single character tokens
        switch (c) {
            case '+' -> addToken(TokenType.PLUS);
            case '-' -> addToken(TokenType.MINUS);
            case '*' -> addToken(TokenType.STAR);
            case '/' -> addToken(TokenType.SLASH);
            case '=' -> addToken(TokenType.EQUAL);
            case ';' -> addToken(TokenType.SEMICOLON);
            case '(' -> addToken(TokenType.LEFT_PAREN);
            case ')' -> addToken(TokenType.RIGHT_PAREN);

            case ' ', '\r', '\t', '\n' -> {
                // Ignore whitespace
            }


            default -> {
                if (isDigit(c)) {
                    // Call number() because the number could have multiple digits
                    number();
                } else if (isAlpha(c)) {
                    // Call identifier() because it could be a keyword or an identifier
                    identifier();
                } else {
                    throw new RuntimeException(
                            "Unexpected character: " + c
                    );
                }
            }
        }
    }

    /* Continues consuming numbers until the digit ends, then creates a NUMBER token */
    private void number() {
        while (isDigit(peek())) {
            advance();
        }

        addToken(TokenType.NUMBER);
    }

    /* Determines whether it's a keyword (LET, PRINT), or an identifier */
    private void identifier() {
        while (isAlphaNumeric(peek())) {
            advance();
        }

        String text = source.substring(start, current); // abstracting the token's text

        TokenType type = switch (text) {
            case "let" -> TokenType.LET;
            case "print" -> TokenType.PRINT;
            default -> TokenType.IDENTIFIER;
        };

        addToken(type);
    }

    /* Extracts the text between start and current, then creates the token */
    private void addToken(TokenType type) {
        String text = source.substring(start, current);
        tokens.add(new Token(type, text, start));
    }

    /* Return the character at current, then increments current by 1 */
    private char advance() {
        return source.charAt(current++);
    }

    /* Returns the character at current without advancing */
    private char peek() {
        if (isAtEnd()) return '\0';
        return source.charAt(current);
    }

    private boolean isAtEnd() {
        return current >= source.length();
    }
    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }
    private boolean isAlpha(char c) {
        return (c >= 'a' && c <= 'z')
                || (c >= 'A' && c <= 'Z')
                || c == '_';
    }
    // letter, digit, underscore
    private boolean isAlphaNumeric(char c) {
        return isAlpha(c) || isDigit(c);
    }
}
