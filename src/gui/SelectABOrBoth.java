package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Αυτή η κλάση χρησιμοποιείται για την δημιουργία ενός dialog με δύο checkBoxes όπου μπορεί να επιλεχθεί κανένα ή ένα από τα δύο ή και τα δύο
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 *
 */
public class SelectABOrBoth
{
    private JDialog dialog; //Το dialog που περιέχει τα 2 checkBoxes
    private boolean searchA,searchB; //Το searchA είναι true μόνο αν έχει επιλεχθεί το 1ο checkBox και το searchB είναι true μόνο αν έχει επιλεχθεί το 2ο checkBox
    private boolean windowClosedAbruptly; //Το boolean πεδίο που καθορίζει αν το dialog έκλεισε απότομα, δηλαδή αν το έκλεισε ο χρήστης χωρίς
    //να πατήσει το κουμπί που γράφει "Enter"

    /**
     * Ο κατασκευαστής καλεί την μέθοδο που δημιουργεί ένα dialog με 2 checkBoxes από τα οποία μπορεί να επιλεχθεί κανένα ή το ένα από τα δύο ή
     * και τα δύο.
     *
     * @param text Μήνυμα που εμφανίζεται πάνω από τα checkBoxes
     * @param textA Μήνυμα 1ου checkBox
     * @param textB Μήνυμα 2ου checkBox
     */
    public SelectABOrBoth(String text,String textA,String textB)
    {
        makeFrame(text,textA,textB);
    }

    /**
     * Μέθοδος που δημιουργεί ένα dialog με 2 checkBoxes από τα οποία μπορεί να επιλεχθεί κανένα ή το ένα από τα δύο ή
     * και τα δύο.
     *
     * @param text Μήνυμα που εμφανίζεται πάνω από τα checkBoxes
     * @param textA Μήνυμα 1ου checkBox
     * @param textB Μήνυμα 2ου checkBox
     */
    public void makeFrame(String text,String textA,String textB)
    {
        windowClosedAbruptly=false;

        dialog=new JDialog();
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        dialog.setLayout(new BorderLayout());


        JPanel panelPageStart=new JPanel();
        JLabel label=new JLabel(text);
        panelPageStart.add(label);


        JPanel panelCenter=new JPanel();
        panelCenter.setLayout(new GridLayout(2,1));
        JCheckBox checkBoxA=new JCheckBox(textA);
        panelCenter.add(checkBoxA);
        checkBoxA.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e) {

                if (e.getStateChange() == ItemEvent.SELECTED) {
                    searchA=true;
                } else {
                    searchA=false;
                }
            }
        });

        JCheckBox checkBoxB=new JCheckBox(textB);
        panelCenter.add(checkBoxB);
        checkBoxB.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent e)
            {

                if (e.getStateChange() == ItemEvent.SELECTED)
                {
                    searchB=true;
                } else
                {
                    searchB=false;
                }
            }
        });

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });

        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                windowClosedAbruptly=true;
            }
        });

        JPanel panelPageEnd=new JPanel();
        panelPageEnd.add(button);

        dialog.add(panelPageEnd,BorderLayout.PAGE_START);
        dialog.add(panelCenter,BorderLayout.CENTER);
        dialog.add(panelPageEnd,BorderLayout.PAGE_END);

        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setModal(true);
        dialog.setVisible(true);
    }

    /**
     * Getter για το searchA
     * @return true μόνο αν το έχει επιλεχθεί το πρώτο checkBox
     */
    public boolean getSearchA()
    {
        return searchA;
    }

    /**
     * Getter για το searchB
     * @return true μόνο αν το έχει επιλεχθεί το δεύτερο checkBox
     */
    public boolean getSearchB()
    {
        return searchB;
    }

    /**
     * Getter για το windowClosedAbruptly
     * @return true μόνο αν ο χρήστης πάει να κλήσει το παράθυρο χωρίς να πατήσει το κουμπί
     */
    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
