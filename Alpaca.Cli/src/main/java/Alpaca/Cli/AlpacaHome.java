package Alpaca.Cli;

import java.nio.file.Path;

public final class AlpacaHome {
    public static Path getHomePath() {
        String home = System.getenv("ALPACA_HOME");
        return home == null ? Path.of(System.getProperty("user.home")).resolve("alpaca") : Path.of(home).resolve("alpaca");
    }
}
