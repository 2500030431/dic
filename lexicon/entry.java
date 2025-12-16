package src.lexicon;

import java.util.ArrayList;
import java.util.List;

public class entry {

    public final String word;
    public int freq = 0;
    public List<String> samples = new ArrayList<>();

    public entry(String word) {
        this.word = word;
    }

    public void increment(String line, int limit) {
        freq++;
        if (samples.size() < limit) {
            samples.add(line);
        }
    }

    @Override
    public String toString() {
        return word + " (" + freq + ") " + samples;
    }
}