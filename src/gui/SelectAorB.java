package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Αυτή η κλάση χρησιμοποιείται για την δημιουργία ενός dialog με 2 radioButtons από τα οποία μπορεί να επιλεχθεί μόνο το ένα.
 *
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class SelectAorB
{
    private JDialog dialog; //Το dialog με τα 2 radioButtons από τα οποία μπορεί να επιλεχθεί μόνο το ένα
    private boolean searchA,searchB; //Το searchA είναι true μόνο αν έχει επιλεχθεί το 1ο radioButton και το searchB είναι true μόνο αν έχει επιλεχθεί το 2ο radioButton
    private boolean windowClosedAbruptly; //Το boolean πεδίο που καθορίζει αν το dialog έκλεισε απότομα, δηλαδή αν το έκλεισε ο χρήστης χωρίς
    //να πατήσει το κουμπί που γράφει "Enter"


    /**
     * Ο κατασκευαστής καλεί την μέθοδο που δημιουργεί ένα dialog με 2 radioButtons από τα οποία μπορεί να επιλεχθεί μόνο το ένα.
     *
     * @param text Μήνυμα που εμφανίζεται πάνω από τα radioButtons
     * @param textA Μήνυμα 1ου radioButton
     * @param textB Μήνυμα 2ου radioButton
     */
    public SelectAorB(String text, String textA, String textB)
    {
        makeFrame(text,textA,textB);
    }

    /**
     * Μέθοδος που δημιουργεί ένα dialog με 2 radioButtons από τα οποία μπορεί να επιλεχθεί μόνο το ένα.
     *
     * @param text Μήνυμα που εμφανίζεται πάνω από τα radioButtons
     * @param textA Μήνυμα 1ου radioButton
     * @param textB Μήνυμα 2ου radioButton
     */
    public void makeFrame(String text,String textA,String textB)
    {
        windowClosedAbruptly=false;

        dialog=new JDialog();
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel(new BorderLayout());

        JLabel label=new JLabel(text);

        panel.add(label,BorderLayout.PAGE_START);

        JPanel panelCenter=new JPanel(new GridLayout(2,1,10,10));

        JRadioButton radioButtonA=new JRadioButton(textA);
        panelCenter.add(radioButtonA);
        radioButtonA.addItemListener(new ItemListener()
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

        JRadioButton radioButtonB=new JRadioButton(textB);
        panelCenter.add(radioButtonB);
        radioButtonB.addItemListener(new ItemListener()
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

        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(radioButtonA);
        buttonGroup.add(radioButtonB);

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(searchA || searchB)
                {
                    dialog.dispose();
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"Πρέπει να επιλέξεις μία από τις δύο επιλογές","Σφάλμα",JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                windowClosedAbruptly=true;
            }
        });

        panel.add(panelCenter,BorderLayout.CENTER);

        JPanel panelEnd=new JPanel();
        panelEnd.add(button);

        panel.add(panelEnd,BorderLayout.PAGE_END);


        dialog.add(panel);

        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setModal(true);
        dialog.setVisible(true);
    }

    /**
     * Getter για το searchA
     * @return true μόνο αν το έχει επιλεχθεί το πρώτο radioButton
     */
    public boolean getSearchA()
    {
        return searchA;
    }

    /**
     * Getter για το windowClosedAbruptly
     * @return true μόνο αν ο χρήστης πάει να κλήσει το παράθυρο χωρίς να πατήσει το κουμπί
     */
    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
