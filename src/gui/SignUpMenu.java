package gui;

import api.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

/**
 * Η κλάση SignUpMenu χρησιμοποιείται για τη δημιουργία του μενού εγγραφής νέων πελατών
 *
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class SignUpMenu
{
    JFrame frame; //Το frame που αποτελεί το μενού εγγραφής νέων πελατών

    /**
     * Ο κατασκευαστής της SignUpMenu δημιουργεί το μενού εγγραφής νέων πελατών
     */
    public SignUpMenu()
    {
        frame=new JFrame();
        frame.setTitle("Εγγραφή χρήστη");
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        JPanel panel=new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel panel1 =new JPanel();


        TitledBorder titledBorder = BorderFactory.createTitledBorder(" Εγγραφή χρήστη ");
        panel.setBorder(titledBorder);

        GridLayout layout = new GridLayout(4, 2);
        panel1.setLayout(layout);

        JLabel labelFirstName=new JLabel("Όνομα: ");
        TextField textFieldFirstName=new TextField(10);

        panel1.add(labelFirstName);
        panel1.add(textFieldFirstName);

        JLabel labelLastName=new JLabel("Επίθετο: ");
        TextField textFieldLastName=new TextField(10);

        panel1.add(labelLastName);
        panel1.add(textFieldLastName);

        JLabel labelUsername=new JLabel("username: ");
        TextField textFieldUsername=new TextField(10);

        panel1.add(labelUsername);
        panel1.add(textFieldUsername);

        JLabel labelPassword=new JLabel("password: ");
        JPasswordField passwordField=new JPasswordField(10);

        panel1.add(labelPassword);
        panel1.add(passwordField);

        JPanel panel2 = new JPanel();

        JButton buttonSignUp=new JButton("Εγγραφή");




        //Αν πατηθεί το κουμπί που γράφει Enter τότε γίνεται η εγγραφή
        buttonSignUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try
                {
                    SignUpAction(textFieldFirstName.getText(),textFieldLastName.getText(),textFieldUsername.getText(),new String(passwordField.getPassword()));
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        //Αν πατηθεί το κουμπί Enter στο πληκτρολόγιο ενώ ο χρήστης συμπληρώνει το πεδίο password τότε γίνεται η εγγραφή
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar()==KeyEvent.VK_ENTER)
                {
                    try
                    {
                        SignUpAction(textFieldFirstName.getText(),textFieldLastName.getText(),textFieldUsername.getText(),new String(passwordField.getPassword()));
                    }
                    catch (IOException ex)
                    {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });

        panel2.add(buttonSignUp);

        panel.add(panel1,BorderLayout.CENTER);
        panel.add(panel2,BorderLayout.PAGE_END);

        frame.add(panel);


        //Αν ο χρήστης κλείσει το παράθυρο τότε επιστρέφει στο μενού επιλογής εισόδου ή εγγραφής
        frame.addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                {
                    new LogInOrSignUpMenu();
                }
            }
        });


        frame.setVisible(true);
    }

    /**
     * Η συνάρτηση SingUpAction ελέγχει τι γίνεται όταν ο χρήστης ολοκληρώσει την πληκτρολόγηση των στοιχείων του
     *
     * @param firstName Το όνομα που έχει πληκτρολογήσει ο χρήστης
     * @param lastName Το επίθετο που έχει πληκτρολογήσει ο χρήστης
     * @param username Το username που έχει πληκτρολογήσει ο χρήστης
     * @param password Το password που έχει πληκτρολογήσει ο χρήστης
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων manager_details.txt και client_details.txt
     */
    public void SignUpAction(String firstName, String lastName, String username, String password) throws IOException
    {
        if(firstName.equals("") || lastName.equals("") || username.equals("") || password.equals(""))
        {
            JOptionPane.showMessageDialog(null,"Δεν συμπλήρωσες όλα τα στοιχεία","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
        else if(SignUp.usernameExists(username))
        {
            JOptionPane.showMessageDialog(null,"Αυτό το username δεν είναι διαθέσιμο, παρακαλώ επιλέξτε κάποιο άλλο","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
        else
        {
            SignUp.SignUpClient(firstName,lastName,username,password);
            new LogInOrSignUpMenu();
            frame.dispose();
        }
    }

}
