package src;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import src.lexicon.entry;
import src.lexicon.InMemoryLexicon;
import src.lexicon.lexiconstore;
import src.thesaurus.Thesaurus;
import src.tokenizer.SimpleTokenizer;
import src.tokenizer.Tokenizer;
import src.util.LoggerUtil;

public class Main {

    private static final int SAMPLE_LIMIT = 3;

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Commands:");
            System.out.println(" index <corpus_dir>");
            System.out.println(" lookup <word>");
            System.out.println(" synonyms <word>");
            System.out.println(" export");
            return;
        }

        try {
            LoggerUtil.log("Command: " + String.join(" ", args));

            lexiconstore store = new InMemoryLexicon();
            Tokenizer tokenizer = new SimpleTokenizer();
            Thesaurus thesaurus = new Thesaurus();

            switch (args[0].toLowerCase()) {

                case "index":
                    if (args.length < 2) {
                        System.out.println("Error: corpus directory missing.");
                        return;
                    }
                    indexCorpus(args[1], store, tokenizer);
                    break;

                case "lookup":
                    if (args.length < 2) {
                        System.out.println("Error: word missing.");
                        return;
                    }
                    store.load();
                    entry entry = store.lookup(args[1]);
                    System.out.println(entry != null ? entry : "Word not found");
                    break;

                case "synonyms":
                    if (args.length < 2) {
                        System.out.println("Error: word missing.");
                        return;
                    }
                    thesaurus.load("synonyms.csv");
                    System.out.println(thesaurus.getSynonyms(args[1]));
                    break;

                case "export":
                    store.load();
                    thesaurus.load("synonyms.csv");
                    store.exportDictionary("dictionary.csv");
                    thesaurus.export("thesaurus.csv");
                    System.out.println("Export completed.");
                    break;

                default:
                    System.out.println("Unknown command: " + args[0]);
                    LoggerUtil.log("Unknown command: " + args[0]);
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void indexCorpus(String dir, lexiconstore store, Tokenizer tokenizer)
            throws IOException {

        Files.walk(Paths.get(dir))
                .filter(p -> p.toString().endsWith(".txt"))
                .forEach(path -> {
                    try (BufferedReader br = Files.newBufferedReader(path)) {
                        String line;
                        while ((line = br.readLine()) != null) {
                            for (String token : tokenizer.tokenize(line)) {
                                store.add(token, line, SAMPLE_LIMIT);
                            }
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

        store.save();
        System.out.println("Indexing completed. dictionary.csv created.");
    }
}

