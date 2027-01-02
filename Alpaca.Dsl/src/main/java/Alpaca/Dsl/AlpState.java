package Alpaca.Dsl;

import java.util.HashMap;
import java.util.Map;

/** Execution state: named string values produced by the instructions so far. */
public final class AlpState {

    private final Map<String, String> properties = new HashMap<>();

    public void set(String name, String value) {
        properties.put(name, value);
    }

    public String get(String name) {
        return properties.get(name);
    }

    public Map<String, String> asMap() {
        return Map.copyOf(properties);
    }
}