import java.util.concurrent.CompletableFuture;
class Main {
  public static void main(String[] args) {
           CompletableFuture<String> payment = CompletableFuture.supplyAsync(()->{
            System.out.println("Processing of Payment");
            int amount = 1000;

            if(amount > 500) {
              throw new RuntimeException("Payment is declined");
            }
            return "Payment is done";
           }).exceptionally(error->{
            System.out.println("Payment error occured");
            return "Try again";
           });
           System.out.println(payment.join());
           

  }
}