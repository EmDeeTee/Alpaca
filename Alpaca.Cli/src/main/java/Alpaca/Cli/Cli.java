package Alpaca.Cli;

import Alpaca.Dsl.AlpDslException;
import Alpaca.Dsl.AlpParser;
import Alpaca.Model.AlpFile;
import Alpaca.Model.AlpacaModel;

import java.io.IOException;

public final class Cli {
    public static void main(String[] args) throws IOException {
        AlpFile[] alpFiles = new ModelDefinitionFinder().getAll();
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