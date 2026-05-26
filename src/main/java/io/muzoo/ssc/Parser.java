package io.muzoo.ssc;

public class Parser {

    public ParsedInput parse(String line){
        String[] parts = line.trim().split("\\s+", 2);
        String verb = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1] : "";
        return new ParsedInput(verb, args);
    }
}
