package com.exemple.dict;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DictionaryService dictionaryService;
        Scanner scanner = new Scanner(System.in);
        dictionaryService = selectDict();
        dictionaryService.readDictionaryFromFile();
        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Просмотр словаря");
            System.out.println("2. Удалить запись по ключу");
            System.out.println("3. Поиск перевода по ключу");
            System.out.println("4. Добавить запись");
            System.out.println("5. Сохранить словарь в файл");
            System.out.println("6. Выбрать другой словарь");
            System.out.println("7. Выход");

            System.out.print("Введите свой выбор: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    dictionaryService.printDictionary();
                    break;
                case 2:
                    System.out.print("Введите ключ для удаления: ");
                    String keyToRemove = scanner.nextLine();
                    dictionaryService.removeEntryByKey(keyToRemove);
                    break;
                case 3:
                    System.out.print("Введите ключ, чтобы найти перевод: ");
                    String keyToFind = scanner.nextLine();
                    String translation = dictionaryService.findTranslationByKey(keyToFind);
                    if (translation != null) {
                        System.out.println("Перевод: " + translation);
                    } else {
                        System.out.println("Перевод не найден.");
                    }
                    break;
                case 4:
                    System.out.print("Введите ключ: ");
                    String keyToAdd = scanner.nextLine();
                    System.out.print("Введите значение: ");
                    String valueToAdd = scanner.nextLine();
                    dictionaryService.addEntry(keyToAdd, valueToAdd);
                    break;
                case 5:
                    dictionaryService.saveDictionaryToFile();
                    break;
                case 6:
                    dictionaryService = selectDict();
                    assert dictionaryService != null;
                    dictionaryService.readDictionaryFromFile();
                    break;
                case 7:
                    System.out.println("Выход...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Неверный выбор. Пожалуйста, введите число от 1 до 7.");
            }
        }
    }
    public static DictionaryService selectDict(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выбор:");
        System.out.println("1. Буквенный словарь");
        System.out.println("2. Численный словарь");
        String a = scanner.nextLine();
        System.out.print("Введите название файла(с расширением):");
        String filePath = scanner.nextLine();
        System.out.println("");
        switch (a) {
            case "1":
                SymbDictionary symbolDictionaryService = new SymbDictionary(filePath);
                return symbolDictionaryService;
            case "2":
                NumDictionary numDictionaryService = new NumDictionary(filePath);
                return numDictionaryService;
        }
        return null;
    }
}