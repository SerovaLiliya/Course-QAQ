import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Lesson_3 {

    // 1. Класс Товар (Product)
    public static class Product {
        private String name;
        private LocalDate productionDate;
        private String manufacturer;
        private String countryOfOrigin;
        private double price;
        private boolean isBooked;

        public Product(String name, String productionDateStr, String manufacturer,
                       String countryOfOrigin, double price, boolean isBooked) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            this.name = name;
            this.productionDate = LocalDate.parse(productionDateStr, formatter);
            this.manufacturer = manufacturer;
            this.countryOfOrigin = countryOfOrigin;
            this.price = price;
            this.isBooked = isBooked;
        }

        public void printInfo() {
            System.out.println("Название: " + name);
            System.out.println("Дата производства: " + productionDate);
            System.out.println("Производитель: " + manufacturer);
            System.out.println("Страна происхождения: " + countryOfOrigin);
            System.out.println("Цена: " + price + " руб.");
            System.out.println("Забронирован: " + (isBooked ? "Да" : "Нет"));
            System.out.println("-----------------------------------");
        }
    }

    // 3. Класс Park с внутренним классом Attraction
    public static class Park {

        public static class Attraction {
            private String name;
            private LocalTime openingTime;
            private LocalTime closingTime;
            private double price;

            public Attraction(String name, String openingTimeStr, String closingTimeStr, double price) {
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                this.name = name;
                this.openingTime = LocalTime.parse(openingTimeStr, timeFormatter);
                this.closingTime = LocalTime.parse(closingTimeStr, timeFormatter);
                this.price = price;
            }

            public void printInfo() {
                System.out.println("Аттракцион: " + name);
                System.out.println("Время работы: " + openingTime + " - " + closingTime);
                System.out.println("Стоимость: " + price + " руб.");
                System.out.println("-----------------------------------");
            }
        }
    }

    // Метод main — запуск программы
    public static void main(String[] args) {

        // 2. Массив из 5 товаров
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 55999, true);
        productsArray[1] = new Product("iPhone 17 Pro", "15.03.2025", "Apple Inc.", "USA", 89999, false);
        productsArray[2] = new Product("Xiaomi Mi 14", "20.04.2025", "Xiaomi Ltd.", "China", 44999, true);
        productsArray[3] = new Product("Sony WH-1000XM6", "10.01.2025", "Sony", "Japan", 29999, false);
        productsArray[4] = new Product("HP Spectre x360", "05.05.2025", "HP", "USA", 109999, true);

        System.out.println("=== Список товаров ===");
        for (int i = 0; i < productsArray.length; i++) {
            System.out.println("Товар #" + (i + 1));
            productsArray[i].printInfo();
        }

        // Пример использования Park и Attraction
        System.out.println("=== Информация об аттракционах в парке ===");
        Park.Attraction attraction1 = new Park.Attraction("Колесо обозрения", "10:00", "22:00", 350);
        Park.Attraction attraction2 = new Park.Attraction("Американские горки", "11:00", "20:00", 500);

        attraction1.printInfo();
        attraction2.printInfo();
    }
}
