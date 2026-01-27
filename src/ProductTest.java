import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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

    @Test
    public void testSetName() {
        product.setName("Desktop");
        assert product.getName().equals("Desktop");
    }
    @Test
    public void testSetDescription() {
        product.setDescription("A powerful desktop computer");
        assert product.getDescription().equals("A powerful desktop computer");
    }
    @Test
    public void testSetID() {
        product.setID("DT2002");
        assert product.getID().equals("DT2002");
    }
    @Test
    public void testSetCost() {
        product.setCost(1200.00);
        assert product.getCost() == 1200.00;
    }


}
