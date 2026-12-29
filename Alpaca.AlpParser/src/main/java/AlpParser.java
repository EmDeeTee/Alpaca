import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public final class AlpParser implements IAlpParser {
    Map<String, String> properties = new HashMap<>();

    @Override
    public AlpacaModel parse(Path path) {
        List<String> lines;
        try {
            lines = Files.readAllLines(path);
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }

        evaluateProperties(lines.stream());

        System.out.println(properties);
        return new AlpacaModel(properties, new AlpFile(path));
    }

    private void evaluateProperties(Stream<String> content) {
        content.forEach(line -> {
            if (line.startsWith("SET")) {
                String[] parts = line.split("\\s+", 3);

                String name = parts[1];
                String value = parts[2];

                properties.put(name, value);
            }
        });
    }
}