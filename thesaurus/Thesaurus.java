package src.thesaurus;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Thesaurus {

    private Map<String, Set<String>> map = new HashMap<>();

    public void load(String file) throws CorruptSynonymRowException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 2) {
                    throw new CorruptSynonymRowException(line);
                }
                add(parts[0].trim(), parts[1].trim());
            }
        } catch (CorruptSynonymRowException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void add(String a, String b) {
        map.putIfAbsent(a, new HashSet<>());
        map.putIfAbsent(b, new HashSet<>());
        map.get(a).add(b);
        map.get(b).add(a);
    }

    public Set<String> getSynonyms(String word) {
        return map.getOrDefault(word, Set.of());
    }

    public void export(String file) {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (Map.Entry<String, Set<String>> e : map.entrySet()) {
                pw.println(e.getKey() + "," + String.join("|", e.getValue()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

