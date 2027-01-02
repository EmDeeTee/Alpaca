package Alpaca.Cli;

import Alpaca.Dsl.AlpDslException;
import Alpaca.Dsl.AlpParser;
import Alpaca.Model.AlpFile;
import Alpaca.Model.AlpacaModel;

import java.io.IOException;
import java.nio.file.Path;

public final class Cli {
    public static void main(String[] args) throws IOException {
        Path alpacaHome = AlpacaHome.getHomePath();
        System.out.printf("ALPACA_HOME: %s%n", alpacaHome);

        AlpFile[] alpFiles = new ModelDefinitionFinder(alpacaHome).getAll();
        if (alpFiles.length == 0) {
            System.err.println("No .alp model files found.");
            System.exit(1);
        }

        AlpFile alpFile = alpFiles[0];
        try {
            AlpacaModel model = new AlpParser().parse(alpFile.path());
            System.out.println(model.name());
        } catch (AlpDslException e) {
            System.err.println(alpFile.path().getFileName() + ":" + e.diagnostic());
            System.exit(1);
        }
    }
}