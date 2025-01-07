package api;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.util.ArrayList;

import static org.junit.Assert.*;

/**
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 */
public class ManagerTest
{
    @Before
    public void SetUp() throws IOException
    {
        //Αντιγράφω τα αρχεία products.txt και client_details.txt στα αρχεία products2.txt και client_details2.txt
        String line;
        try(BufferedReader in=new BufferedReader(new FileReader("products.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("products2.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }
        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/client_details.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("src/resources/client_details2.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }

    }

    @Test
    public void testFindDepletedProducts() throws IOException
    {
        //Το ArrayList products περιέχει τα προϊόντα που υπάρχουν στο κατάστημα
        ArrayList<Product> products=new ArrayList<>();
        //Στο ArrayList productsDepleted τοποθετούμε τα προϊόντα που περιμένουμε να έχουν εξαντληθεί
        ArrayList<Product> productsDepleted=new ArrayList<>();

        //Έχουμε 3 προϊόντα
        Product product1=new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,0);
        Product product2=new Product("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,0);
        Product product3=new Product("Φιλέτο Σολομού 300g","Φρέσκος σολομός φιλέτο έτοιμος για μαγείρεμα.","Ψάρια",12,0);

        products.add(product1);
        products.add(product2);
        products.add(product3);

        //Χρειαζόμαστε τον πίνακα με τις κατηγορίες και τις υποκατηγορίες γιατί τον δίνουμε ως παράμετρο στην updateFileProducts της InitializationsAndUpdates
        ArrayList<String []> cat0_subcat= InitializationsAndUpdates.initialization_cat0_subcat();
        //Καλούμε την updateFileProducts της InitializationsAndUpdates για να ενημερώσουμε το αρχείο products.txt έτσι ώστε να περιέχει τα προϊόντα που έχουμε
        InitializationsAndUpdates.updateFileProducts(products);

        //Τεστ Α:
        //3 εξαντλημένα προϊόντα

        //Στην αρχή και τα 3 προϊόντα έχουν εξαντληθεί
        productsDepleted.add(product1);
        productsDepleted.add(product2);
        productsDepleted.add(product3);

        assertEquals(productsDepleted,Manager.findDepletedProducts());

        //Τεστ Β:
        //2 εξαντλημένα προϊόντα

        //Αλλάζουμε την διαθέσιμη ποσότητα του product1 από 0 σε 50 άρα πλέον δεν έχει εξαντληθεί
        product1.setQuantity(50);

        //Καλούμε την updateFileProducts της InitializationsAndUpdates για να ενημερώσουμε το αρχείο products.txt έτσι ώστε να περιέχει την νέα ποσότητα του product1
        InitializationsAndUpdates.updateFileProducts(products);

        productsDepleted.remove(product1);

        //Τα εξαντλημένα προϊόντα είναι τα product2,product3
        assertEquals(productsDepleted,Manager.findDepletedProducts());

        //Τεστ Γ:
        //Κανένα εξαντλημένο προϊόν

        //Αλλάζουμε την διαθέσιμη ποσότητα των product2 και product3 από 0 σε 40 και 1 αντίστοιχα άρα πλέον δεν έχουν εξαντληθεί
        product2.setQuantity(40);
        product3.setQuantity(1);

        //Καλούμε την updateFileProducts της InitializationsAndUpdates για να ενημερώσουμε το αρχείο products.txt έτσι ώστε να περιέχει την νέα ποσότητα των product2, product3
        InitializationsAndUpdates.updateFileProducts(products);

        productsDepleted.remove(product2);
        productsDepleted.remove(product3);

        //Κανένα προϊόν δεν είναι εξαντλημένο
        assertEquals(productsDepleted,Manager.findDepletedProducts());

    }

    @Test
    public void testFindMostShownProducts() throws IOException
    {
        //Το ArrayList products περιέχει τα προϊόντα που υπάρχουν στο κατάστημα
        ArrayList<Product> products=new ArrayList<>();
        //Στο ArrayList mostShownProducts τοποθετούμε τα προϊόντα που περιμένουμε να εμφανιστούνε στις περισσότερες παραγγελίες
        ArrayList<Product> mostShownProducts=new ArrayList<>();

        //Έχουμε 2 προϊόντα
        Product product1=new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,100);
        Product product2=new Product("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,50);

        products.add(product1);
        products.add(product2);

        //Χρειαζόμαστε τον πίνακα με τις κατηγορίες και τις υποκατηγορίες γιατί τον δίνουμε ως παράμετρο στην updateFileProducts της InitializationsAndUpdates
        ArrayList<String []> cat0_subcat= InitializationsAndUpdates.initialization_cat0_subcat();
        //Καλούμε την updateFileProducts της InitializationsAndUpdates για να ενημερώσουμε το αρχείο products έτσι ώστε να περιέχει τα προϊόντα που έχουμε
        InitializationsAndUpdates.updateFileProducts(products);

        //Αρχικοποιούμε 3 πελάτες
        Client client1=new Client("firstName1","lastName1","username1","password1");
        Client client2=new Client("firstName2","lastName2","username2","password2");
        Client client3=new Client("firstName3","lastName3","username3","password3");

        //Γράφουμε τα στοιχεία των πελατών στο αρχείο client_details.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/client_details.txt")))
        {
            out.write(client1.toString());
            out.write(client2.toString());
            out.write(client3.toString());
        }

        //Εκαθάριση των ιστορικών των πελατών
        try(ObjectOutputStream out =new ObjectOutputStream(new FileOutputStream("src/resources/username1.txt")))
        {
            out.flush();
        }
        try(ObjectOutputStream out =new ObjectOutputStream(new FileOutputStream("src/resources/username2.txt")))
        {
            out.flush();
        }
        try(ObjectOutputStream out =new ObjectOutputStream(new FileOutputStream("src/resources/username3.txt")))
        {
            out.flush();
        }

        //Τεστ Α:
        //Πελάτης 1 παραγγέλνει 10 κομμάτια του προϊόντος product1

        client1.addProductInBasket(product1,10);
        client1.completeClientOrder();

        mostShownProducts.add(product1);

        //Πρέπει το προϊόν product1 να έμφανίζεται στις περισσότερες παραγγελίες
        assertEquals(mostShownProducts,Manager.findMostShownProducts());

        //Τεστ Β:
        //Πελάτης 1 παραγγέλνει 10 κομμάτια του προϊόντος product1
        //Πελάτης 2 παραγγέλνει 40 κομμάτια του προϊόντος product2

        client2.addProductInBasket(product2,40);
        client2.completeClientOrder();

        mostShownProducts.add(product2);

        //Πρέπει τα προϊόντα product1,product2 να έμφανίζονται στις περισσότερες παραγγελίες
        assertEquals(mostShownProducts,Manager.findMostShownProducts());


        //Τεστ Γ:
        //Πελάτης 1 παραγγέλνει 10 κομμάτια του προϊόντος product1
        //Πελάτης 2 παραγγέλνει 40 κομμάτια του προϊόντος product2
        //Πελάτης 3 παραγγέλνει 50 κομμάτια του προϊόντος product1

        client3.addProductInBasket(product1,50);
        client3.completeClientOrder();

        mostShownProducts.remove(product2);

        //Πρέπει το προϊόν product1 να έμφανίζεται στις περισσότερες παραγγελίες
        assertEquals(mostShownProducts,Manager.findMostShownProducts());

    }

    @Test
    public void testCreateNewProduct() throws IOException
    {
        //Μία ArrayList με τα προϊόντα που περιμένουμε να είναι διαθέσιμα στο κατάστημα
        ArrayList<Product> expectedProducts =new ArrayList<>();

        //Μία ArrayList με τα προϊόντα είναι διαθέσιμα στο κατάστημα
        ArrayList<Product> actualProducts =new ArrayList<>();

        //Μία ArrayList με τα προϊόντα που διαβάζονται από το αρχείο products.txt
        ArrayList<Product> actualProductsFromFile=new ArrayList<>();

        //Το ArrayList με τις κατηγορίες και τις υποκατηγορίες
        ArrayList<String[]> cat0_subcat=InitializationsAndUpdates.initialization_cat0_subcat();

        //Αρχικά κανένα προϊόν δεν είναι διαθέσιμο στο κατάστημα
        InitializationsAndUpdates.updateFileProducts(expectedProducts);

        //Ελέγχουμε ότι όντως κανένα προϊόν δεν είναι διαθέσιμο στο κατάστημα
        assertEquals(expectedProducts,InitializationsAndUpdates.initializationProducts());

        //Τεστ Α:
        //Δημιουργούμε ένα προϊόν

        Manager.createNewProduct("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,100, actualProducts);
        expectedProducts.add(new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,100));

        //Ελέγχουμε αν η λίστα με τα προϊόντα του καταστήματος ενημερώθηκε κατάλληλα
        assertEquals(expectedProducts,actualProducts);

        //Ελέγχουμε αν το αρχείο products.txt ενημερώθηκε κατάλληλα
        actualProductsFromFile=InitializationsAndUpdates.initializationProducts();
        assertEquals(expectedProducts,actualProductsFromFile);

        //Τεστ Β:
        //Δημιουργούμε ένα δεύτερο προϊόν

        Manager.createNewProduct("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,50.67, actualProducts);
        expectedProducts.add(new Product("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,50.67));

        //Ελέγχουμε αν η λίστα με τα προϊόντα του καταστήματος ενημερώθηκε κατάλληλα
        assertEquals(expectedProducts,actualProducts);

        //Ελέγχουμε αν το αρχείο products.txt ενημερώθηκε κατάλληλα
        actualProductsFromFile=InitializationsAndUpdates.initializationProducts();
        assertEquals(expectedProducts,actualProductsFromFile);

    }

    @Test
    public void testFindIfProductExists()
    {
        //Μία ArrayList με τα διαθέσιμα προϊόντα του καταστήματος
        ArrayList<Product> products=new ArrayList<>();

        //Έστω ότι τα παρακάτω τρία προϊόντα είναι τα διαθέσιμα προϊόντα του καταστήματος
        Product product1=new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,0);
        Product product2=new Product("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,0);
        Product product3=new Product("Φιλέτο Σολομού 300g","Φρέσκος σολομός φιλέτο έτοιμος για μαγείρεμα.","Ψάρια",12,0);

        products.add(product1);
        products.add(product2);
        products.add(product3);

        //Τεστ Α
        //Πρέπει να υπάρχει προϊόν με τίτλο "Πορτοκάλια 1kg"
        assertTrue(Manager.findIfProductExists("Πορτοκάλια 1kg",products));

        //Τεστ Β
        //Πρέπει να υπάρχει προϊόν με τίτλο "Καρότα 1kg"
        assertTrue(Manager.findIfProductExists("Πορτοκάλια 1kg",products));

        //Τεστ Γ
        //Πρέπει να υπάρχει προϊόν με τίτλο "Φιλέτο Σολομού 300g"
        assertTrue(Manager.findIfProductExists("Πορτοκάλια 1kg",products));

        //Τεστ Δ
        //Πρέπει να μην υπάρχει προϊόν με τίτλο "Προϊόν"
        assertFalse(Manager.findIfProductExists("Προϊόν",products));

        //Τεστ Ε
        //Πρέπει να μην υπάρχει προϊόν με τίτλο "Πορτοκάλια 2kg"
        assertFalse(Manager.findIfProductExists("Πορτοκάλια 2kg",products));

        //Τεστ Ζ
        //Πρέπει να μην υπάρχει προϊόν με τίτλο "Πορτοκάλι 1kg"
        assertFalse(Manager.findIfProductExists("Πορτοκάλι 1kg",products));

    }

    @Test
    public void testFindCat0_subcatPosition() throws IOException
    {
        ArrayList<String[]> cat0subcat=InitializationsAndUpdates.initialization_cat0_subcat();

        assertEquals(0,Manager.findCat0_subcatPosition(cat0subcat,"Φρέσκα τρόφιμα"));
        assertEquals(4,Manager.findCat0_subcatPosition(cat0subcat,"Αλκοολούχα ποτά"));
        assertEquals(9,Manager.findCat0_subcatPosition(cat0subcat,"Προϊόντα στοματικής υγιεινής"));
        assertEquals(10,Manager.findCat0_subcatPosition(cat0subcat,"Πάνες"));
        assertEquals(14,Manager.findCat0_subcatPosition(cat0subcat,"Έλαια"));
        assertEquals(16,Manager.findCat0_subcatPosition(cat0subcat,"Χαρτικά"));
    }

    @Test
    public void testToLowerCaseAndReplaceSpecialCharacters()
    {
        assertEquals("",Manager.toLowerCaseAndReplaceSpecialCharacters(""));
        assertEquals("αβγδεζ ηθικλμ",Manager.toLowerCaseAndReplaceSpecialCharacters("αβγΔΕΖ ηθιΚλΜ"));
        assertEquals("ααα",Manager.toLowerCaseAndReplaceSpecialCharacters("άαά"));
        assertEquals("αααα",Manager.toLowerCaseAndReplaceSpecialCharacters("ΆαΆά"));
        assertEquals("ιιιι",Manager.toLowerCaseAndReplaceSpecialCharacters("ΙϊΪΐ"));
        assertEquals("προιον",Manager.toLowerCaseAndReplaceSpecialCharacters("προϊόν"));
    }

    @After
    public void tearDown() throws IOException
    {
        //Αντιγράφω τα αρχεία products2.txt και client_details2.txt στα αρχεία products.txt και client_details.txt
        String line;
        try(BufferedReader in=new BufferedReader(new FileReader("products2.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("products.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }
        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/client_details2.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("src/resources/client_details.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }

        //Αδειάζω τo αρχείo username.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username1.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username1.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username2.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username2.txt")))
        {
            out.flush();
        }

        //Αδειάζω τo αρχείo username3.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/username3.txt")))
        {
            out.flush();
        }
    }

}