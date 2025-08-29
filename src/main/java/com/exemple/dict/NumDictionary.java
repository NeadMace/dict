package com.exemple.dict;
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
