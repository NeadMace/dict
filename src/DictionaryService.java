import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public abstract class DictionaryService implements IDictionary {
    private boolean symbDictionary = false;
    private boolean numberDictionary = false;
    public Map<String, String> Dictionary;
    private String filePath;
    private String pattern;

    public DictionaryService() { // Он нужен, чтобы наследники могли использовать super() по умолчанию.
                                 // Но тут по сути он не нужен.Эт на будущее.
    }

    public void setNumberDictionary(boolean numberDictionary) {
        this.numberDictionary = numberDictionary;
    }

    public void setSymbDictionary(boolean symbDictionary) {
        this.symbDictionary = symbDictionary;
    }

    //String numberPattern = "[0-9]{5}";
    public void FilePath(String filePath){
        this.filePath = filePath;
    }
    public void Pattern(String pattern){
        this.pattern = pattern;
    }
    public DictionaryService(String filePath) {
        this.filePath = filePath;
        this.Dictionary = new HashMap<>();
    }

    private boolean isValidEntry(String[] parts, String pattern) {
    return parts.length == 2
            && StringUtils.isNotBlank(parts[0])
            && StringUtils.isNotBlank(parts[1])
            && parts[0].matches(pattern);
    }

    public void readDictionaryFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (StringUtils.isNotBlank(line)) { 
                    String[] parts = line.split(" : ");
                    if (isValidEntry(parts, pattern)) {
                        Dictionary.put(parts[0].trim(), parts[1].trim());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения словаря из файла: " + e.getMessage());
        }
    }

    public void removeEntryByKey(String key) {
        Dictionary.remove(key);
    }

    public String findTranslationByKey(String key) {
        return Dictionary.get(key);
    }

    public void addEntry(String key, String value) {
        if(key.matches(pattern)) {
            Dictionary.put(key, value);
        }
    }

    public void saveDictionaryToFile() {
        try (FileWriter writer = new FileWriter(filePath)) {
            for (Map.Entry<String, String> entry : Dictionary.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении словаря в файл: " + e.getMessage());
        }
    }
    public void printDictionary() {
        if (Dictionary.isEmpty()) {
            System.out.println("Словарь пуст.");
            return;
        }

        for (Map.Entry<String, String> entry : Dictionary.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
    public void changePath(String newPath){
        Dictionary = null;
        filePath = newPath;
        readDictionaryFromFile();
    }
}
