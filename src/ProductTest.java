import org.junit.jupiter.api.BeforeEach;

public class ProductTest {
    Product product;
    @BeforeEach
    public void setUp() {
        product = new Product("Laptop", "A high-end gaming laptop", "LP1001", 1500.00);
    }
    @org.junit.jupiter.api.Test
    public void testGetName() {
        assert product.getName().equals("Laptop");
    }
    @org.junit.jupiter.api.Test
    public void testGetDescription() {
        assert product.getDescription().equals("A high-end gaming laptop");
    }
    @org.junit.jupiter.api.Test
    public void testGetID() {
        assert product.getID().equals("LP1001");
    }
    @org.junit.jupiter.api.Test
    public void testGetCost() {
        assert product.getCost() == 1500.00;
    }

}
