package Alpaca.Dsl;

import java.util.List;

public final class Interpreter {
    public void execute(List<Statement> statements, AlpState alpState) {
        for (Statement statement : statements) {
            switch (statement) {
                case SetStatement set -> alpState.set(set.name(), set.value());
            }
        }
    }
}