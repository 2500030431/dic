package src.thesaurus;

public class CorruptSynonymRowException extends Exception {

    public CorruptSynonymRowException(String row) {
        super("Invalid synonym row: " + row);
    }
}

