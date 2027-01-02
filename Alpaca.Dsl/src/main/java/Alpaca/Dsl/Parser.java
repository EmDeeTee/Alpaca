package Alpaca.Dsl;

import java.util.ArrayList;
import java.util.List;

public final class Parser {
    private final String[] lines;
    private final List<Token> tokens;
    private int position;

    public Parser(String source) {
        this.lines = source.split("\r\n|\r|\n", -1);
        this.tokens = new Lexer().tokenize(lines);
        this.position = 0;
    }

    private static AlpDslException error(int line, int column, ParserErrorCode code, String message) {
        return new AlpDslException(new AlpError(line, column, code, message));
    }

    public List<Statement> parse() {
        List<Statement> statements = new ArrayList<>();
        while (current().type() != TokenType.EOF) {
            statements.add(parseStatement());
        }
        return List.copyOf(statements);
    }

    private Statement parseStatement() {
        Token keywordToken = current();
        if (keywordToken.type() != TokenType.IDENTIFIER) {
            throw error(keywordToken.line(), keywordToken.column(), ParserErrorCode.UNEXPECTED_TOKEN, "Expected an instruction but found '" + keywordToken.value() + "'");
        }
        switch (keywordToken.value()) {
            case "SET" -> {
                advance();
                return parseSet(keywordToken);
            }
            default ->
                    throw error(keywordToken.line(), keywordToken.column(), ParserErrorCode.UNKNOWN_INSTRUCTION, "Unknown instruction '" + keywordToken.value() + "'");
        }
    }

    private SetStatement parseSet(Token keywordToken) {
        Token nameToken = current();
        if (nameToken.type() != TokenType.IDENTIFIER) {
            throw error(keywordToken.line(), keywordToken.column(), ParserErrorCode.MISSING_ARGUMENT, "SET requires a name and a value");
        }
        advance();

        String value = getRestOfLineAfter(nameToken);
        if (value.isEmpty()) {
            throw error(keywordToken.line(), nameToken.column() + nameToken.value().length(), ParserErrorCode.MISSING_ARGUMENT, "SET requires a value for '" + nameToken.value() + "'");
        }
        skipRestOfLine(nameToken.line());
        return new SetStatement(keywordToken.line(), nameToken.value(), value);
    }

    // Inline comment aware
    private String getRestOfLineAfter(Token token) {
        String line = lines[token.line() - 1];
        int start = token.column() - 1 + token.value().length();
        String rest = line.substring(start);
        int commentIndex = rest.indexOf('#');
        if (commentIndex >= 0) {
            rest = rest.substring(0, commentIndex);
        }
        return rest.strip();
    }

    private void skipRestOfLine(int line) {
        while (position < tokens.size() && tokens.get(position).line() == line) {
            advance();
        }
    }

    private Token current() {
        return tokens.get(position);
    }

    private void advance() {
        position++;
    }
}