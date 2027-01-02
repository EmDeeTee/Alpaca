package Alpaca.Dsl;

/**
 * SET {name} {value} -> binds a name to a string value.
 *
 * @param name the name being set
 * @param value the value string
 */
public record SetStatement(int line, String name, String value) implements Statement { }