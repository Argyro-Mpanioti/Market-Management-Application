package api;

import java.io.*;
import java.util.ArrayList;

/**
 * Η κλάση Client αναπαριστά έναν πελάτη του συστήματος.
 *
 * Κληρονομεί από την κλάση User και προσθέτει ιδιότητες και μεθόδους που σχετίζονται με
 * τα προσωπικά στοιχεία του πελάτη (όνομα, επώνυμο), τις παραγγελίες του και το ιστορικό παραγγελιών.
 * Η κλάση διαχειρίζεται την τρέχουσα παραγγελία του πελάτη και το ιστορικό παραγγελιών του.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */

public class Client extends User
{
    private String firstName,lastName;
    private static ClientOrder clientOrder;
    private ArrayList<ClientOrder> history;

/**
 * Είναι κατασκευαστής του Client με τις παραμέτρους που δέχεται.
 *
 * @param firstName το όνομα του πελάτη
 * @param lastName  το επώνυμο του πελάτη
 * @param username  το όνομα χρήστη για τον λογαριασμό του πελάτη
 * @param password  ο κωδικός πρόσβασης για τον λογαριασμό του πελάτη
 */
    public Client(String firstName,String lastName,String username,String password)
    {
        super(username,password);
        this.firstName=firstName;
        this.lastName=lastName;
        clientOrder=new ClientOrder();
        history=new ArrayList<>();
    }

/**
 * Ολοκληρώνει την τρέχουσα παραγγελία του πελάτη, αποθηκεύοντάς την στο ιστορικό
 * και δημιουργεί μια νέα παραγγελία. Επιπλέον, αποθηκεύει το ιστορικό σε αρχείο.
 *
 * Αυτή η μέθοδος προσθέτει την τρέχουσα παραγγελία στο ιστορικό,δημιουργεί μια νέα κενή παραγγελία
 *  και γράφει το ιστορικό παραγγελιών σε αρχείο χρησιμοποιώντας ObjectOutputStream.
 */
    public void completeClientOrder()
    {
        history.add(new ClientOrder(clientOrder));
        clientOrder=new ClientOrder();

        try(ObjectOutputStream out =new ObjectOutputStream(new FileOutputStream("src/resources/"+getUsername()+".txt")))
        {
            out.writeObject(history);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }

    }

/**
 * Επιστρέφει την τρέχουσα παραγγελία του πελάτη.
 *
 * @return το αντικείμενο ClientOrder που αντιπροσωπεύει την τρέχουσα παραγγελία.
 */
    public ClientOrder getClientOrder() {
        return clientOrder;
    }

/**
 * Επιστρέφει το ιστορικό των παραγγελιών του πελάτη.
 *
 * @return μια λίστα με αντικείμενα ClientOrder που αντιπροσωπεύουν το ιστορικό παραγγελιών.
 */
    public ArrayList<ClientOrder> getHistory()
    {
        return history;
    }

/**
 * Προσθέτει ένα προϊόν στο καλάθι του πελάτη με συγκεκριμένο αριθμό τεμαχίων.
 *
 * Η μέθοδος addProductInBasket δημιουργεί μια νέα παραγγελία προϊόντος,
     * προσθέτει την παραγγελία στη λίστα παραγγελιών του πελάτη,
     * ενημερώνει το συνολικό κόστος της παραγγελίας του πελάτη και
     * μειώνει το διαθέσιμο απόθεμα του προϊόντος.
 *
 * @param product το προϊόν που προστίθεται στο καλάθι
 * @param quantity  ο αριθμός τεμαχίων που προστίθεται
 */
    public void addProductInBasket(Product product, double quantity)
    {
        ProductOrder newProductOrder=new ProductOrder(product,quantity);
        clientOrder.addProductOrderInClientOrderList(newProductOrder);
        clientOrder.addCost(product.getPrice()*quantity);
        product.setQuantity(product.getQuantity()-quantity);
    }

/**
 * Αφαιρεί όλα τα αντικείμενα από το καλάθι του πελάτη, επαναφέροντας τα αποθέματα των προϊόντων
 * και ενημερώνοντας το αρχείο αποθήκης.
 *
 * Η μέθοδος removeBasketItems επαναφέρει το απόθεμα κάθε προϊόντος στο αρχικό του επίπεδο και
     * ενημερώνει το αρχείο αποθήκης προϊόντων μέσω της μεθόδου InitializationsAndUpdates.updateFileProducts.
 * @throws IOException αν παρουσιαστεί σφάλμα κατά την ενημέρωση του αρχείου αποθήκης
 */
    public static void removeBasketItems() throws IOException
    {
        ArrayList<Product> products=InitializationsAndUpdates.initializationProducts();
        for(ProductOrder productOrder:clientOrder.getProductOrders())
        {
            for(Product product:products)
            {
                if(product.equals(productOrder.getProduct()))
                {
                    product.setQuantity(productOrder.getProduct().getQuantity()+productOrder.getQuantity());
                }
            }
        }

        try
        {
            InitializationsAndUpdates.updateFileProducts(products);
        }
        catch (IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

/**
 * Θέτει το ιστορικό των παραγγελιών του πελάτη.
 *
 * @param history μια λίστα με αντικείμενα ClientOrder που αντιπροσωπεύουν το νέο ιστορικό παραγγελιών.
 */
    public void setHistory(ArrayList<ClientOrder> history) {
        this.history = history;
    }

/**
 * Θέτει το όνομα του πελάτη.
 *
 * @param firstName το νέο όνομα του πελάτη
 */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

/**
 * Θέτει το επώνυμο του πελάτη.
 *
 * @param lastName το νέο επώνυμο του πελάτη
 */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

/**
 * Επιστρέφει το όνομα του πελάτη.
 *
 * @return το όνομα του πελάτη.
 */

    public String getFirstName() {
        return firstName;
    }

/**
 * Επιστρέφει το επίθετο του πελάτη.
 *
 * @return το επίθετο του πελάτη.
 */

    public String getLastName() {
        return lastName;
    }
}
