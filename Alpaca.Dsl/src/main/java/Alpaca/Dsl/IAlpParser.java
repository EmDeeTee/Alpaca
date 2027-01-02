package Alpaca.Dsl;

import Alpaca.Model.AlpacaModel;

import java.nio.file.Path;

public interface IAlpParser {
    AlpacaModel parse(Path path);
}