package gui;

import api.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Κλάση που χρησιμοποιείται για την δημιουργία ενός dialog στο οποίο ο χρήστης δίνει την ποσότητα ενός προϊόντος
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class SelectQuantity
{
    //Η ποσότητα του προϊόντος
    private String quantity;
    //Boolean μεταβλητή που παίρνει την τιμή true αν το dialog κλείνει απότομα και την τιμή false αν δεν κλείνει απότομα
    private boolean windowClosedAbruptly;

    /**
     * Κατασκευαστής που δέχεται την υποκατηγορία ενός προϊόντος και καλεί την μέθοδο που ζητάει την ποσότητά του σε κιλά ή τεμάχια
     * ανάλογα με την υποκατηγορία
     *
     * @param subcategory Η υποκατηγορία του προϊόντος του οποίου την ποσότητα ζητάμε
     */
    public SelectQuantity(String subcategory)
    {
        askForQuantity(subcategory);
    }

    /**
     * Μέθοδος που δημιουργεί και εμφανίζει το dialog που ζητάει την ποσότητά ενός προϊόντος σε κιλά ή τεμάχια ανάλογα με την υποκατηγορία
     *
     * @param subcategory Η υποκατηγορία του προϊόντος
     */
    public void askForQuantity(String subcategory)
    {
        //Η kgOrPieces έχει το String "kg" αν τα προϊόντα της υποκατηγορίας μετρούνται σε κιλά και το String "τεμάχια" αν τα προϊόντα της
        //υποκατηγρίας μετρούνται σε τεμάχια
        String kgOrPieces=Product.kgOrPieces(subcategory);

        JDialog dialog=new JDialog();
        dialog.setTitle("Επιλογή ποσότητας");
        dialog.setSize(300, 100);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        JPanel panel2=new JPanel();
        JLabel label=new JLabel("Δώσε ποσότητα σε " +kgOrPieces+" : ");
        panel2.add(label);

        TextField textField=new TextField(10);
        panel2.add(textField);

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener()
        {
            //Αν πατηθεί το κουμπί που γράφει Enter τότε καλείται η συνάρτηση doAction
            @Override
            public void actionPerformed(ActionEvent e) {
                doAction(textField,dialog,kgOrPieces);
            }
        });

        textField.addKeyListener(new KeyAdapter()
        {
            //Αν πατηθεί το κουμπί Enter στο πληκτρολόγια τότε καλείται η συνάρτηση doAction
             @Override
             public void keyPressed(KeyEvent e)
             {
                 if (e.getKeyChar() == KeyEvent.VK_ENTER)
                 {
                     doAction(textField,dialog,kgOrPieces);
                 }
             }
         });

        //Βρίσκουμε αν το παράθυρο έκλεισε απότομα
        windowClosedAbruptly=false;
        dialog.addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                //Όταν ο χρήστης πάει να κλήσει το παράθυρο τότε εμφανίζουμε ένα μήνυμα που να τον ρωτάει αν είανι σίγουρος ότι θέλει να κλείσει
                //το παράθυρο
                int answer;
                answer=JOptionPane.showConfirmDialog(dialog,"Είσαι σίγουρος πως θέλεις να κλείσεις το παράθυρο?","Μήνυμα",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
                if(answer==JOptionPane.YES_OPTION)
                {
                    //Αν ο χρήστης επιλέξει να κλήσει το παράθυρο τότε θέτουμε το windowClosedAbruptly σε true και κλείνουμε το παράθυρο
                    windowClosedAbruptly=true;
                    dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    dialog.dispose();
                }
            }
        });

        panel2.add(button);

        dialog.add(panel2);
        dialog.setModal(true);
        dialog.setVisible(true);
    }

    /**
     * Μέθοδος που καλέιται όταν πατηθεί το κουμπί Enter ή το Enter στο πληκτρολόγιο
     *
     * @param textField Το textField στο οποίο δίνεται η ποσότητα
     * @param dialog Το dialog στο οποίο ζητάμε την ποσότητα
     * @param kgOrPieces Η kgOrPieces έχει το String "kg" αν τα προϊόντα της υποκατηγορίας μετρούνται σε κιλά και το String "τεμάχια" αν τα
     *                  προϊόντα της υποκατηγρίας μετρούνται σε τεμάχια
     */
    private void doAction(TextField textField,JDialog dialog,String kgOrPieces)
    {
        //Αποθηκεύουμε στο String quantityString την συμβολοσειρά που δίνεται στο textField
        String quantityString=textField.getText();

        //Αν το προϊόν μετριέται σε κιλά
        if(kgOrPieces.equals("kg"))
        {
            try
            {
                //Αν υπάρχει κόμμα στην τιμή που δίνεται τότε το μετατρέπουμε σε τελεία
                quantityString=quantityString.replace(",",".");

                //Αν δοθεί αρνητικός αριθμός ή αν δοθεί αριθμός με περισσότερα από 3 δεκαδικά ψηφία
                if(Double.parseDouble(quantityString)<0 || Double.parseDouble(quantityString)*1000!=(int)(Double.parseDouble(quantityString)*1000))
                {
                    throw new NumberFormatException();
                }

                //Αν δοθεί κατάλληλη τιμή τότε δεν πετάγεται το NumberFormatException και η τιμή που δίνεται ορίζεται ως quantity
                //και το dialog κλείνει
                quantity=quantityString;
                dialog.dispose();
            }
            //Αν δοθεί αρνητικός αριθμός ή αν δοθεί αριθμός με περισσότερα από 3 δεκαδικά ψηφία ή αν δεν δοθεί αριθμός και το textField δεν
            //συμπληρωθεί ή αν δεν δοθεί αριθμός και δοθεί άλλος χαρακτήρας
            catch(NumberFormatException numberFormatException)
            {
                JOptionPane.showMessageDialog(null,"Τα κιλά πρέπει να είναι θετικός αριθμός με μέχρι 3 δεκαδικά ψηφία","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
            }
        }
        else //Αλλιώς αν μετρέται σε τεμάχια
        {
            try
            {
                //Αν δοθεί αρνητικός αριθμός
                if(Integer.parseInt(quantityString)<0)
                {
                    throw new NumberFormatException();
                }

                //Αν δοθεί κατάλληλη τιμή τότε δεν πετάγεται το NumberFormatException και η τιμή που δίνεται ορίζεται ως quantity
                //και το dialog κλείνει
                quantity=quantityString;
                dialog.dispose();
            }
            //Αν δοθεί αρνητικός αριθμός ή αν δεν δοθεί αριθμός και το textField δεν συμπληρωθεί ή αν δεν δοθεί αριθμός και δοθεί άλλος χαρακτήρας
            catch(NumberFormatException numberFormatException)
            {
                JOptionPane.showMessageDialog(null,"Τα τεμάχια πρέπει να είναι θετικός ακέραιος αριθμός","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Getter που επιστρέφει την ποσότητα του προϊόντος
     * @return την ποσότητα του προϊόντος
     */
    public String getQuantity() {
        return quantity;
    }

    /**
     * Getter που επιστρέφει το windowClosedAbruptly
     * @return true αν το dialog επιλογής της ποσότητας κλείνει απότομα, false αν το παράθυρο επιλογής δεν κλείνει απότομα
     */
    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
