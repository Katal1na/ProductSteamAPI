package app;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Headphones", "Electronics", 150.0),
                new Product("Coffee Maker", "Appliances", 80.0),
                new Product("Blender", "Appliances", 50.0),
                new Product("Table", "Furniture", 300.0),
                new Product("Chair", "Furniture", 200.0)
        );

        // Группировка продуктов по категориям и вычисление средней цены
        Map<String, Double> averagePrices = products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)
                ));

        // Вывод средней цены по категориям
        System.out.println("Средняя цена продуктов по категориям:");
        averagePrices.forEach((category, avgPrice) ->
                System.out.println(category + " -> " + avgPrice)
        );

        // Поиск категории с самой высокой средней ценой
        String highestCategory = averagePrices.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();

        System.out.println("\nКатегория с самой высокой средней ценой:");
        System.out.println(highestCategory);
    }
}