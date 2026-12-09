package Five;

public class main5 {
    public static void main(String[] args) {
        HashTable table = new HashTable(4);

        CompanyAddress addr1 = new CompanyAddress("Россия", "Москва", "Тверская", "1");
        CompanyAddress addr2 = new CompanyAddress("Россия", "Санкт-Петербург", "Невский", "28");
        CompanyAddress addr3 = new CompanyAddress("Беларусь", "Минск", "Независимости", "15");
        CompanyAddress addr4 = new CompanyAddress("Казахстан", "Астана", "Абая", "10");
        CompanyAddress addr5 = new CompanyAddress("Россия", "Казань", "Баумана", "5");

        table.insert(addr1, "ООО 'Вектор'");
        table.insert(addr2, "АО 'Север'");
        table.insert(addr3, "ЗАО 'Звезда'");
        table.insert(addr4, "ТОО 'Восток'");
        table.insert(addr5, "ООО 'Казань-Строй'");

        System.out.println("=== Содержимое хэш-таблицы ===");
        table.printTable();

        System.out.println("\n=== Поиск элемента ===");
        String found = table.search(addr3);
        System.out.println("Найдено по адресу [" + addr3 + "]: " + (found != null ? found : "Не найдено"));

        System.out.println("\n=== Удаление элемента ===");
        table.delete(addr2);
        System.out.println("После удаления [" + addr2 + "]:");
        table.printTable();
    }
}
