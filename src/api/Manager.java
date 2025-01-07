package api;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Η κλάση Manager αντιπροσωπεύει έναν διαχειριστή.
 * Η κλάση είναι υποκλάση της κλάσης User γιατί ο διαχειριστής αποτελεί και χρήστη.
 * <br>
 * Ο διαχειριστής έχει ως πεδία μόνο το username και το password του, τα οποία κληρονομεί από την κλάση User.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 */
public class Manager extends User
{
    //Κατασκευαστής του Manager που δέχεται ως παράμετρο το username και το password του διαχειριστή που δημιουργείται
    public Manager(String username, String password)
    {
        //Κλήση του κατασκευστή της User με παραμέτρους τα username και password
        super(username,password);
    }


    /**
     * Αυτή η μέθοδος βρίσκει τα προϊόντα που έχουν εξαντληθεί από τα προϊόντα που υπάρχουν στο αρχείο products.txt
     *
     * @return ArrayList με τα προϊόντα που έχουν εξαντληθεί
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     */
    public static ArrayList<Product> findDepletedProducts() throws IOException
    {
        //Με κλήση της μεθόδου initializationProducts() της κλάσης Main τοποθετούνται στην ArrayList products τα προϊόντα που περιέχονται στο αρχείο products.txt
        ArrayList<Product> products= InitializationsAndUpdates.initializationProducts();

        //Στην ArrayList depletedProducts θα τοποθετήσουμε τα προϊόντα που βρίσκουμε ότι έχουν εξαντληθεί
        ArrayList<Product> depletedProducts=new ArrayList<>();

        //Για κάθε προϊόν της ArrayList products ελέγχουμε αν έχει εξαντληθεί (δηλαδή αν η ποσότητά του είναι 0) και αν ναι τότε το
        //προσθέτουμε στην depletedProducts
        for(Product product:products)
        {
            if(product.getQuantity()==0)
            {
                depletedProducts.add(product);
            }
        }

        //Επιστρέφουμε το ArrayList με τα προϊόντα που έχουν εξαντληθεί
        return depletedProducts;
    }

    /**
     * Αυτή η μέθοδος βρίσκει τα προϊόντα που βρίσκονται στις περισσότερες παραγγελίες από τα προϊόντα που υπάρχουν στο αρχείο products.txt
     *
     * @return ArrayList με τα προϊόντα που βρίσκονται στις περισσότερες παραγγελίες
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων products.txt και client_details.txt
     */
    public static ArrayList<Product> findMostShownProducts() throws IOException
    {
        ArrayList<Client> clients= InitializationsAndUpdates.initializationClients();
        ArrayList<Product> mostShownProducts=new ArrayList<>();
        ArrayList<Product> products= InitializationsAndUpdates.initializationProducts();

        for(Product product:products)
        {
            product.resetOrderCounter();
        }


        //Με την παρακάτω δομή επανάληψης for βρίσκουμε το πλήθος των παραγγελιών στις οποίες εντοπίζεται κάθε προϊόν, δηλαδή δίνουμε
        //την κατάλληλη τιμή στο orderCounter


        //Για κάθε πελάτη πήγαινε στο ιστορικό του
        for(Client client:clients)
        {
            //Για κάθε παραγγελία του ιστορικού του
            for(ClientOrder clientOrder:client.getHistory())
            {
                //Για κάθε παραγγελία προϊόντος που περιλαμβάνεται στην παραγγελία
                for(ProductOrder productOrder:clientOrder.getProductOrders())
                {
                    //Πάρε το προϊόν και εντόπισέ το στον πίνακα products με βάση τον τίτλο του
                    for(Product product:products)
                    {
                        if(productOrder.getProduct().getTitle().equals(product.getTitle()))
                        {
                            //Αύξησε το πλήθος των παραγγελιών στις οποίες εντοπίζεις το προϊόν
                            product.increaseOrderCounter();
                        }
                    }
                }
            }
        }

        //Βρίσκουμε το μέγιστο πλήθος παραγγελιών στο οποίο έχει βρεθεί κάποιο (ή κάποια) από τα προϊόντα και το αποθηκεύουμε στην
        //μεταβλητή maxOrderCounter
        int maxOrderCounter=0;
        for(Product product:products)
        {
            if(product.getOrderCounter()>maxOrderCounter)
            {
                maxOrderCounter=product.getOrderCounter();
            }
        }

        //Αν το maxOrderCounter είναι ίσο με το 0 τότε δεν έχει γίνει καμία παραγγελία, άρα επιστρέφουμε μία άδεια ArrayList
        if(maxOrderCounter==0)
        {
            return new ArrayList<>();
        }

        //Αλλιώς βρίσκει όλα τα προϊόντα της products που βρίσκονται σε maxOrderCounter παραγγελίες
        for(Product product:products)
        {
            if(product.getOrderCounter()==maxOrderCounter)
            {
                mostShownProducts.add(product);
            }
        }

        //Επιστρέφεται η ArrayList με τα προϊόντα που βρίσκονται στις περισσότερες παραγγελίες
        return mostShownProducts;
    }


    /**
     * Η συνάρτηση δημιουργεί ένα προϊόν. Τα στοιχεία του δίνονται ως παράμετροι. Η συνάρτηση επίσης ενημερώνει τον πίνακα με τα προϊόντα του
     * καταστήματος και το αρχείο products.txt
     *
     * @param title       Ο τίτλος του νέου προϊόντος
     * @param description Η περιγραφή του νέου προϊόντος
     * @param subcategory Η υποκατηγορία του νέου προϊόντος
     * @param price       Η τιμή του νέου προϊόντος
     * @param quantity    Η ποσότητα του νέου προϊόντος
     * @param products    Η ArrayList που περιέχει τα προϊόντα του καταστήματος
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     */
    public static void createNewProduct(String title, String description, String subcategory, double price, double quantity, ArrayList<Product> products) throws IOException
    {
        Product newProduct = new Product(title,description,subcategory,price,quantity);
        products.add(newProduct);
        InitializationsAndUpdates.updateFileProducts(products);
    }

    /**
     *
     * Η συνάρτηση findIfProductExists δέχεται τον τίτλο ενός προϊόντος και ένα ArrayList από προϊόντα και βρίσκει αν υπάρχει στο ArrayList προϊόν με τον ίδιο τίτλο
     *
     * @param productTitle Ο τίτλος του προϊόντος που ελέγχουμε αν υπάρχει
     * @param products Το ArrayList με τα προϊόντα του καταστήματος
     * @return true αν το προϊόν υπάρχει και false αν το προϊόν δεν υπάρχει
     */
    public static boolean findIfProductExists(String productTitle, ArrayList<Product> products)
    {
        //Για κάθε προϊόν του ArrayList products
        for(Product product: products)
        {
            //Αν ο τίτλος του είναι ίδιος με τον τίτλο του προϊόντος που ελέγχουμε αν υπάρχει τότε το προϊόν υπάρχει στην ArrayList products
            if(product.getTitle().equals(productTitle))
            {
                return true;
            }
        }

        //Αν ολοκληρωθεί η for και δεν βρεθεί κανένα προϊόν που να έχει ίδιο τίτλο με τον τίτλο του προϊόντος
        //που ελέγχουμε αν υπάρχει τότε το προϊόν δεν υπάρχει στην ArrayList products
        return false;
    }



    /**
     * Η συνάρτηση findCat0_subcatPosition δέχεται μία κατηγορία και ένα ArrayList (το cat0_subcat) από πίνακες String όπου ο κάθε πίνακας
     * περιέχει στην πρώτη θέση μία κατηγορία και στις επόμενες τις υποκατηγορίες της. Η συνάρτηση επιστρέφει την θέση στο ArrayList
     * cat0_subcat στην οποία βρίσκεται ο πίνακας ο οποίος έχει στην πρώτη θέση την κατηγορία.
     *
     *
     * @param cat0_subcat Ένα ArrayList από πίνακες String. Κάθε πίνακας του ArrayList περιέχει στην πρώτη θέση μία κατηγορία και στις
     *                    επόμενες τις υποκατηγορίες της.
     * @param category η κατηγορία για την οποία θέλουμε να βρούμε την θέση στον cat0_subcat
     * @return Η θέση στο ArrayList cat0_subcat στην οποία βρίσκεται ο πίνακας ο οποίος έχει στην πρώτη θέση την κατηγορία του προϊόντος product.
     */
    public static int findCat0_subcatPosition(ArrayList<String[]> cat0_subcat,String category)
    {
        //Για κάθε πίνακα από String του cat0_subcat
        for (int i = 0; i < cat0_subcat.size(); i++)
        {
            //Αν η κατηογρία του προϊόντος είναι ίση με το πρώτο στοιχείο του πίνακα
            if (category.equals(cat0_subcat.get(i)[0]))
            {
                //Επιστρέφεται η θέση του πίνακα στο ArrayList
                return i;
            }
        }
        return -1;
    }



    /**
     * Η συνάρτηση δέχεται ένα String και μετατρέπει τους κεφαλαίους χαρακτήρες του σε πεζούς και αφαιρεί τους τόνους του
     *
     * @param text Το String που θέλουμε να μεατρτέψουμε σε String με πεζά γράμματα και να αφαιρέσουμε τους τόνους του
     * @return Το String που δεχόμαστε ως παράμετρο αλλά με πεζά γράμματα και χωρίς τόνους
     */
    public static String toLowerCaseAndReplaceSpecialCharacters(String text)
    {
        text=text.toLowerCase();
        text=text.replace("ά","α");
        text=text.replace("έ","ε");
        text=text.replace("ό","ο");
        text=text.replace("ί","ι");
        text=text.replace("ύ","υ");
        text=text.replace("ή","η");
        text=text.replace("ώ","ω");
        text=text.replace("ϊ","ι");
        text=text.replace("ΐ","ι");
        return text;
    }


}
