package Alpaca.Dsl;

/**
 * A lexical token with its position in the source.
 *
 * @param type the kind of token
 * @param value the token value
 * @param line 1-based line number
 * @param column 1-based column number
 */
public record Token(TokenType type, String value, int line, int column) { }