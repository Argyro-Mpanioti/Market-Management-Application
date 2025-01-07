package gui;

import api.*;

import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Κλάση με την οποία γίνεται αναζήτηση και καθορίζεται τι θα γίνει στην συνέχεια ανάλογα με το αν ο χρήστης που πραγματοποιεί την
 * αναζήτηση είναι διαχειριστής ή πελάτης.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 *
 */
public class UserGUI
{
    /**
     * Μέθοδος με την οποία γίνεται αναζήτηση και καθορίζεται τι θα γίνει στην συνέχεια ανάλογα με το αν ο χρήστης που πραγματοποιεί την
     * αναζήτηση είναι διαχειριστής ή πελάτης.
     *
     * @param user Ο χρήστης που πραγματοποιεί την αναζήτηση
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     */
    public void search(User user) throws IOException
    {
        boolean searchTitle,searchCategory;
        SelectABOrBoth selectABOrBoth =new SelectABOrBoth("Κάνεις αναζήτηση με βάση τον τίτλο, την κατηγορία ή και τα δύο;","Τίτλος","Κατηγορία");

        //Αν ο χρήστης δεν κλείσει το παράθυρο επιλογής χωρίς να επιλέξει
        if(!selectABOrBoth.isWindowClosedAbruptly())
        {
            //Αποθηκεύουμε τις επιλογές του
            searchTitle = selectABOrBoth.getSearchA();
            searchCategory = selectABOrBoth.getSearchB();

            ArrayList<Product> products=InitializationsAndUpdates.initializationProducts();
            //Κάνουμε αναζήτηση προϊόντος
            SearchProduct searchProduct=new SearchProduct(products,searchTitle,searchCategory);

            Product product;
            int returnToActionsMenuWasPicked=JOptionPane.NO_OPTION;


            //Όσο δεν επιλέγει προϊόν (και αντ' αυτού πάει να κλείσει το παράθυρο)
            while((product=searchProduct.getProduct())==null)
            {
                returnToActionsMenuWasPicked=JOptionPane.showConfirmDialog(null,"Δεν επέλεξες προϊόν. Θέλεις να επιστρέψεις στο μενού επιλογής δράσης; (Αν όχι τότε θα επιστρέψεις στο μενού επιλογής προϊόντος)","Σφάλμα",JOptionPane.YES_NO_OPTION);
                //Αν επιλέξει να ξαναδιαλέξει προϊόν τότε ξανανοίγουμε το παράθυρο επιλογής προϊόντος
                if(returnToActionsMenuWasPicked==JOptionPane.NO_OPTION)
                {
                    searchProduct=new SearchProduct(products,searchTitle,searchCategory);
                }
                //Αν επιλέξει να επιστρέψει στο μενού επιλογής δράσης τότε φεύγει από την while και το searchProductMenuWasPicked είναι false άρα
                //δεν εκτελείται η παρακάτω if άρα κλείνει το παράθυρο και επιστρέφουμε στο μενού επιλογής δράσης
                else
                {
                    break;
                }
            }



            //Αν δεν έχει επιλεχθεί η επιστροφή στο μενού δράσεων
            if(returnToActionsMenuWasPicked==JOptionPane.NO_OPTION)
            {
                //Αν είναι διαχειριστής
                if (user instanceof Manager)
                {
                    //Πάει να γίνει επιλογή προϊόντος για επεξεργασία
                    ManagerGUI.edit(product,products);
                }
                else
                {
                    //Πάει να γίνει επιλογή προϊόντος για προσθήκη του στο καλάθι
                    BasketMenu.addProductInBasket((Client)user,product,products);
                }
            }
        }
    }
}
