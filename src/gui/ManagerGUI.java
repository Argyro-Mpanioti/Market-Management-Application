package gui;

import api.InitializationsAndUpdates;
import api.Product;
import api.Manager;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

/**
 * Κλάση που χρησιμοποιείται για την δημιουργία των παραθύρων που χρειάζονται για τις δράσεις του διαχειριστή σε
 * συνεργασία με την κλάση ManagerMenuDialogs.
 * <br>
 * Η ManagerGUI καθορίζει τις παραμέτρους με τις οποίες θα κληθεί η ManagerMenuDialogs και τι γίνεται μετά το κλείσιμο του dialog που δημιουργεί
 * η ManagerMenuDialogs (αν χρειάζεται να γίνει κάτι).
 *
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class ManagerGUI
{

    /**
     * Μέθοδος που χρησιμοποιείται για την υποβολή νέου προϊόντος
     *
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     */
    public static void submit() throws IOException
    {
        ArrayList<Product> products=InitializationsAndUpdates.initializationProducts();
        ManagerMenuDialogs managerMenuDialogs=new ManagerMenuDialogs();

        if(!managerMenuDialogs.isWindowClosedAbruptly())
        {
            ArrayList<String> elementsArray=managerMenuDialogs.getReturnArray();

            if (!Manager.findIfProductExists(elementsArray.get(0),products))
            {
                Manager.createNewProduct(elementsArray.get(0),elementsArray.get(1),elementsArray.get(4),Double.parseDouble(elementsArray.get(2)),Double.parseDouble(elementsArray.get(5)),products);
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Υπάρχει ήδη προϊόν με αυτόν τον τίτλο.", "Σφάλμα", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /**
     * Μέθοδος που χρησιομποιείται για την επεξεργασία ενός προϊόντος
     *
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου products.txt
     */
    public static void edit(Product productToEdit, ArrayList<Product> products) throws IOException
    {

        boolean titleChange, descriptionChange, subcategoryChange, categoryChange, priceChange, quantityChanges;

        SelectCharacteristics selectCharacteristics = new SelectCharacteristics();

        //Αν το παράθυρο επιλογής χαρακτηριστικών δεν κλείσει απότομα, δηλαδή αν επιλεχθούν τα χαρακτηριστικά
        if (!selectCharacteristics.isWindowClosedAbruptly())
        {
            //Αποθηκεύουμε τα νέα χαρακτηριστικά
            titleChange = selectCharacteristics.getTitleChange();
            descriptionChange = selectCharacteristics.getDescriptionChange();
            categoryChange = selectCharacteristics.getCategoryChange();
            subcategoryChange = selectCharacteristics.getSubcategoryChange();
            priceChange = selectCharacteristics.getPriceChange();
            quantityChanges = selectCharacteristics.getQuantityChanges();


            //Όσο ο χρήστης προσπαθεί να αλλάξει την κατηγορία χωρίς να αλλάζει την υποκατηγορία εμφάνισε μήνυμα σφάλματος και ξαναεμφάνισε
            //το μενού επιλογής χαρακτηριστικών
            while (categoryChange && !subcategoryChange && !selectCharacteristics.isWindowClosedAbruptly()) {
                JOptionPane.showMessageDialog(null, "Όταν αλλάζει η κατηγορία πρέπει πάντα να αλλάζει η υποκατηγορία", "Σφάλμα", JOptionPane.WARNING_MESSAGE);

                selectCharacteristics = new SelectCharacteristics();
                if (!selectCharacteristics.isWindowClosedAbruptly()) {
                    titleChange = selectCharacteristics.getTitleChange();
                    descriptionChange = selectCharacteristics.getDescriptionChange();
                    categoryChange = selectCharacteristics.getCategoryChange();
                    subcategoryChange = selectCharacteristics.getSubcategoryChange();
                    priceChange = selectCharacteristics.getPriceChange();
                    quantityChanges = selectCharacteristics.getQuantityChanges();
                }
            }

            //Αν το παράθυρο επιλογής χαρακτηριστικών εξακολουθεί να μην έχει κλείσει απότομα, δηλαδή αν τα χαρακτηριστικά έχουν
            //επιλεχθεί τότε γίνεται η αλλαγή
            if(!selectCharacteristics.isWindowClosedAbruptly())
            {
                boolean[] changes = new boolean[6];
                changes[0] = titleChange;
                changes[1] = descriptionChange;
                changes[2] = priceChange;
                changes[3] = categoryChange;
                changes[4] = subcategoryChange;
                changes[5] = quantityChanges;


                ManagerMenuDialogs managerMenuDialogs=new ManagerMenuDialogs(changes,productToEdit);


                if(!(managerMenuDialogs.isWindowClosedAbruptly()))
                {

                    ArrayList<String> elementsArray = managerMenuDialogs.getReturnArray();

                    String newTitle;
                    String newDescription;
                    String newSubcategory;
                    double newPrice = 0;
                    double newQuantity = 0;


                    int returnArrayPosition = 0;
                    if (changes[0]) {
                        newTitle = elementsArray.get(returnArrayPosition);
                        returnArrayPosition++;

                        productToEdit.setTitle(newTitle);
                    }
                    if (changes[1]) {
                        newDescription = elementsArray.get(returnArrayPosition);
                        returnArrayPosition++;

                        productToEdit.setDescription(newDescription);
                    }
                    if (changes[2]) {
                        try {
                            newPrice = Double.parseDouble(elementsArray.get(returnArrayPosition));
                            if (Double.parseDouble(elementsArray.get(returnArrayPosition)) * 100 != (int) (Double.parseDouble(elementsArray.get(returnArrayPosition)) * 100)) {
                                JOptionPane.showMessageDialog(null, "Η τιμή πρέπει να έχει μέχρι 2 δεκαδικά ψηφία", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException numberFormatException) {
                            JOptionPane.showMessageDialog(null, "Δεν έδωσες αριθμό στην τιμή", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                        } catch (NullPointerException nullPointerException) {
                            JOptionPane.showMessageDialog(null, "Δεν συμπλήρωσες το πεδίο της τιμής", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                        }

                        returnArrayPosition++;

                        productToEdit.setPrice(newPrice);
                    }
                    if (changes[3]) {
                        returnArrayPosition++;
                    }
                    if (changes[4]) {
                        newSubcategory = elementsArray.get(returnArrayPosition);
                        returnArrayPosition++;

                        productToEdit.setSubcategory(newSubcategory);
                    }
                    if (changes[5]) {
                        try {
                            newQuantity = Double.parseDouble(elementsArray.get(returnArrayPosition));
                            if (Double.parseDouble(elementsArray.get(returnArrayPosition)) * 1000 != (int) (Double.parseDouble(elementsArray.get(returnArrayPosition)) * 1000)) {
                                JOptionPane.showMessageDialog(null, "Η ποσότητα πρέπει να έχει μέχρι 3 δεκαδικά ψηφία", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException numberFormatException) {
                            JOptionPane.showMessageDialog(null, "Δεν έδωσες αριθμό στην ποσότητα", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                        } catch (NullPointerException nullPointerException) {
                            JOptionPane.showMessageDialog(null, "Δεν συμπλήρωσες το πεδίο της ποσότητας", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                        }

                        productToEdit.setQuantity(newQuantity);
                    }

                    InitializationsAndUpdates.updateFileProducts(products);

                }

            }

        }
    }

    /**
     * Μέθοδος που χρησιμοποιείται για την εμφάνιση στατιστικών στοιχείων του καταστήματος
     *
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων products.txt και client_details.txt
     */
    public static void showStatistics() throws IOException
    {
        SelectAorB selectAorB=new SelectAorB("Θέλεις να δεις τα προϊόντα που έχουν εξαντληθεί ή τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες","Τα προϊόντα που έχουν εξαντληθεί","Τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες");

        if(!selectAorB.isWindowClosedAbruptly())
        {
            boolean selectDepleted=selectAorB.getSearchA();
            new ManagerMenuDialogs(selectDepleted);
        }
    }

}
