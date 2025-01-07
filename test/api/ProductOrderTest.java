package api;

import junit.framework.TestCase;

/**
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */

public class ProductOrderTest extends TestCase {

    // Μέθοδος δοκιμής για τον setter του προϊόντος
    public void testSetProduct() {
        Product product1 = new Product("Product1", "description1","subcategory1", 3.0, 15.0);
        Product product2 = new Product("Product2", "description2","subcategory2", 10.0, 12.0);
        ProductOrder productOrder1 = new ProductOrder(product1, 10);

        productOrder1.setProduct(product2);
        assertEquals(product2, productOrder1.getProduct());
    }

    // Μέθοδος δοκιμής για τον getter του προϊόντος
    public void testGetProduct() {
        Product product1 = new Product("Product1", "description1","subcategory1", 3.0, 15.0);
        Product product2 = new Product("Product2", "description2","subcategory2", 10.0, 12.0);
        ProductOrder productOrder1 = new ProductOrder(product1, 10);
        ProductOrder productOrder2 = new ProductOrder(product2, 5);

        assertEquals(product1, productOrder1.getProduct());
        assertEquals(product2, productOrder2.getProduct());
    }

    // Μέθοδος δοκιμής για την equals
    public void testTestEquals() {
        Product product1 = new Product("Product1", "description1","subcategory1", 3.0, 15.0);
        Product product2 = new Product("Product2", "description2","subcategory2", 10.0, 12.0);

        ProductOrder productOrder1 = new ProductOrder(product1, 10);
        ProductOrder sameOrder = new ProductOrder(product1, 10);
        ProductOrder differentOrder = new ProductOrder(product1, 20);
        ProductOrder productOrder2 = new ProductOrder(product2, 5);

        assertTrue(productOrder1.equals(sameOrder));
        assertFalse(productOrder1.equals(differentOrder));
        assertFalse(productOrder1.equals(productOrder2));
    }

      // Μέθοδος δοκιμής για τον setter της ποσότητας
    public void testSetQuantity() {
        Product product1 = new Product("Product1", "description1","subcategory1", 3.0, 15.0);
        ProductOrder productOrder1 = new ProductOrder(product1, 10);

        productOrder1.setQuantity(20.5);
        assertEquals(20.5, productOrder1.getQuantity());
    }

    // Μέθοδος δοκιμής για τον getter της ποσότητας
    public void testGetQuantity() {
        Product product1 = new Product("Product1", "description1","subcategory1", 4.0, 12.0);
        ProductOrder productOrder1 = new ProductOrder(product1, 7);
        assertEquals(7.0, productOrder1.getQuantity());

        productOrder1.setQuantity(23.5);
        assertEquals(23.5, productOrder1.getQuantity());
    }
}