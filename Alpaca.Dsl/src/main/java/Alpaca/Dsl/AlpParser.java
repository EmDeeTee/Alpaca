package Alpaca.Dsl;

import Alpaca.Model.AlpacaModel;
import Alpaca.Model.AlpFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class AlpParser implements IAlpParser {
    @Override
    public AlpacaModel parse(Path path) {
        String source;
        try {
            source = Files.readString(path);
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
        return parseSource(source, new AlpFile(path));
    }

    public AlpacaModel parseSource(String source, AlpFile alpFile) {
        List<Statement> statements = new Parser(source).parse();
        AlpState alpState = new AlpState();
        new Interpreter().execute(statements, alpState);
        return new AlpacaModel(alpState.asMap(), alpFile);
    }
}