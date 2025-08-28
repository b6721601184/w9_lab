import java.util.List;
import java.util.stream.Collectors;

public class ProductAnalytics {
    private final List<Product> productCatalog;

    public ProductAnalytics(List<Product> productCatalog) {
        this.productCatalog = productCatalog;
    }

    /**
     * Find all products in the specified category
     */
    public List<Product> findProductsByCategory(String category) {
        return productCatalog.stream()
            .filter(p -> p.category().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    /**
     * Return the "names" of all products with price less than the specified value
     */
    public List<String> getProductNamesWithPriceLessThan(double maxPrice) {
        return productCatalog.stream()
            .filter(p -> p.price() < maxPrice)
            .map(Product::name)
            .collect(Collectors.toList());
    }

    /**
     * Calculate the total stock value for the specified category
     */
    public double calculateTotalStockValueForCategory(String category) {
        return productCatalog.stream()
            .filter(p -> p.category().equalsIgnoreCase(category))
            .mapToDouble(p -> p.price() * p.stock())
            .sum();
    }

    /**
     * Check if there is any product out of stock (stock = 0)
     */
    public boolean hasProductOutOfStock() {
        return productCatalog.stream()
            .anyMatch(p -> p.stock() == 0);
    }
}

