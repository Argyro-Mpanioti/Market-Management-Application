package api;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Αντιπροσωπεύει μια παραγγελία πελάτη, η οποία περιλαμβάνει τα προϊόντα της παραγγελίας,
 * την ημερομηνία της παραγγελίας και το συνολικό κόστος.
 *
 * Η κλάση υλοποιεί την διεπαφή Serializable, επιτρέποντας την αποθήκευση και ανάκτηση
 * του αντικειμένου σε/από αρχεία ή βάσεις δεδομένων.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class ClientOrder implements Serializable {
    private ArrayList<ProductOrder> productOrders;
    private String date;
    private double cost;

/**
 * Δημιουργεί ένα νέο αντικείμενο ClientOrder ως αντίγραφο ενός υπάρχοντος.
 *
 * Αυτή η μέθοδος δημιουργεί μια νέα λίστα παραγγελιών προϊόντων (productOrders) με βάση την υπάρχουσα λίστα,
     * αντιγράφει την ημερομηνία της αρχικής παραγγελίας και
     * αντιγράφει και στρογγυλοποιεί το κόστος της παραγγελίας σε δύο δεκαδικά ψηφία.
 *
 * @param clientOrder το αντικείμενο ClientOrder που θα αντιγραφεί
 */
    public ClientOrder(ClientOrder clientOrder)
    {
        productOrders=new ArrayList<>();
        for(ProductOrder productOrder:clientOrder.productOrders)
        {
            productOrders.add(productOrder);
        }
        date=clientOrder.date;
        cost=clientOrder.cost;
        cost=((int)(cost*100))/100.0;
    }

/**
 * Δημιουργεί ένα νέο αντικείμενο ClientOrder με αρχικές τιμές.
 *
 * Αυτή η μέθοδος αρχικοποιεί τη λίστα παραγγελιών προϊόντων (productOrders) ως κενή λίστα και
     * θέτει το κόστος της παραγγελίας στο μηδέν.
 */
    public ClientOrder()
    {
        productOrders=new ArrayList<>();
        cost=0;
    }

/**
 * Επιστρέφει τη λίστα με τις παραγγελίες προϊόντων.
 *
 * @return μια λίστα που περιέχει τα αντικείμενα ProductOrder της παραγγελίας.
 */
    public ArrayList<ProductOrder> getProductOrders() {
        return productOrders;
    }

/**
 * Προσθέτει μια παραγγελία προϊόντος στη λίστα παραγγελιών του πελάτη.
 *
 * @param productOrder το αντικείμενο ProductOrder που θα προστεθεί στη λίστα.
 */
    public void addProductOrderInClientOrderList(ProductOrder productOrder) {
        productOrders.add(productOrder);
    }

/**
 * Προσθέτει κόστος στη συνολική τιμή της παραγγελίας.
 *
 * Η μέθοδος addCost προσθέτει την τιμή που παρέχεται στο υπάρχον συνολικό κόστος και
     * στρογγυλοποιεί το αποτέλεσμα σε δύο δεκαδικά ψηφία.
 *
 * @param cost το κόστος που θα προστεθεί στη συνολική τιμή της παραγγελίας.
 */
    public void addCost(double cost)
    {
        this.cost+=cost;
        this.cost=((int)(this.cost*100))/100.0;
    }


/**
 * Επιστρέφει την ημερομηνία της παραγγελίας.
 *
 * @return την ημερομηνία της παραγγελίας.
 */
    public String getDate()
    {
        return date;
    }

/**
 * Επιστρέφει το συνολικό κόστος της παραγγελίας.
 *
 * @return το συνολικό κόστος της παραγγελίας.
 */

    public double getCost() {
        return cost;
    }

/**
 * Θέτει την ημερομηνία της παραγγελίας.
 *
 * @param date η ημερομηνία της παραγγελίας ως συμβολοσειρά (String).
 */
    public void setDate(String date) {
        this.date = date;
    }

/**
 * Αυτή η μέθοδος ελέγχει εάν το αντικείμενο obj είναι ίδιο με το αντικείμενο ClientOrder.
 * @param obj το αντικείμενο
 * @return εάν είναι ίσα.
 */
    @Override
    public boolean equals(Object obj)
    {
        if(obj==this)
        {
            return true;
        }
        if(!(obj instanceof ClientOrder))
        {
            return false;
        }
        ClientOrder clientOrder=(ClientOrder) obj;
        return clientOrder.productOrders.equals(this.getProductOrders());
    }
}
