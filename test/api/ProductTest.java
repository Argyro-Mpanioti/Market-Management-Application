package api;

import org.junit.Before;
import org.junit.Test;

import java.io.IOException;

import static org.junit.Assert.*;

/**
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 */
public class ProductTest{

    Product product1;
    Product product2;
    Product product3;
    Product product4;
    Product product5;

    @Before
    public void setUp()
    {
        product1=new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,200.5);
        product2=new Product("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,150);
        product3=new Product("Φιλέτο Σολομού 300g","Φρέσκος σολομός φιλέτο έτοιμος για μαγείρεμα.","Ψάρια",12,50);
        product4=new Product("Μαλακτικό Ρούχων 2lt","Μαλακτικό για ρούχα με φρέσκο άρωμα λουλουδιών.","Μαλακτικά",120,40);
        product5=new Product("Χαρτομάντηλα 10x10τμχ","Χαρτομάντηλα σε ατομική συσκευασία για εύκολη μεταφορά.","Χαρτομάντηλα",12,0);
    }

    @Test
    public void testIncreaseOrderCounter()
    {
        assertEquals(0,product1.getOrderCounter());
        product1.increaseOrderCounter();
        assertEquals(1,product1.getOrderCounter());
        product1.increaseOrderCounter();
        assertEquals(2,product1.getOrderCounter());
    }

    @Test
    public void testResetOrderCounter() {
        assertEquals(0,product2.getOrderCounter());
        product2.increaseOrderCounter();
        product2.increaseOrderCounter();
        product2.increaseOrderCounter();
        product2.resetOrderCounter();
        assertEquals(0,product2.getOrderCounter());
        product2.increaseOrderCounter();
        product2.resetOrderCounter();
        assertEquals(0,product2.getOrderCounter());
    }

    @Test
    public void testToString(){
        assertEquals("Τίτλος: Πορτοκάλια 1kg\nΠεριγραφή: Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση." +
                "\nΚατηγορία: Φρέσκα τρόφιμα\nΥποκατηγορία: Φρούτα\nΤιμή: 1.2€\nΠοσότητα: 200.5 kg\n",product1.toString());
        assertEquals("Τίτλος: Καρότα 1kg\nΠεριγραφή: Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.\n" +
                "Κατηγορία: Φρέσκα τρόφιμα\nΥποκατηγορία: Λαχανικά\nΤιμή: 1.0€\nΠοσότητα: 150 kg\n",product2.toString());
        assertEquals("Τίτλος: Φιλέτο Σολομού 300g\nΠεριγραφή: Φρέσκος σολομός φιλέτο έτοιμος για μαγείρεμα.\n" +
                "Κατηγορία: Φρέσκα τρόφιμα\nΥποκατηγορία: Ψάρια\nΤιμή: 12.0€\nΠοσότητα: 50 τεμάχια\n",product3.toString());
    }

    @Test
    public void testGetCategory() throws IOException
    {
        assertEquals("Φρέσκα τρόφιμα", product1.getCategory());
        assertEquals("Φρέσκα τρόφιμα", product2.getCategory());
        assertEquals("Φρέσκα τρόφιμα", product3.getCategory());
        assertEquals("Απορρυπαντικά ρούχων", product4.getCategory());
        assertEquals("Χαρτικά", product5.getCategory());

    }

    @Test
    public void testKgOrPieces()
    {
        assertEquals("kg",product1.kgOrPieces());
        assertEquals("kg",product2.kgOrPieces());
        assertEquals("τεμάχια",product3.kgOrPieces());
        assertEquals("τεμάχια",product4.kgOrPieces());
        assertEquals("τεμάχια",product5.kgOrPieces());
    }

    @Test
    public void testTestKgOrPieces()
    {
        assertEquals("kg",Product.kgOrPieces(product1.getSubcategory()));
        assertEquals("kg",Product.kgOrPieces(product2.getSubcategory()));
        assertEquals("τεμάχια",Product.kgOrPieces(product3.getSubcategory()));
        assertEquals("τεμάχια",Product.kgOrPieces(product4.getSubcategory()));
        assertEquals("τεμάχια",Product.kgOrPieces(product5.getSubcategory()));
    }

    @Test
    public void testIsProductShown() throws IOException
    {
        //Τεστ Α: Αναζήτηση με βάση κανένα κριτήριο
        //Το προϊόν πρέπει να εμφανίζεται
        assertTrue(product1.isProductShown(false, false, false, "", null, null));



        //Τεστ Β: Αναζήτηση μόνο με βάση τον τίτλο
        //Αν δεν έχει δοθεί ακόμα τίτλος τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(true, false, false, "", null, null));
        //Αν έχει δοθεί μέρος του τίτλου τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(true, false, false, "Πορ", null, null));
        assertTrue(product1.isProductShown(true, false, false, "πορ", null, null));
        assertTrue(product1.isProductShown(true, false, false, "πορτοκαλια", null, null));
        //Αν έχει κομμάτι του τίτλου που δίνεται δεν υπάρχει στον τίτλο του προϊόντος τότε το προϊόν δεν εμφανίζεται
        assertFalse(product1.isProductShown(true, false, false, "Ξ", null, null));
        assertFalse(product1.isProductShown(true, false, false, "ΠορτοκάλιαΞ", null, null));



        //Τεστ Γ: Αναζήτηση μόνο με βάση την κατηγορία
        //Αν έχει δοθεί η σωστή κατηγορία τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(false, true, false, "", "Φρέσκα τρόφιμα", null));
        //Αν δεν έχει δοθεί καμία κατηγορία τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(false, true, false, "", null, null));
        //Αν έχει δοθεί λάθος κατηογρία τότε το προϊόν δεν εμφανίζεται
        assertFalse(product1.isProductShown(false, true, false, "", "Κατεψυγμένα τρόφιμα", null));



        //Τεστ Δ: Αναζήτηση με βάση την υποκατηγορία

        //Αν γίνεται και αναζήτηση με βάση την κατηγορία (αυτό δεν πρέπει να επηρεάζει το αποτέλεσμα)
        //Αν έχει δοθεί η σωστή υποκατηγορία τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(false, false, true, "", null, "Φρούτα"));
        //Αν δεν έχει δοθεί καμία υποκατηγορία τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(false, false, true, "", null, null));
        //Αν έχει δοθεί λάθος υποκατηογρία τότε το προϊόν δεν εμφανίζεται
        assertFalse(product1.isProductShown(false, false, true, "", null, "Οδοντόβουρτσες"));

        //Αν δεν γίνεται και αναζήτηση με βάση την κατηγορία (αυτό δεν πρέπει να επηρεάζει το αποτέλεσμα)
        //Αν έχει δοθεί η σωστή υποκατηγορία τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(false, true, true, "", null, "Φρούτα"));
        //Αν δεν έχει δοθεί καμία υποκατηγορία τότε το προϊόν εμφανίζεται
        assertTrue(product1.isProductShown(false, true, true, "", null, null));
        //Αν έχει δοθεί λάθος υποκατηογρία τότε το προϊόν δεν εμφανίζεται
        assertFalse(product1.isProductShown(false, true, true, "", null, "Οδοντόβουρτσες"));




        //Τεστ Ε:Συνδυασμός των παραπάνω

        //Τίτλος και κατηγορία

        //Δίνεται μόνο ο σωστός τίτλος
        assertTrue(product1.isProductShown(true, true, false, "πορτοκαλια", null, null));
        //Δίνεται μόνο η σωστή κατηγορία
        assertTrue(product1.isProductShown(true, true, false, "", "Φρέσκα τρόφιμα", null));

        //Δίνεται ο σωστός τίτλος και η λάθος κατηγορία
        assertFalse(product1.isProductShown(true, true, false, "πορτοκαλια", "Μη αλκοολούχα ποτά", null));
        //Δίνεται η σωστή κατηγορία και ο λάθος τίτλος
        assertFalse(product1.isProductShown(true, true, false, "ξ", "Φρέσκα τρόφιμα", null));

        //Δίνεται ο σωστός τίτλος και η σωστή κατηγορία
        assertTrue(product1.isProductShown(true, true, false, "πορτοκαλια", "Φρέσκα τρόφιμα", null));
        //Δίνεται ο λάθος τίτλος και η λάθος κατηγορία
        assertFalse(product1.isProductShown(true, true, false, "ξ", "Μη αλκοολούχα ποτά", null));

        //Τίτλος και υποκατηγορία

        //Αν γίνεται και αναζήτηση με βάση την κατηγορία (αυτό δεν πρέπει να επηρεάζει το αποτέλεσμα)
        //Δίνεται μόνο ο σωστός τίτλος
        assertTrue(product1.isProductShown(true, true, true, "πορτοκαλια", null, null));
        //Δίνεται μόνο η σωστή υποκατηγορία
        assertTrue(product1.isProductShown(true, true, true, "", null, "Φρούτα"));

        //Δίνεται ο σωστός τίτλος και η λάθος υποκατηγορία
        assertFalse(product1.isProductShown(true, true, true, "πορτοκαλια", null, "Κονσέρβες λαχανικών"));
        //Δίνεται η σωστή υποκατηγορία και ο λάθος τίτλος
        assertFalse(product1.isProductShown(true, true, true, "ξ", null, "Φρούτα"));

        //Δίνεται ο σωστός τίτλος και η σωστή υποκατηγορία
        assertTrue(product1.isProductShown(true, true, true, "πορτοκαλια", null, "Φρούτα"));
        //Δίνεται ο λάθος τίτλος και η λάθος υποκατηγορία
        assertFalse(product1.isProductShown(true, true, true, "ξ", null, "Κονσέρβες λαχανικών"));

        //Αν δεν γίνεται και αναζήτηση με βάση την κατηγορία (αυτό δεν πρέπει να επηρεάζει το αποτέλεσμα)
        //Δίνεται μόνο ο σωστός τίτλος
        assertTrue(product1.isProductShown(true, false, true, "πορτοκαλια", null, null));
        //Δίνεται μόνο η σωστή υποκατηγορία
        assertTrue(product1.isProductShown(true, false, true, "", null, "Φρούτα"));

        //Δίνεται ο σωστός τίτλος και η λάθος υποκατηγορία
        assertFalse(product1.isProductShown(true, false, true, "πορτοκαλια", null, "Κονσέρβες λαχανικών"));
        //Δίνεται η σωστή υποκατηγορία και ο λάθος τίτλος
        assertFalse(product1.isProductShown(true, false, true, "ξ", null, "Φρούτα"));

        //Δίνεται ο σωστός τίτλος και η σωστή υποκατηγορία
        assertTrue(product1.isProductShown(true, false, true, "πορτοκαλια", null, "Φρούτα"));
        //Δίνεται ο λάθος τίτλος και η λάθος υποκατηγορία
        assertFalse(product1.isProductShown(true, false, true, "ξ", null, "Κονσέρβες λαχανικών"));


    }

    @Test
    public void testTestEquals()
    {
        //Προϊόν που πρέπει να είναι ίσο με το προϊόν 1
        Product product1Equals1=product1;
        //Προϊόν που πρέπει να είναι ίσο με το προϊόν 1
        Product product1Equals2=new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,200.5);

        //Προϊόν που πρέπει να μην είναι ίσο με το προϊόν 3 γιατί έχει διαφορετικό τίτλο
        Product product1NotEquals1=new Product("Πορτοκάλια 2kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,200.5);

        assertEquals(product1,product1Equals1);
        assertEquals(product1,product1Equals2);
        assertNotEquals(product1,product1NotEquals1);

        //Ορίζουμε ένα αντικείμενο διαφορετικής κλάσης το οποίο πρέπει να μην είναι ίσο με το αντικείμενο product1
        Manager manager=new Manager("username","password");

        assertNotEquals(product1,manager);
    }


    @Test
    public void testGetTitle()
    {
        assertEquals("Πορτοκάλια 1kg",product1.getTitle());
        assertEquals("Καρότα 1kg",product2.getTitle());
        assertEquals("Φιλέτο Σολομού 300g",product3.getTitle());
        assertEquals("Μαλακτικό Ρούχων 2lt",product4.getTitle());
        assertEquals("Χαρτομάντηλα 10x10τμχ",product5.getTitle());
    }

    @Test
    public void testGetDescription()
    {
        assertEquals("Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.",product1.getDescription());
        assertEquals("Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.",product2.getDescription());
        assertEquals("Φρέσκος σολομός φιλέτο έτοιμος για μαγείρεμα.",product3.getDescription());
        assertEquals("Μαλακτικό για ρούχα με φρέσκο άρωμα λουλουδιών.",product4.getDescription());
        assertEquals("Χαρτομάντηλα σε ατομική συσκευασία για εύκολη μεταφορά.",product5.getDescription());
    }

    @Test
    public void testGetSubcategory()
    {
        assertEquals("Φρούτα",product1.getSubcategory());
        assertEquals("Λαχανικά",product2.getSubcategory());
        assertEquals("Ψάρια",product3.getSubcategory());
        assertEquals("Μαλακτικά",product4.getSubcategory());
        assertEquals("Χαρτομάντηλα",product5.getSubcategory());
    }

    @Test
    public void testGetOrderCounter()
    {
        assertEquals(0,product1.getOrderCounter());
        product1.increaseOrderCounter();
        assertEquals(1,product1.getOrderCounter());
        product1.increaseOrderCounter();
        assertEquals(2,product1.getOrderCounter());
        product1.increaseOrderCounter();
        assertEquals(3,product1.getOrderCounter());
    }

    @Test
    public void testGetPrice()
    {
        assertEquals(1.20,product1.getPrice(),0.0000001);
        assertEquals(1,product2.getPrice(),0.0000001);
        assertEquals(12,product3.getPrice(),0.0000001);
        assertEquals(120,product4.getPrice(),0.0000001);
        assertEquals(12,product5.getPrice(),0.0000001);
    }

    @Test
    public void testGetQuantity()
    {
        assertEquals(200.5,product1.getQuantity(),0.0000001);
        assertEquals(150,product2.getQuantity(),0.0000001);
        assertEquals(50,product3.getQuantity(),0.0000001);
        assertEquals(40,product4.getQuantity(),0.0000001);
        assertEquals(0,product5.getQuantity(),0.0000001);
    }

    @Test
    public void testSetTitle()
    {
        product1.setTitle("Πορτοκάλια 2kg");
        assertEquals("Πορτοκάλια 2kg",product1.getTitle());

        product1.setTitle("Πορτοκάλια 3kg");
        assertEquals("Πορτοκάλια 3kg",product1.getTitle());

        product1.setTitle("Πορτοκάλια 1kg");
        assertEquals("Πορτοκάλια 1kg",product1.getTitle());
    }

    @Test
    public void testSetDescription()
    {
        product1.setDescription("Φρέσκα πορτοκάλια");
        assertEquals("Φρέσκα πορτοκάλια",product1.getDescription());

        product1.setDescription("Χαρτομάντηλα σε ατομική συσκευασία για εύκολη μεταφορά.");
        assertEquals("Χαρτομάντηλα σε ατομική συσκευασία για εύκολη μεταφορά.",product1.getDescription());

        product1.setDescription("Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.");
        assertEquals("Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.",product1.getDescription());
    }

    @Test
    public void testSetSubcategory()
    {
        product1.setSubcategory("Αναψυκτικά");
        assertEquals("Αναψυκτικά",product1.getSubcategory());

        product1.setSubcategory("Χαρτομάντηλα");
        assertEquals("Χαρτομάντηλα",product1.getSubcategory());

        product1.setSubcategory("Φρούτα");
        assertEquals("Φρούτα",product1.getSubcategory());
    }

    @Test
    public void testSetPrice()
    {
        product1.setPrice(5);
        assertEquals(5,product1.getPrice(),0.0000001);

        product1.setPrice(10.12);
        assertEquals(10.12,product1.getPrice(),0.0000001);

        product1.setPrice(8000);
        assertEquals(8000,product1.getPrice(),0.0000001);
    }

    @Test
    public void testSetQuantity()
    {
        product1.setQuantity(5);
        assertEquals(5,product1.getQuantity(),0.0000001);

        product1.setQuantity(10.12);
        assertEquals(10.12,product1.getQuantity(),0.0000001);

        product1.setQuantity(8000);
        assertEquals(8000,product1.getQuantity(),0.0000001);
    }
}