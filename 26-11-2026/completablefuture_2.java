import java.util.concurrent.CompletableFuture;

class OrderProcess {
    public static void main(String[] args) {
        System.out.println("Customer Placed an Order");

        CompletableFuture<Void> result = CompletableFuture.runAsync(() -> {
            int price = 2000;
            int delprice = 100;

            System.out.println("Total price: " + (price + delprice));
            System.out.println("Sending the Order Confirmation");
        });

        System.out.println("Updating the order");
        System.out.println("generating a invoice");

        result.join();
        System.out.println("Order Process is completed");
    }
}