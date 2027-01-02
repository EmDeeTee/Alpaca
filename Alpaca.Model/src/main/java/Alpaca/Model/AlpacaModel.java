package Alpaca.Model;

import java.util.Map;

public record AlpacaModel(Map<String, String> properties, AlpFile alpFile) {
    public String name() {
        return properties().getOrDefault("MODEL_NAME", alpFile.path().getParent().getFileName().toString());
    }
}
