import java.io.IOException;

public final class Cli {
    public static void main(String[] args) throws IOException {
        AlpFile[] alpFiles = new ModelDefinitionFinder().getAll();

        AlpacaModel model = new AlpParser().parse(alpFiles[0].path());
        System.out.println(model.name());
    }
}