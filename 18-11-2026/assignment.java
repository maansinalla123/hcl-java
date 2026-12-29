import java.util.*;
import java.util.stream.*;

class PurchaseApp {
    public static void main(String[] args) {

        List<Purchase> purchases = Arrays.asList(
            new Purchase(201, "Amit", "Mobile", "Electronics", 18000, "Completed", "Delhi"),
            new Purchase(202, "Neha", "Jeans", "Clothing", 2500, "Pending", "Mumbai"),
            new Purchase(203, "Vikram", "Monitor", "Electronics", 12000, "Completed", "Delhi"),
            new Purchase(204, "Sneha", "Shoes", "Fashion", 3500, "Cancelled", "Pune"),
            new Purchase(205, "Rahul", "Camera", "Electronics", 40000, "Completed", "Mumbai"),
            new Purchase(206, "Meena", "Handbag", "Fashion", 4500, "Pending", "Pune"),
            new Purchase(207, "Karthik", "Speaker", "Electronics", 6000, "Completed", "Delhi"),
            new Purchase(208, "Divya", "T-Shirt", "Clothing", 1500, "Pending", "Mumbai")
        );

        System.out.println("1. FILTER PURCHASES");

        purchases.stream()
            .filter(p -> p.price > 5000 && p.status.equals("Completed"))
            .forEach(System.out::println);


        System.out.println("\n2. SORT PURCHASES BY PRICE");

        purchases.stream()
            .sorted(Comparator.comparingDouble(p -> p.price))
            .forEach(System.out::println);


        System.out.println("\n3. HIGHEST PURCHASE PRICE");

        purchases.stream()
            .mapToDouble(p -> p.price)
            .max()
            .ifPresent(System.out::println);


        System.out.println("\n4. LOWEST PURCHASE PRICE");

        purchases.stream()
            .mapToDouble(p -> p.price)
            .min()
            .ifPresent(System.out::println);


        System.out.println("\n5. TOTAL PURCHASE VALUE");

        double total = purchases.stream()
            .mapToDouble(p -> p.price)
            .sum();

        System.out.println(total);


        System.out.println("\n6. TOTAL NUMBER OF PURCHASES");

        long count = purchases.stream()
            .count();

        System.out.println(count);


        System.out.println("\n7. GROUP PURCHASES BY TYPE");

        Map<String, List<Purchase>> typeGroups = purchases.stream()
            .collect(Collectors.groupingBy(p -> p.type));

        typeGroups.forEach((type, list) -> {
            System.out.println(type + " : " + list);
        });


        System.out.println("\n8. GROUP PURCHASES BY LOCATION");

        Map<String, List<Purchase>> locationGroups = purchases.stream()
            .collect(Collectors.groupingBy(p -> p.location));

        locationGroups.forEach((location, list) -> {
            System.out.println(location + " : " + list);
        });


        System.out.println("\n9. AVERAGE PURCHASE PRICE");

        double average = purchases.stream()
            .mapToDouble(p -> p.price)
            .average()
            .orElse(0);

        System.out.println(average);
    }
}

class Purchase {
    int id;
    String buyer;
    String item;
    String type;
    double price;
    String status;
    String location;

    Purchase(int id, String buyer, String item,
             String type, double price, String status, String location) {
        this.id = id;
        this.buyer = buyer;
        this.item = item;
        this.type = type;
        this.price = price;
        this.status = status;
        this.location = location;
    }

    public String toString() {
        return "ID: " + id +
               ", Buyer: " + buyer +
               ", Item: " + item +
               ", Type: " + type +
               ", Price: " + price +
               ", Status: " + status +
               ", Location: " + location;
    }
}