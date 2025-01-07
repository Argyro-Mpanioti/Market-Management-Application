package api;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.util.ArrayList;

import static org.junit.Assert.*;

/**
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class InitializationsAndUpdatesTest
{
    /**
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @throws IOException Αν υπάρξει κάποιο σφάλμα με τον χειρισμό των αρχείων manager_details.txt, client_details.txt και products.txt ή με τον
     * χειρισμό των αρχείων manager_details2.txt, client_details2.txt και products2.txt
     */
    @Before
    public void SetUp() throws IOException
    {
        //Αντιγράφω τα αρχεία manager_details.txt, client_details.txt και products.txt στα αρχεία manager_details2.txt, client_details2.txt και products2.txt
        String line;
        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/manager_details.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("src/resources/manager_details2.txt")))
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

        try(BufferedReader in=new BufferedReader(new FileReader("products.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("products2.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }

        //Αδειάζω τα αρχεία manager_details.txt, client_details.txt και products.txt
        try (PrintWriter out=new PrintWriter(new FileWriter("src/resources/manager_details.txt")))
        {
            out.flush();
        }
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/client_details.txt")))
        {
            out.flush();
        }
        try (PrintWriter out=new PrintWriter(new FileWriter("products.txt")))
        {
            out.flush();
        }
    }


    /**
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων manager_details.txt και client_details.txt
     */
    @Test
    public void testInitializationUsers() throws IOException
    {
        Manager manager1=new Manager("manager1","password1");
        Manager manager2=new Manager("manager2","password2");

        Client client1=new Client("firstName1","lastName1","user1","password1");
        Client client2=new Client("firstName2","lastName2","user2","password2");

        //Η ArrayList με τους χρήστες που περιμένουμε να εμφανιστούν με την ανάγνωση των αρχείων manager_details.txt και client_details.txt
        ArrayList<User> users=new ArrayList<>();

        //Στην αρχή τα αρχείa είναι άδεια (λόγω του SetUp) άρα το ArrayList με τους χρήστες πρέπει να είναι άδειο
        assertEquals(users, InitializationsAndUpdates.initializationUsers());


        //Γράφουμε τους 2 διαχειριστές στο αρχείο και τους προσθέτουμε στο ArrayList με τους χρήστες που περιμένουμε να εμφανιστούν
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/manager_details.txt",true)))
        {
            out.write(manager1.toString());
            out.write(manager2.toString());
        }
        users.add(manager1);
        users.add(manager2);

        //Ελέγχουμε αν με την ανάγνωση των αρχείων αρχικοποιούνται οι χρήστες που περιμένουμε να αρχικοποιηθούν
        assertEquals(users, InitializationsAndUpdates.initializationUsers());


        //Γράφουμε τους 2 πελάτες στο αρχείο και τους προσθέτουμε στο ArrayList με τους χρήστες που περιμένουμε να εμφανιστούν
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/client_details.txt")))
        {
            out.write(client1.toString());
            out.write(client2.toString());
        }
        users.add(client1);
        users.add(client2);

        //Ελέγχουμε αν με την ανάγνωση των αρχείων αρχικοποιούνται οι χρήστες που περιμένουμε να αρχικοποιηθούν
        assertEquals(users, InitializationsAndUpdates.initializationUsers());

    }

    /**
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου manager_details.txt
     */
    @Test
    public void testInitializationManagers() throws IOException
    {
        //Η ArrayList με τους διαχειριστές που περιμένουμε να εμφανιστούν με την ανάγνωση του αρχείου manager_details.txt
        ArrayList<Manager> expectedManagers=new ArrayList<>();

        //Στην αρχή το αρχείο manager_details.txt είναι άδειο (λόγω του SetUp) άρα το ArrayList με τους διαχειριστές που πρέπει να
        //εμφανιστόυν πρέπει να είναι άδειο
        assertEquals(expectedManagers, InitializationsAndUpdates.initializationManagers());

        //Δημιουργούμε έναν διαχειριστή, γράφουμε τα στοιχεία του στο αρχείο manager_details.txt και τον προσθέτουμε στο ArrayList με τους
        //διαχειριστές που περιμένουμε να εμφανιστούν με την ανάγνωση του αρχείου manager_details.txt
        Manager manager1=new Manager("admin1","password1");
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/manager_details.txt")))
        {
            out.write(manager1.toString());
        }
        expectedManagers.add(manager1);


        //Ελέγχουμε αν με την ανάγνωση του αρχείου manager_details.txt αρχικοποιούνται οι διαχειριστές που περιμένουμε να αρχικοποιηθούν
        assertEquals(expectedManagers, InitializationsAndUpdates.initializationManagers());


        //Επαναλαμβάνουμε την διαδικασία για έναν 2ο διαχειριστή

        Manager manager2=new Manager("admin2","password2");
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/manager_details.txt",true)))
        {
            out.write(manager2.toString());
        }
        expectedManagers.add(manager2);


        assertEquals(expectedManagers, InitializationsAndUpdates.initializationManagers());


        //Επαναλαμβάνουμε την διαδικασία για έναν 3ο διαχειριστή

        Manager manager3=new Manager("admin3","password3");
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/manager_details.txt",true)))
        {
            out.write(manager3.toString());
        }
        expectedManagers.add(manager3);

        assertEquals(expectedManagers, InitializationsAndUpdates.initializationManagers());
    }

    /**
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @throws IOException αν προκύψει πρόβλημα κατά την ανάγνωση των αρχείων
     */
    @Test
    public void testInitializationClients() throws IOException
    {
        ArrayList<Client> expectedClients=new ArrayList<>();

        // Έλεγχος ότι η μέθοδος initializationClients επιστρέφει κενή λίστα όταν το αρχείο είναι άδειο
        assertEquals(expectedClients, InitializationsAndUpdates.initializationClients());

        // Δημιουργία του πρώτου πελάτη και εγγραφή του στο αρχείο
        Client client1=new Client("","","user1","password1");
        try (PrintWriter out = new PrintWriter(new FileWriter("src/resources/client_details.txt")))
        {
            out.write(client1.toString()); // Εγγραφή του πρώτου πελάτη στο αρχείο
        }
        expectedClients.add(client1);  // Προσθήκη του πελάτη στη λίστα αναμενόμενων

        // Έλεγχος ότι η λίστα πελατών που επιστρέφεται από την initializationClients έχει το σωστό μέγεθος
        assertEquals(expectedClients.size(), InitializationsAndUpdates.initializationClients().size());

        // Έλεγχος ότι τα δεδομένα των πελατών ταιριάζουν (username, password)
        for(int i=0;i<expectedClients.size();i++)
        {
            assertEquals(expectedClients.get(i).getUsername(), InitializationsAndUpdates.initializationClients().get(i).getUsername());
            assertEquals(expectedClients.get(i).getPassword(), InitializationsAndUpdates.initializationClients().get(i).getPassword());
        }


        // Δημιουργία δεύτερου πελάτη και προσθήκη του στο αρχείο
        Client client2=new Client("","","user2","password2");
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("src/resources/client_details.txt",true))))
        {
            out.write(client2.toString());  // Εγγραφή του δεύτερου πελάτη στο τέλος του αρχείου
        }
        expectedClients.add(client2);  // Προσθήκη του δεύτερου πελάτη στη λίστα αναμενόμενων

        // Έλεγχος ότι η λίστα πελατών που επιστρέφεται περιέχει και τους δύο πελάτες
        assertEquals(expectedClients.size(), InitializationsAndUpdates.initializationClients().size());

        // Έλεγχος ότι τα δεδομένα των πελατών ταιριάζουν (username, password) και για τους δύο πελάτες
        for(int i=0;i<expectedClients.size();i++)
        {
            assertEquals(expectedClients.get(i).getUsername(), InitializationsAndUpdates.initializationClients().get(i).getUsername());
            assertEquals(expectedClients.get(i).getPassword(), InitializationsAndUpdates.initializationClients().get(i).getPassword());
        }
    }

    /**
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    @Test
    public void testInitialization_cat0_subcat() throws IOException
    {
        ArrayList<String []> cat0_subcat= InitializationsAndUpdates.initialization_cat0_subcat();

        //Ελέγχουμε αν οι πίνακες του ArrayList cat0_subcat περιέχουν στις πρώτες θέσεις τις κατηγορίες και στις επόμενες τις υποκατηγορίες τους
        //με τη σειρά που εμφανίζονται στο αρχείο categories_subcategories.txt.
        assertEquals("Φρέσκα τρόφιμα",cat0_subcat.get(0)[0]);
        assertEquals("Φρούτα",cat0_subcat.get(0)[1]);
        assertEquals("Λαχανικά",cat0_subcat.get(0)[2]);
        assertEquals("Κρέατα",cat0_subcat.get(0)[4]);

        assertEquals("Απορρυπαντικά ρούχων",cat0_subcat.get(7)[0]);
        assertEquals("Σκόνες πλυντηρίου",cat0_subcat.get(7)[1]);
        assertEquals("Μαλακτικά",cat0_subcat.get(7)[3]);

        assertEquals("Χαρτικά",cat0_subcat.get(16)[0]);
        assertEquals("Χαρτί υγείας",cat0_subcat.get(16)[1]);
        assertEquals("Χαρτοπετσέτες",cat0_subcat.get(16)[2]);
        assertEquals("Χαρτομάντηλα",cat0_subcat.get(16)[3]);
    }

    /**
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     */
    @Test
    public void testUpdateFileProductsANDtestInitializationProducts() throws IOException
    {
        //Το ArrayList με τα προϊόντα που περιμένουμε να υπάρχουν στο αρχείο products.txt
        ArrayList<Product> expectedProducts =new ArrayList<>();

        //Αρχικοποιούμε 3 προϊόντα
        Product product1=new Product("Πορτοκάλια 1kg","Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.","Φρούτα",1.20,200);
        Product product2=new Product("Καρότα 1kg","Τραγανά καρότα, κατάλληλα για σαλάτες και μαγείρεμα.","Λαχανικά",1,150);
        Product product3=new Product("Φιλέτο Σολομού 300g","Φρέσκος σολομός φιλέτο έτοιμος για μαγείρεμα.","Ψάρια",12,50);

        //Το ArrayList με τα προϊόντα που υπάρχουν στο αρχείο products.txt
        ArrayList<Product> actualProducts;

        //Στην αρχή το αρχείο products.txt είναι άδειο λόγω του SetUp
        actualProducts=InitializationsAndUpdates.initializationProducts();

        //Ελέγχουμε αν προϊόντα που περιμένουμε να υπάρχουν στο αρχείο products.txt και τα προϊόντα που υπάρχουν στο αρχείο products.txt
        //είναι ίδια
        assertEquals(expectedProducts,actualProducts);

        //Προσθέτουμε το πρώτο προϊόν στο ArrayList με τα προϊόντα που περιμένουμε να υπάρχουν στο αρχείο products.txt
        expectedProducts.add(product1);

        //Ενημερώνουμε το αρχείο products.txt και το ArrayList με τα προϊόντα που υπάρχουν στο αρχείο products.txt
        InitializationsAndUpdates.updateFileProducts(expectedProducts);
        actualProducts=InitializationsAndUpdates.initializationProducts();


        //Ελέγχουμε αν το ArrayList με τα προϊόντα που περιμένουμε να υπάρχουν στο αρχείο products.txt είναι ίδιο με το ArrayList με
        //τα προϊόντα που υπάρχουν στο αρχείο products.txt
        assertEquals(expectedProducts,actualProducts);

        //Προσθέτουμε τα άλλα 2 προϊόντα στο ArrayList με τα προϊόντα που περιμένουμε να υπάρχουν στο αρχείο products.txt
        expectedProducts.add(product2);
        expectedProducts.add(product3);

        //Ενημερώνουμε το αρχείο products.txt και το ArrayList με τα προϊόντα που υπάρχουν στο αρχείο products.txt
        InitializationsAndUpdates.updateFileProducts(expectedProducts);
        actualProducts = InitializationsAndUpdates.initializationProducts();


        //Ελέγχουμε αν το ArrayList με τα προϊόντα που περιμένουμε να υπάρχουν στο αρχείο products.txt είναι ίδιο με το ArrayList με
        //τα προϊόντα που υπάρχουν στο αρχείο products.txt
        assertEquals(expectedProducts,actualProducts);
    }

    /**
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @throws IOException Αν υπάρξει κάποιο σφάλμα με τον χειρισμό των αρχείων manager_details.txt, client_details.txt και products.txt ή με τον
     * χειρισμό των αρχείων manager_details2.txt, client_details2.txt και products2.txt
     */
    @After
    public void tearDown() throws IOException
    {
        //Αντιγράφω τα αρχεία manager_details2.txt, client_details2.txt και products2.txt στα αρχεία manager_details.txt, client_details.txt και products.txt
        String line;
        try(BufferedReader in=new BufferedReader(new FileReader("src/resources/manager_details2.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("src/resources/manager_details.txt")))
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

        try(BufferedReader in=new BufferedReader(new FileReader("products2.txt"));
            BufferedWriter out=new BufferedWriter(new FileWriter("products.txt")))
        {
            while ((line = in.readLine()) != null)
            {
                out.write(line);
                out.write("\n");
            }
        }
    }

}