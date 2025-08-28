public class PairTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Pair Class ---");
        
        // TODO: Create Pair<String, Integer> and test it
        Pair<String, Integer> wordCount = new Pair<>("hello", 5);
        System.out.println("Key: " + wordCount.getKey());   // should be "hello"
        System.out.println("Value: " + wordCount.getValue()); // should be 5

        // TODO: Create Pair<Product, Boolean> and test it
        Product apple = new Product("p1", "Apple", "Fruit", 10.0, 50);
        Pair<Product, Boolean> productStatus = new Pair<>(apple, true);
        System.out.println("Product: " + productStatus.getKey().name()); // should be "Apple"
        System.out.println("Is Available: " + productStatus.getValue()); // should be true
    }
}