import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class NumDictionary extends DictionaryService{
    public NumDictionary(String filePath) {
        super(filePath);
        Pattern("[0-9]{5}");
    }
    public NumDictionary() {
        FilePath("dict_number.txt");
        Pattern("[0-9]{5}");
    }
}
