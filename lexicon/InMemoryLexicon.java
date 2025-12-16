package src.lexicon;

import java.util.LinkedHashMap;
import java.util.Map;

import src.lexicon.lexiconstore;
import src.util.CSVUtil;

public class InMemoryLexicon extends lexiconstore {

    private Map<String, entry> map = new LinkedHashMap<>();

    @Override
    public void add(String word, String line, int limit) {
        map.putIfAbsent(word, new entry(word));
        map.get(word).increment(line, limit);
    }

    @Override
    public entry lookup(String word) {
        return map.get(word);
    }

    @Override
    public void save() {
        CSVUtil.writeDictionary("dictionary.csv", map.values());
    }

    @Override
    public void load() {
        map = CSVUtil.readDictionary("dictionary.csv");
    }

    @Override
    public void exportDictionary(String file) {
        CSVUtil.writeDictionary(file, map.values());
    }
}
