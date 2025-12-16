package src.lexicon;
public abstract class lexiconstore {
public abstract void add(String word, String line, int sampleLimit);
public abstract entry lookup(String word);
public abstract void save();
public abstract void load();
public abstract void exportDictionary(String file);
}
