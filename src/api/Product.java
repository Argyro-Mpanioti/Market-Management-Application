package api;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Η κλάση Product αντιπροσωπεύει ένα προϊόν του καταστήματος.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class Product implements Serializable
{
    private String title; //Ο τίτλος του προϊόντος
    private String description; //Η περιγραφή του προϊόντος
    private String subcategory; //Η υποκατηγορία του προϊόντος
    private double price; //Η τιμή του προϊόντος
    private double quantity; //Η ποσότητα του προϊόντος
    private int orderCounter; //Το πλήθος των παραγγελιών στο οποίο έχει βρεθεί το προϊόν


    /**
     * Κατασκευαστής που δέχεται τα στοιχεία ενός προϊόντος και το κατσκευάζει
     *
     * @param title Ο τίτλος του προϊόντος
     * @param description Η περιγραφή του προϊόντος
     * @param subcategory Η υποκατηγορία του προϊόντος
     * @param price Η τιμή του προϊόντος
     * @param quantity Η ποσότητα του προϊόντος
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public Product(String title, String description,String subcategory, double price, double quantity)
    {
        this.title=title;
        this.description=description;
        this.subcategory=subcategory;
        this.price=price;
        //Έχουμε σιγουρευτεί ότι η ποσότητα που δίνεται έχει μέχρι και 3 δεκαδικά ψηφία μέσω του searchProduct
        //Όμως υπάρχει περίπτωση να υπάρχει πολύ μικρή απόκλιση στην ποσότητα (π.χ. αντί για 0.473 να εμφανίζεται 0.4730000000000001)
        //Για να αποφευχθεί αυτό κάνουμε την παρακάτω μετατροπή σε δεκαδικό με μέχρι 3 δεκαδικά ψηφία
        quantity=((int)(quantity*1000))/1000.0;
        this.quantity=quantity;
        orderCounter=0;
    }

    /**
     * Κενός κατασκευαστής
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public Product() {}


    /**
     * Μέθοδος που αυξάνει το πλήθος των παραγγελιών στις οποίες έχει εμφανιστεί το προϊόν κατά 1
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public void increaseOrderCounter()
    {
        orderCounter++;
    }

    /**
     * Μέθοδος που μειώνει το πλήθος των παραγγελιών στις οποίες έχει εμφανιστεί το προϊόν κατά 1
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public void resetOrderCounter()
    {
        orderCounter=0;
    }


    /**
     * Μέθοδος που μετατρέπει μία αναπαράσταση του αντικειμένου της Product σε String με βάση τα στοιχεία του.
     * Η αναπαράσταση αυτή γίνεται σύμφωνα με το πως εμφανίζονται τα χαρακτηριστικά του κάθε προϊόντος στο αρχείο products.txt
     *
     * @return Η αναπαράσταση του αντικειμένου της User σε String
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     *
     */
    public String toString()
    {
        StringBuilder stringBuilder=new StringBuilder();
        stringBuilder.append("Τίτλος: "+title+"\n");
        stringBuilder.append("Περιγραφή: "+description+"\n");
        try
        {
            stringBuilder.append("Κατηγορία: "+ getCategory()+"\n");
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
        stringBuilder.append("Υποκατηγορία: "+subcategory+"\n");
        stringBuilder.append("Τιμή: "+price+"€"+"\n");

        int quantityInt =(int) quantity;

        if(quantity == quantityInt)
        {
            stringBuilder.append("Ποσότητα: "+ quantityInt +" "+ kgOrPieces()+"\n");
        }
        else
        {
            stringBuilder.append("Ποσότητα: "+ quantity +" "+ kgOrPieces()+"\n");
        }

        return String.valueOf(stringBuilder);
    }

    /**
     * Συνάρτηση που καθορίζει αν η ποσότητα του προϊόντος μετριέται σε κιλά ή σε τεμάχια με βάση την υποκατηγορία του προϊόντος
     *
     * @return Το String "kg" αν η ποσότητα του προϊόντος μετριέται σε κιλά και το String "τεμάχια" αν η ποσότητα του προϊόντος
     * μετριέται σε τεμάχια
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     *
     */
    public String kgOrPieces()
    {
        if(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά"))
        {
            return "kg";
        }
        else
        {
            return "τεμάχια";
        }
    }

    /**
     * Στατική μέθοδος που δέχεται την υποκατηγορία ενός προϊόντος σε String και καθορίζει αν η ποσότητα του προϊόντος μετριέται
     * σε κιλά ή σε τεμάχια με βάση την υποκατηγορία του προϊόντος
     *
     * @param subcategory Η υποκατηγορία του προϊόντος σε String
     * @return Το String "kg" αν η ποσότητα του προϊόντος μετριέται σε κιλά και το String "τεμάχια" αν η ποσότητα του προϊόντος
     * μετριέται σε τεμάχια
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public static String kgOrPieces(String subcategory)
    {
        if(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά"))
        {
            return "kg";
        }
        else
        {
            return "τεμάχια";
        }
    }

    /**
     * Συνάρτηση που καθορίζει με βάση τις παραμέτρους αν το αντικείμενο θα εμφανιστεί κατά την αναζήτηση των προϊόντων
     *
     * @param searchByTitle true μόνο αν γίνεται αναζήτηση με βάση τον τίτλο του προϊόντος
     * @param searchByCategory true μόνο αν γίνεται αναζήτηση με βάση την κατηγορία του προϊόντος
     * @param searchBySubcategory true μόνο αν γίνεται αναζήτηση με βάση την υποκατηγορία του προϊόντος
     * @param text ο τίτλος που δίνεται από τον χρήστη κατά την αναζήτηση με βάση τον τίτλο, "" αν δεν γίνεται αναζήτηση με βάση τον τίτλο
     * @param category η κατηγορία που δίνεται από τον χρήστη κατά την αναζήτηση με βάση την κατηγορία, null αν δεν γίνεται αναζήτηση με
     *                 βάση την κατηγορία
     * @param subcategory η υποκατηγορία που δίνεται από τον χρήστη κατά την αναζήτηση με βάση την υποκατηγορία, null αν δεν γίνεται αναζήτηση με
     *                    βάση την υποκατηγορία
     * @return true αν το προϊόν εμφανίζεται, false αν το προϊόν δεν εμφανίζεται
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     *
     */
    public boolean isProductShown(boolean searchByTitle, boolean searchByCategory, boolean searchBySubcategory, String text, String category, String subcategory) throws IOException
    {
        //Αρχικά υποθέτουμε ότι το προϊόν εμφανίζεται
        boolean showProduct=true;

        //Αν γίνεται αναζήτηση με βάση τον τίτλο
        if(searchByTitle)
        {
            //Αποθηκεύουμε τον τίτλο του προϊόντος και τον τίτλο που δίνετσι σπό τον χρήστη σε πεζά γράμματα χωρίς τόνους και διαλυτικά
            String productTitle=Manager.toLowerCaseAndReplaceSpecialCharacters(title);
            String textSearched=Manager.toLowerCaseAndReplaceSpecialCharacters(text);

            //Το προϊόν εμφανίζεται μόνο αν ο τίτλος που δίνεται μετά την μετατροπή περιέχεται στον τίτλο του προϊόντος μετά την μετατροπή
            showProduct=productTitle.contains(textSearched);
        }


        //Αν γίνεται αναζήτηση με βάση την υποκατηγορία (τότε αυτόματα γίνεται και αναζήτηση με βάση την κατηγορία)
        if (searchBySubcategory)
        {
            if(subcategory!=null) //Αν έχει δοθεί κάποια υποκατηγορία
            {
                //Αν η υποκατηγορία που δόθηκε διαφέρει από την υποκατηγορία του προϊόντος τότε το προϊόν δεν δείχνεται
                //Αν η υποκατηγορία είναι ίδια τότε σίγουρα και η κατηγορία είναι ίδια
                if (!(this.subcategory.equals(subcategory)))
                {
                    showProduct=false;
                }
            }
        }
        else if(searchByCategory) //Αλλιώς, αν γίνεται αναζήτηση μόνο με βάση την κατηγορία
        {
            if(category!=null) //Αν έχει δοθεί κάποια κατηγορία
            {
                //Αν η κατηγορία που δόθηκε διαφέρει από την κατηγορία του προϊόντος τότε το προϊόν δεν δείχνεται
                if (!(getCategory().equals(category)))
                {
                    showProduct = false;
                }
            }
        }


        //Επιστρέφουμε την boolean μεταβλητή στην οποία αποθηκεύουμε αν το προϊόν δείχνεται ή όχι
        return showProduct;
    }


    /**
     * Αυτή η μέθοδος επιστρέφει την κατηγορία του προϊόντος με βάση την υποκατηγορία του
     *
     * @return Την κατηγορία του προίόντος
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public String getCategory() throws IOException
    {
        ArrayList<String[]> cat0_subcat=InitializationsAndUpdates.initialization_cat0_subcat();
        String productCategory="";
        for (int i = 0; i < cat0_subcat.size(); i++) {
            for (int k = 1; k < cat0_subcat.get(i).length; k++) {
                if (cat0_subcat.get(i)[k].equals(subcategory)) {
                    productCategory = cat0_subcat.get(i)[0];
                }
            }
        }
        if(productCategory.equals(""))
        {
            return null;
        }
        else
        {
            return productCategory;
        }

    }



    /**
     * Συνάρτηση που δέχεται ένα αντικείμενο και καθορίζει αν είναι ίδιο με το αντικείμενο της Product. Δεν μπορούν να υπάρχουν δύο διαφoρετικά
     * αντικείμενα με τον ίδιο τίτλο οπότε ορίζουμε ότι για να είναι δύο αντικείμενα ίδια αρκεί να έχουν τον ίδιο τίτλο
     *
     * @param obj Το αντικείμενο που θέλουμε να ελέγξουμε αν είναι ίδιο με το συγκεκριμένο αντικείμενο της Product (το this)
     * @return true αν είναι ίσα τα αντικείμενα και false αν δεν είναι ίσα
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     *
     */
    public boolean equals(Object obj)
    {
        if(obj==this)
        {
            return true;
        }
        if(!(obj instanceof Product))
        {
            return false;
        }
        Product product=(Product) obj;
        return product.getTitle().equals(this.getTitle());
    }





    /**
     * Getter για τον τίτλο του προϊόντος
     *
     * @return Τον τίτλο του προϊόντος
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public String getTitle() {
        return title;
    }

    /**
     * Getter για την περιγραφή του προϊόντος
     *
     * @return Την περιγραφή του προίόντος
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public String getDescription() {
        return description;
    }


    /**
     * Getter για την υποκατηγορία του προϊόντος
     *
     * @return Την υποκατηγορία του προϊόντος
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public String getSubcategory() {
        return subcategory;
    }

    /**
     * Getter για το πλήθος των παραγγελιών στις οποίες εμφανίζεται το προϊόν
     *
     * @return Το πλήθος των παραγγελιών στις οποίες εμφανίζεται το προϊόν
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public int getOrderCounter() {
        return orderCounter;
    }

    /**
     * Getter για την τιμή του προϊόντος
     *
     * @return Την τιμή του προϊόντος
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public double getPrice() {
        return price;
    }

    /**
     * Getter για την ποσότητα του προϊόντος
     *
     * @return Την ποσότητα του προϊόντος
     *
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     */
    public double getQuantity() {
        return quantity;
    }






    /**
     * Setter για τον τίτλο
     *
     * @param title Ο τίτλος τον οποίο θέτουμε ως τίτλο του προϊόντος
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     *
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Setter για την περιγραφή
     *
     * @param description Η περιγραφή την οποία θέτουμε ως περιγραφή του προϊόντος
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     *
     */
    public void setDescription(String description)
    {
        this.description = description;
    }

    /**
     * Setter για την υποκατηγορία
     *
     * @param subcategory Η υποκατηγορία την οποία θέτουμε ως υποκατηγορία του προϊόντος
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     */
    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }

    /**
     * Setter για την τιμή του προϊόντος
     *
     * @param price Η τιμή την οποία θέτουμε ως τιμή του προϊόντος
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     *
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Setter για την ποσότητα του προϊόντος
     *
     * @param quantity Η ποσότητα την οποία θέτουμε ως ποσότητα του προϊόντος
     *
     * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
     * @author Δέσποινα Νεράκη ΑΕΜ:4777
     */
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }




}


