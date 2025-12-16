package src.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import src.lexicon.entry;

public class CSVUtil {

    public static void writeDictionary(String file, Collection<entry> entries) {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (entry e : entries) {
                pw.println(
                        e.word + "," +
                        e.freq + "," +
                        String.join("delimiter.csv", e.samples)
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static Map<String, entry> readDictionary(String file) {
        Map<String, entry> map = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", 3);

                entry e = new entry(p[0]);
                e.freq = Integer.parseInt(p[1]);

                if (p.length == 3 && !p[2].isEmpty()) {
                    e.samples = Arrays.asList(p[2].split("\\|"));
                }

                map.put(p[0], e);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return map;
    }
}