package api;

import junit.framework.TestCase;

import java.util.ArrayList;

/**
 *  @author Δέσποινα Νεράκη ΑΕΜ:4777
 */

public class ClientOrderTest extends TestCase {

    ClientOrder clientOrder;

    // Μέθοδος για να δοκιμαστεί η προσθήκη παραγγελιών προϊόντων στη λίστα παραγγελιών πελάτη
    public void testAddProductOrderInClientOrderList()
    {
        clientOrder=new ClientOrder();
        ArrayList<ProductOrder> expectedProductOrders=new ArrayList<>();

        assertEquals(clientOrder.getProductOrders(),expectedProductOrders);



        Product product=new Product("τίτλος","κατηγορία","Φρούτα",10,10);
        ProductOrder productOrder1=new ProductOrder(product,5);

        expectedProductOrders.add(productOrder1);
        clientOrder.addProductOrderInClientOrderList(productOrder1);

        // Έλεγχος αν η λίστα προϊόντων της παραγγελίας πελάτη ταιριάζει με την αναμενόμενη λίστα
        assertEquals(clientOrder.getProductOrders(),expectedProductOrders);



        ProductOrder productOrder2=new ProductOrder(product,2);

        expectedProductOrders.add(productOrder2);
        clientOrder.addProductOrderInClientOrderList(productOrder2);

        assertEquals(clientOrder.getProductOrders(),expectedProductOrders);



        Product product2=new Product("τίτλος2","κατηγορία2","Φρούτα",45.7,30);
        ProductOrder productOrder3=new ProductOrder(product2,5);


        expectedProductOrders.add(productOrder3);
        clientOrder.addProductOrderInClientOrderList(productOrder3);

        assertEquals(clientOrder.getProductOrders(),expectedProductOrders);


    }

    // Μέθοδος για να δοκιμαστεί η λειτουργία προσθήκης κόστους στη συνολική παραγγελία
    public void testAddCost()
    {
        clientOrder=new ClientOrder();

        // Έλεγχος αν το αρχικό κόστος είναι 0
        assertEquals(0.0,clientOrder.getCost());

        // Προσθήκη κόστους και έλεγχος αν υπολογίζεται σωστά
        clientOrder.addCost(10);
        assertEquals(10.0,clientOrder.getCost());

        // Προσθήκη επιπλέον κόστους και έλεγχος αν το συνολικό κόστος είναι σωστό
        clientOrder.addCost(20.5);
        assertEquals(30.5,clientOrder.getCost());
    }

    // Μέθοδος για να δοκιμαστεί η ισότητα δύο παραγγελιών
    public void testEquals() {
        ClientOrder order1 = new ClientOrder();
        ClientOrder order2 = new ClientOrder();

        assertTrue(order1.equals(order2));  // Οι δύο παραγγελίες πρέπει να είναι ίδιες

        ProductOrder productOrder = new ProductOrder(new Product("Test Product", "Test description","Test subcategory", 2.0, 10.0), 2);
        order1.addProductOrderInClientOrderList(productOrder);

        assertFalse(order1.equals(order2));  // Οι παραγγελίες πρέπει να είναι διαφορετικές
    }

    // Μέθοδος για να δοκιμαστεί η μέθοδος setDate
    public void testSetDate() {
        ClientOrder order = new ClientOrder();
        order.setDate("2025-01-06");

        // Έλεγχος αν η ημερομηνία έχει ρυθμιστεί σωστά
        assertEquals("2025-01-06", order.getDate());
    }

    // Μέθοδος για να δοκιμαστεί η μέθοδος getCost
    public void testGetCost() {
        ClientOrder order = new ClientOrder();
        order.addCost(10.0);
        order.addCost(5.0);

        // Έλεγχος αν η μέθοδος getCost επιστρέφει το σωστό συνολικό κόστος
        assertEquals(15.0, order.getCost());
    }

    // Μέθοδος για να δοκιμαστεί η μέθοδος getProductOrders
    public void testGetProductOrders() {
        ClientOrder order = new ClientOrder();
        ProductOrder productOrder = new ProductOrder(new Product("Test Product", "Test description","Test subcategory", 7.0, 5.0), 3);

        // Προσθήκη ενός προϊόντος στην παραγγελία
        order.addProductOrderInClientOrderList(productOrder);

        // Έλεγχος αν η μέθοδος getProductOrders επιστρέφει τη σωστή λίστα προϊόντων
        assertEquals(1, order.getProductOrders().size());
        assertEquals(productOrder, order.getProductOrders().get(0)); // Έλεγχος αν το πρώτο προϊόν στην λίστα είναι το αναμενόμενο
    }
}