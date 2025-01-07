package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Κλάση με την οποία δημιουργούμε το μενού επιλογής υποκατηγορίας και αν χρειαστεί προκαλούμε την δημιουργία του μενού επιλογής ποσότητας
 *
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class SelectSubcategory
{
    private String subcategory; //Η υποκατηγορία που επιλέγεται
    private String quantity; //Η ποσότητα που επιλέγεται
    private boolean windowClosedAbruptly; //Μία boolean μεταβλητή που είναι true αν ο χρήστης έκλεισε απότομα το dialog και
    //false αν ο χρήστης δεν έκλεισε απότομα το dialog

    /**
     * Αυτός ο κατασκευαστής δημιουργεί το dialog με το οποίο ζητάει από τον χρήστη να δώσει την νέα υποκατηγορία.
     * Αν το askQuantity είναι true τότε ζητάται και η νέα ποσότητα με την βοήθεια της κλάσης SelectQuantity.
     *
     * @param subcategoriesOfCategory Ένας πίνακας String που περιέχει τις υποκατηγορίες της κατηγορίας για την οποία
     * @param askQuantity true αν ζητάται και η ποσότητα του αντικειμένου
     */
    public SelectSubcategory(String[] subcategoriesOfCategory, boolean askQuantity)
    {
        windowClosedAbruptly=false;

        JDialog dialog=new JDialog();
        JPanel panel=new JPanel();

        JLabel label=new JLabel("Διάλεξε υποκατηγορία:");
        panel.add(label);
        dialog.add(panel);

        panel.setLayout(new GridLayout(0,1));

        ButtonGroup buttonGroup=new ButtonGroup();
        JRadioButton radioButton;


        for(int i = 1; i< subcategoriesOfCategory.length; i++)
        {
            radioButton=new JRadioButton();
            radioButton.setText(subcategoriesOfCategory[i]);

            JRadioButton finalRadioButton = radioButton;
            radioButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                    subcategory=finalRadioButton.getText();

                    if(askQuantity)
                    {
                        SelectQuantity selectQuantity =new SelectQuantity(subcategory);
                        quantity = selectQuantity.getQuantity();
                        if(selectQuantity.isWindowClosedAbruptly())
                        {
                            windowClosedAbruptly=true;
                        }
                        dialog.dispose();
                    }
                    else
                    {
                        dialog.dispose();
                    }


                }
            });

            buttonGroup.add(radioButton);
            panel.add(radioButton);

        }

        dialog.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                windowClosedAbruptly=true;
                dialog.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                dialog.dispose();
            }
        });

        dialog.setTitle("Επιλογή υποκατηγορίας");
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setModal(true);
        dialog.setVisible(true);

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
     * Getter για την ποσότητα που επιλέχτηκε
     *
     * @return Την ποσότητα που επιλέχτηκε
     */
    public String getQuantity() {
        return quantity;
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
