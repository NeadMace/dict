import org.apache.commons.lang3.StringUtils;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        DictionaryService dictionaryService = selectDict();
        dictionaryService.readDictionaryFromFile();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 : dictionaryService.printDictionary();
                case 2 : handleRemoveEntry(dictionaryService, scanner);
                case 3 : handleFindTranslation(dictionaryService, scanner);
                case 4 : handleAddEntry(dictionaryService, scanner);
                case 5 : dictionaryService.saveDictionaryToFile();
                case 6 : {
                    dictionaryService = selectDict();
                    if (dictionaryService != null) {
                        dictionaryService.readDictionaryFromFile();
                    }
                }
                case 7 : {
                    System.out.println("Выход...");
                    System.exit(0);
                }
                default : System.out.println("Неверный выбор. Введите число от 1 до 7.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nМеню:");
        System.out.println("1. Просмотр словаря");
        System.out.println("2. Удалить запись по ключу");
        System.out.println("3. Поиск перевода по ключу");
        System.out.println("4. Добавить запись");
        System.out.println("5. Сохранить словарь в файл");
        System.out.println("6. Выбрать другой словарь");
        System.out.println("7. Выход");
        System.out.print("Введите свой выбор: ");
    }

    private static void handleRemoveEntry(DictionaryService dictionaryService, Scanner scanner) {
        System.out.print("Введите ключ для удаления: ");
        String keyToRemove = scanner.nextLine();
        if (StringUtils.isNotBlank(keyToRemove)) {
            dictionaryService.removeEntryByKey(keyToRemove);
        } else {
            System.out.println("Ключ не может быть пустым.");
        }
    }

    private static void handleFindTranslation(DictionaryService dictionaryService, Scanner scanner) {
        System.out.print("Введите ключ, чтобы найти перевод: ");
        String keyToFind = scanner.nextLine();
        if (StringUtils.isNotBlank(keyToFind)) {
            String translation = dictionaryService.findTranslationByKey(keyToFind);
            System.out.println(translation != null ? "Перевод: " + translation : "Перевод не найден.");
        } else {
            System.out.println("Ключ не может быть пустым.");
        }
    }

    private static void handleAddEntry(DictionaryService dictionaryService, Scanner scanner) {
        System.out.print("Введите ключ: ");
        String keyToAdd = scanner.nextLine();
        System.out.print("Введите значение: ");
        String valueToAdd = scanner.nextLine();

        if (StringUtils.isNotBlank(keyToAdd) && StringUtils.isNotBlank(valueToAdd)) {
            dictionaryService.addEntry(keyToAdd, valueToAdd);
        } else {
            System.out.println("Ключ и значение не могут быть пустыми.");
        }
    }

    public static DictionaryService selectDict() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выбор:");
        System.out.println("1. Буквенный словарь");
        System.out.println("2. Численный словарь");

        String choice = scanner.nextLine();

        System.out.print("Введите название файла (с расширением): ");
        String filePath = scanner.nextLine();

        if (StringUtils.isBlank(filePath)) {
            System.out.println("Файл не может быть пустым.");
            return null;
        }

        return switch (choice) {
            case "1" -> new SymbDictionary(filePath);
            case "2" -> new NumDictionary(filePath);
            default -> {
                System.out.println("Некорректный выбор.");
                yield null;
            }
        };
    }
}
