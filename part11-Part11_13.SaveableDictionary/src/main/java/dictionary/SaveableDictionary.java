
package dictionary;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Scanner;

public class SaveableDictionary {

    private String file;
    private HashMap<String, String> dictionary;

    public SaveableDictionary() {
        this.dictionary = new HashMap<>();
    }

    public SaveableDictionary(String file) {
        this();
        this.file = file;
    }

    public boolean load() {
        try (Scanner fileReader = new Scanner(Paths.get(this.file))) {

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(":");

                add(parts[0], parts[1]);
            }

            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public boolean save() {
        try (PrintWriter writer = new PrintWriter(this.file)) {

            for (String word : this.dictionary.keySet()) {
                String translation = this.dictionary.get(word);

                if (word.compareTo(translation) < 0) {
                    writer.println(word + ":" + translation);
                }
            }

            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public void add(String words, String translation) {
        if (dictionary.containsKey(words)) {
            return;
        }

        dictionary.put(words, translation);
        dictionary.put(translation, words);
    }

    public String translate(String word) {
        return this.dictionary.get(word);
    }

    public void delete(String word) {
        String translation = this.dictionary.remove(word);

        if (translation != null) {
            this.dictionary.remove(translation);
        }
    }
}
