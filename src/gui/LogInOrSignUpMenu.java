package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

/**
 * Η κλάση LogInOrSignUpMenu δημιουργεί το αρχικό μενού επιλογής μεταξύ εγγραφής νέου χρήστη ή εισόδου σε υπάρχον λογαριασμό.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class LogInOrSignUpMenu
{
    /**
     * Κατασκευαστής για τη δημιουργία του μενού επιλογής Εγγραφής ή Εισόδου.
     */
    public LogInOrSignUpMenu()
    {

        JFrame frame=new JFrame();
        frame.setTitle("Είσοδος ή Εγγραφή");
        frame.setSize(300, 80);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel=new JPanel();


         // Κουμπί για Εγγραφή (Sign Up)
        JButton buttonSignUp=new JButton("Εγγραφή");
        buttonSignUp.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {

                //Αν πατηθεί το κουμπί της εγγραφής τότε κλείνει το μενού επιλογής εγγραφής ή εισόδου και ανοίγει το μενού εγγραφής
                new SignUpMenu();
                frame.dispose();

            }
        });

        // Κουμπί για Είσοδο (Log In)
        JButton buttonLogIn=new JButton("Είσοδος");

        buttonLogIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try
                {
                    //Αν πατηθεί το κουμπί της εισόδου τότε κλείνει το μενού επιλογής εγγραφής ή εισόδου και ανοίγει το μενού εισόδου
                    new LogInMenu();
                    frame.dispose();
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        panel.add(buttonSignUp);
        panel.add(buttonLogIn);


        frame.add(panel);
        frame.setVisible(true);

    }

}
