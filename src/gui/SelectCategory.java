package gui;

import api.InitializationsAndUpdates;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Κλάση που δημιουργεί ένα panel το οποίο περιέχει radioButtons για την επιλογή της κατηγορίας ενός προϊόντος. Η κλάση μπορέι να ζητάει και την
 * υποκατηγορία του προϊόντος καθώς και την ποσότητά του.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class SelectCategory
{
    private String category; //Η κατηγορία που επιλέγεται
    private String subcategory; //Η υποκατηγορία που επιλέγεται
    private SelectSubcategory selectSubcategoryReturn; //Το αντικείμενο της κλάσης SelectSubcategory με το οποίο επιλέχθηκε η υποκατηγορία
    private JPanel panelReturned; //Το panel στο οποίο τοποθετήσαμε τα radioButtons με τις κατηγορίες
    private boolean windowClosedAbruptly; //Το boolean πεδίο που παίρνει την τιμή true αν ο χρήστης έκλεισε απότομα το dialog επιλογής
    //υποκατηγορίας ή το dialog επιλογής ποσότητας, false αν ο χρήστης δεν έκλεισε απότομα αυτά τα dialog
    private ArrayList<JRadioButton> radioButtons; //Το ArrayList στο οποίο τοποθετούμε όλα τα radioButtons των κατηγοριών

    /**
     * Ο κατασκευαστής που δημιουργεί ένα panel το οποίο περιέχει radioButtons για την επιλογή της κατηγορίας ενός προϊόντος και ανάλογα
     * με τις τιμές των παραμέτρων μπορεί να ζητάει την
     *
     * @param askQuantity boolean παράμετρος που παίρνει την τιμή true αν και μόνο αν πρέπει να ζητείται και η ποσότητα του προϊόντος
     * @param askSubcategory boolean παράμετρος που παίρνει την τιμή true αν και μόνο αν πρέπει να ζητείται και η υποκατηγορία του προϊόντος
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    public SelectCategory(boolean askQuantity, boolean askSubcategory) throws IOException
    {
        ArrayList<String []> cat0_subcat=InitializationsAndUpdates.initialization_cat0_subcat();
        windowClosedAbruptly=false;
        radioButtons=new ArrayList<>();
        JPanel panel=new JPanel();

        JLabel label=new JLabel("Διάλεξε κατηγορία:");
        panel.add(label);

        panel.setLayout(new GridLayout(0,1));

        ButtonGroup buttonGroup=new ButtonGroup();
        JRadioButton radioButton;

        for(int i=0;i<cat0_subcat.size();i++)
        {
            radioButton=new JRadioButton(cat0_subcat.get(i)[0]);

            JRadioButton finalRadioButton = radioButton;
            int j = i;
            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    category=finalRadioButton.getText();
                    if(askSubcategory)
                    {
                        SelectSubcategory selectSubcategory=new SelectSubcategory(cat0_subcat.get(j),askQuantity);
                        if(selectSubcategory.isWindowClosedAbruptly())
                        {
                            windowClosedAbruptly=true;
                        }
                        else
                        {
                            selectSubcategoryReturn=selectSubcategory;
                            subcategory=selectSubcategory.getSubcategory();
                        }
                    }
                }
            });
            radioButtons.add(radioButton);
            buttonGroup.add(radioButton);
            panel.add(radioButton);
        }

        panelReturned=panel;

    }


    /**
     * Getter για την κατηγορία που επιλέχτηκε
     *
     * @return Την κατηγορία που επιλέχθηκε
     */
    public String getCategory() {
        return category;
    }

    /**
     * Getter για την υποκατηγορία που επιλέχτηκε
     *
     * @return Την υποκατηγορία που επιλέχθηκε
     */
    public String getSubcategory() {
        return subcategory;
    }

    /**
     * Getter για το selectSubcategoryReturn
     *
     * @return Το αντικείμενο της κλάσης SelectSubcategory με το οποίο επιλέχθηκε η υποκατηγορία
     */
    public SelectSubcategory getSelectSubcategoryReturn() {
        return selectSubcategoryReturn;
    }

    /**
     * Getter για το panel στο οποίο τοποθετήσαμε τα radioButtons με τις κατηγορίες
     *
     * @return Το panel στο οποίο τοποθετήσαμε τα radioButtons με τις κατηγορίες
     */
    public JPanel getPanelReturned() {
        return panelReturned;
    }

    /**
     * Getter για το radioButtons
     *
     * @return Το ArrayList στο οποίο τοποθετούμε όλα τα radioButtons των κατηγοριών
     */
    public ArrayList<JRadioButton> getRadioButtons() {
        return radioButtons;
    }

    /**
     * Getter για το windowClosedAbruptly
     *
     * @return true αν ο χρήστης έκλεισε απότομα το dialog επιλογής υποκατηγορίας ή το dialog επιλογής ποσότητας, false αν ο χρήστης
     * δεν έκλεισε απότομα αυτά τα dialog
     */
    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
