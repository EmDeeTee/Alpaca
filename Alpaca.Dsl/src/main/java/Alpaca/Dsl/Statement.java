package Alpaca.Dsl;

public sealed interface Statement permits SetStatement {
    int line();
}