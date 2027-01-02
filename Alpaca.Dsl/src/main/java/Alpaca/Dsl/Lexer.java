package Alpaca.Dsl;

import java.util.ArrayList;
import java.util.List;

/**
 * Turns source lines into a token stream. Whitespace and '#' comments (to end of
 * line) are skipped; everything else is either a word (letters, digits and
 * underscores in any order — always a plain string) or a single punctuation
 * character. An EOF token terminates the stream.
 */
public final class Lexer {

    public List<Token> tokenize(String[] lines) {
        List<Token> tokens = new ArrayList<>();
        for (int i = 0; i < lines.length; i++) {
            int line = i + 1;
            String text = lines[i];
            int index = 0;
            while (index < text.length()) {
                char c = text.charAt(index);
                if (Character.isWhitespace(c)) {
                    index++;
                } else if (c == '#') {
                    break;
                } else {
                    int start = index;
                    while (index < text.length() && isWordChar(text.charAt(index))) {
                        index++;
                    }
                    tokens.add(new Token(TokenType.IDENTIFIER, text.substring(start, index), line, start + 1));
                    index++;
                }
            }
        }
        tokens.add(new Token(TokenType.EOF, "", lines.length + 1, 1));
        return List.copyOf(tokens);
    }

    private static boolean isWordChar(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }
}