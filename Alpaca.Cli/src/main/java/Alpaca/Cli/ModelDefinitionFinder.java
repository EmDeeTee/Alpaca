package Alpaca.Cli;

import Alpaca.Model.AlpFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public final class ModelDefinitionFinder {
    private final Path homePath;

    public ModelDefinitionFinder() {
        this(Path.of(System.getProperty("user.home")));
    }

    public ModelDefinitionFinder(Path homePath) {
        this.homePath = homePath;
    }

    public AlpFile[] getAll() throws IOException {
        Path modelsPath = homePath.resolve("alpaca").resolve("models");

        try (Stream<Path> paths = Files.walk(modelsPath)) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".alp"))
                    .sorted()
                    .map(AlpFile::new)
                    .toArray(AlpFile[]::new);
        }

    }
}
