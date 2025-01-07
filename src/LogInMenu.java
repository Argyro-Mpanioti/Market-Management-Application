import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.ArrayList;

public class LogInMenu {
    private static JFrame frame;
    private String username;
    private String password;

    public LogInMenu(ArrayList<User> users,ArrayList<Product> products, ArrayList<String []> cat0_subcat) throws IOException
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
        buttonLogIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    ManagerClientMenuActions(users,textFieldUsername,passwordField,products,cat0_subcat);
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar()==KeyEvent.VK_ENTER)
                {
                    try
                    {
                        ManagerClientMenuActions(users,textFieldUsername,passwordField,products,cat0_subcat);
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

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                {
                    try
                    {
                        new LogInOrSignUpMenu(users,products,cat0_subcat);
                    }
                    catch (IOException ex)
                    {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });


        frame.setVisible(true);

    }


    public static void ManagerClientMenuActions(ArrayList<User> users, TextField textFieldUsername,JPasswordField passwordField, ArrayList<Product> products, ArrayList<String[]> cat0_subcat) throws IOException
    {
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

                //Αν ο χρήστης είναι διαχειριστής
                if(user instanceof Manager)
                {
                    ArrayList<String> actions=new ArrayList<>();
                    actions.add("submit");
                    actions.add("search and edit");
                    actions.add("show statistics");


                    new UserMenu("διαχειριστή",actions,products,cat0_subcat,user,users);

                }
                //Αλλιώς, είναι πελάτης
                else
                {
                    ArrayList<String> actions=new ArrayList<>();
                    actions.add("add product in basket");
                    actions.add("update basket");
                    actions.add("access history");

                    new UserMenu("πελάτη",actions,products,cat0_subcat,user,users);

                }
            }
        }
        if(!existsInSystem)
        {
            JOptionPane.showMessageDialog(frame,"Δεν υπάρχει χρήστης με αυτό το username και αυτόν τον κωδικό","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
    }



    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }


}