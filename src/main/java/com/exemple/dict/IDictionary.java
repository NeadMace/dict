package com.exemple.dict;
public interface IDictionary {
    public void readDictionaryFromFile(); //чтение из файла
    public void removeEntryByKey(String key); // удаление из словаря
    public String findTranslationByKey(String key); //поиск по словарю
    public void addEntry(String key, String value); // добавление в словарь
    public void saveDictionaryToFile(); // сохранение словаря в файл
    public void printDictionary(); // ывод словаря
}
