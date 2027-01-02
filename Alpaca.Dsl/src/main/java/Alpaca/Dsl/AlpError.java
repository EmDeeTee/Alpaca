package Alpaca.Dsl;

public record AlpError(int line, int column, ParserErrorCode code, String message) {
    @Override
    public String toString() {
        return line + ":" + column + ": [" + code + "] " + message;
    }
}