package gui;

import api.InitializationsAndUpdates;
import api.User;
import api.Manager;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Η κλάση LogInMenu δημιουργεί και διαχειρίζεται το μενού σύνδεσης χρηστών.
 * Παρέχει δυνατότητα σύνδεσης μέσω εισαγωγής username και password, καθώς και
 * επιστροφής στο μενού επιλογής Εγγραφής/Εισόδου σε περίπτωση κλεισίματος του παραθύρου.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class LogInMenu
{
    private static JFrame frame;

    /**
     * Δημιουργεί ένα παράθυρο σύνδεσης για τους χρήστες.
     *
     * @throws IOException Εξαίρεση σε περίπτωση σφάλματος ανάγνωσης δεδομένων.
     */
    public LogInMenu() throws IOException
    {

        frame=new JFrame();
        frame.setTitle("Είσοδος χρήστη");
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);


        JPanel panel=new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel panel1 =new JPanel();


        TitledBorder titledBorder = BorderFactory.createTitledBorder(" Σύνδεση χρήστη ");
        panel.setBorder(titledBorder);

        GridLayout layout = new GridLayout(4, 2);
        panel1.setLayout(layout);


        JLabel labelUsername=new JLabel("username: ");
        TextField textFieldUsername=new TextField(10);

        panel1.add(labelUsername);
        panel1.add(textFieldUsername);

        JLabel labelPassword=new JLabel("password: ");
        JPasswordField passwordField=new JPasswordField(10);

        panel1.add(labelPassword);
        panel1.add(passwordField);

        JPanel panel2 = new JPanel();

        JButton buttonLogIn=new JButton("Είσοδος");
        // Για το κουμπί "Είσοδος"
        buttonLogIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    ManagerClientMenuActions(textFieldUsername,passwordField);
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        // Για το πλήκτρο Enter στο πεδίο password
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar()==KeyEvent.VK_ENTER)
                {
                    try
                    {
                        ManagerClientMenuActions(textFieldUsername,passwordField);
                    }
                    catch (IOException ex)
                    {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });

        panel2.add(buttonLogIn);

        panel.add(panel1,BorderLayout.CENTER);
        panel.add(panel2,BorderLayout.PAGE_END);


        frame.add(panel);

        // Επιστροφή στο μενού επιλογής σε περίπτωση κλεισίματος παραθύρου
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e)
            {
                new LogInOrSignUpMenu();
            }
        });


        frame.setVisible(true);

    }

/**
 * Ελέγχει την εγκυρότητα των στοιχείων εισόδου του χρήστη και ανακατευθύνει στο κατάλληλο μενού
 * ανάλογα με τον τύπο χρήστη (διαχειριστής ή πελάτης).
 *
 * @param textFieldUsername Το πεδίο εισαγωγής του username.
 * @param passwordField     Το πεδίο εισαγωγής του password.
 * @throws IOException Εξαίρεση σε περίπτωση αποτυχίας φόρτωσης δεδομένων ή δημιουργίας μενού.
 */
    public static void ManagerClientMenuActions(TextField textFieldUsername,JPasswordField passwordField) throws IOException
    {
        ArrayList<User> users= InitializationsAndUpdates.initializationUsers();

        String username;
        String password;
        username=textFieldUsername.getText();
        password=new String(passwordField.getPassword());

        boolean existsInSystem=false;
        for(User user:users)
        {
            if(user.getUsername().equals(username) && user.getPassword().equals(password))
            {
                frame.dispose();

                existsInSystem=true;

                ArrayList<String> actions=new ArrayList<>();

                //Αν ο χρήστης είναι διαχειριστής
                if(user instanceof Manager)
                {

                    actions.add("Προσθήκη νέου προϊόντος");
                    actions.add("Αναζήτηση και επεξεργασία προϊόντων");
                    actions.add("Προβολή στατιστικών στοιχείων");

                    new UserMenu("διαχειριστή",actions,user,users);

                }
                //Αλλιώς, είναι πελάτης
                else
                {
                    actions.add("Προσθήκη προϊόντος στο καλάθι");
                    actions.add("Ενημέρωση καλαθιού");
                    actions.add("Προβολή ιστορικού");

                    new UserMenu("πελάτη",actions,user,users);
                }
            }
        }
        // Εμφάνιση μηνύματος σφάλματος αν ο χρήστης δεν βρέθηκε
        if(!existsInSystem)
        {
            JOptionPane.showMessageDialog(frame,"Δεν υπάρχει χρήστης με αυτό το username και αυτόν τον κωδικό","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
    }



}