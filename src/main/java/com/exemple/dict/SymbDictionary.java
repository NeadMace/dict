package com.exemple.dict;
public class SymbDictionary extends DictionaryService{
    public SymbDictionary(String filePath) {
        super(filePath);
        Pattern("[a-zA-Z]{4}");
    }
    public SymbDictionary() {
        FilePath("dict.txt");
        Pattern("[a-zA-Z]{4}");
    }
}
