package gui;

import api.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Η κλάση UserMenu δημιουργεί το κύριο μενού χρήστη με βάση τον ρόλο (πελάτης ή διαχειριστής).
 * Παρέχει τις αντίστοιχες επιλογές δράσεων και διαχειρίζεται τη ροή του προγράμματος.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 */
public class UserMenu
{
    private JDialog dialog;
    String action;

    /**
     * Κατασκευαστής της κλάσης UserMenu.
     *
     * @param role       Ο ρόλος του χρήστη (π.χ. "πελάτη" ή "διαχειριστή").
     * @param actions    Λίστα διαθέσιμων δράσεων για τον χρήστη.
     * @param user       Το αντικείμενο του χρήστη που είναι συνδεδεμένος.
     * @param users      Λίστα όλων των χρηστών του συστήματος.
     * @throws IOException αν παρουσιαστεί σφάλμα με τα αρχεία
     */
    public UserMenu(String role,ArrayList<String> actions,User user,ArrayList<User> users) throws IOException
    {
        makeDialog(role,actions,user,users);
    }

  /**
     * Δημιουργεί το παράθυρο του μενού χρήστη.
     *
     * @param role       Ο ρόλος του χρήστη.
     * @param actions    Λίστα διαθέσιμων δράσεων.
     * @param user       Ο χρήστης που είναι συνδεδεμένος.
     * @param users      Λίστα όλων των χρηστών.
     */
    private void makeDialog(String role,ArrayList<String> actions,User user,ArrayList<User> users)
    {
        dialog=new JDialog();

        dialog.setTitle("Μενού "+role);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);


        dialog.setModal(true);

        GridLayout layout = new GridLayout(6, 2, 2, 2);

        JPanel panel=new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel panel1 =new JPanel();
        panel1.setLayout(layout);


        TitledBorder border = BorderFactory.createTitledBorder("Επίλεξε δράση: ");
        panel1.setBorder(border);

        ArrayList<JLabel> labels=new ArrayList<>();
        for(String action2:actions)
        {
            labels.add(new JLabel(action2+": "));
        }

        ArrayList<JButton> buttons=new ArrayList<>();

        for(int i=0;i<actions.size();i++)
        {
            buttons.add(new JButton());

            final int j=i;

            buttons.get(i).addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    action=labels.get(j).getText();
                    action=action.substring(0,action.length()-2);
                    try
                    {
                        performAction(role,action,user);
                        dialog.setModal(true);
                    }
                    catch (IOException ex)
                    {
                        throw new RuntimeException(ex);
                    }
                }
            });




            panel1.add(labels.get(i));
            panel1.add(buttons.get(i));
        }

        panel.add(panel1,BorderLayout.CENTER);


        // Προσθήκη κουμπιού αποσύνδεσης
        JPanel panel2=new JPanel();
        JButton buttonLogOut=new JButton("Αποσύνδεση");

        buttonLogOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(dialog,"Αποσυνδέθηκες");
                if(role.equals("πελάτη"))
                {
                    try
                    {
                        ((Client)user).removeBasketItems();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }

                dialog.dispose();
                new LogInOrSignUpMenu();
            }
        });



        panel2.add(buttonLogOut);

        panel.add(panel2,BorderLayout.PAGE_END);

        dialog.add(panel);


        // Παράθυρο επιβεβαίωσης για κλείσιμο εφαρμογής
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                {
                    int answer;
                    answer=JOptionPane.showConfirmDialog(dialog,"Είσαι σίγουρος πως θέλεις να κλείσεις την εφαρμογή?","Μήνυμα",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
                    if(answer==JOptionPane.YES_OPTION)
                    {
                        if(role.equals("πελάτη"))
                        {
                            try
                            {
                                ((Client)user).removeBasketItems();
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                        }
                        System.exit(0);
                    }
                    else
                    {
                        try
                        {
                            new UserMenu(role,actions,user,users);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
            }
        });

        dialog.setModal(true);
        dialog.setVisible(true);
    }


     /**
     * Εκτελεί την επιλεγμένη δράση του χρήστη.
     *
     * @param role       Ο ρόλος του χρήστη.
     * @param action     Η επιλεγμένη δράση.
     * @param user       Ο χρήστης που είναι συνδεδεμένος.
     * @throws IOException Εξαίρεση αν αποτύχει η εκτέλεση της δράσης.
     */
    public void performAction(String role,String action,User user) throws IOException
    {
        if(role.equals("διαχειριστή"))
        {
            if(action.equals("Προσθήκη νέου προϊόντος"))
            {
                ManagerGUI.submit();
            }
            else if(action.equals("Αναζήτηση και επεξεργασία προϊόντων"))
            {
                UserGUI userGUI=new UserGUI();
                userGUI.search(user);
            }
            else if(action.equals("Προβολή στατιστικών στοιχείων"))
            {
                ManagerGUI.showStatistics();
            }
        }
        else
        {
            if(action.equals("Προσθήκη προϊόντος στο καλάθι"))
            {
                UserGUI userGUI=new UserGUI();
                userGUI.search(user);
            }
            else if(action.equals("Ενημέρωση καλαθιού"))
            {
                new BasketMenu(((Client)user));
            }
            else if(action.equals("Προβολή ιστορικού"))
            {
                new HistoryMenu(((Client)user));
            }
        }
    }

}

