package Alpaca.Dsl;

public final class AlpDslException extends RuntimeException {

    private final AlpError diagnostic;

    public AlpDslException(AlpError diagnostic) {
        super(diagnostic.toString());
        this.diagnostic = diagnostic;
    }

    public AlpError diagnostic() {
        return diagnostic;
    }
}