import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class SignUpMenu {
    JFrame frame;
    String firstName;
    String lastName;
    String username;
    String password;
    public SignUpMenu(ArrayList<Client> clients,ArrayList<User> users,ArrayList<Product> products, ArrayList<String []> cat0_subcat) throws IOException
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




        buttonSignUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SignUp(textFieldFirstName,textFieldLastName,textFieldUsername,passwordField,clients,users,products,cat0_subcat);
            }
        });

        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar()==KeyEvent.VK_ENTER)
                {
                    SignUp(textFieldFirstName,textFieldLastName,textFieldUsername,passwordField,clients,users,products,cat0_subcat);
                }
            }
        });

        panel2.add(buttonSignUp);

        panel.add(panel1,BorderLayout.CENTER);
        panel.add(panel2,BorderLayout.PAGE_END);

        frame.add(panel);


        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                {
                    try {
                        LogInOrSignUpMenu logInOrSignUpMenu=new LogInOrSignUpMenu(users,products,cat0_subcat);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });


        frame.setVisible(true);
    }

    public void SignUp(TextField textFieldFirstName,TextField textFieldLastName,TextField textFieldUsername,JPasswordField passwordField,ArrayList<Client> clients,ArrayList<User> users,ArrayList<Product> products,ArrayList<String []> cat0_subcat)
    {
        firstName=textFieldFirstName.getText();
        lastName=textFieldLastName.getText();
        username=textFieldUsername.getText();
        password=new String(passwordField.getPassword());
        boolean usernameExists=false;

        for(Client client:clients)
        {
            if(client.getUsername().equals(username))
            {
                usernameExists=true;
            }
        }


        if(usernameExists)
        {
            JOptionPane.showMessageDialog(frame,"Αυτό το username υπάρχει ήδη, παρακαλώ επιλέξτε κάποιο άλλο","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
        else
        {
            try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("src/resources/client_details.txt")))){


                for(Client client:clients)
                {
                    out.write(client.toString());
                }


                /*
                String line;

                InputStream f;
                f = Main.class.getResourceAsStream("/resources/client_details.txt");
                try (BufferedReader in = new BufferedReader(new InputStreamReader(f))) {
                    while((line=in.readLine())!=null)
                }

                 */




                Client newClient=new Client(firstName,lastName,username,password);
                clients.add(newClient);

                users.add(newClient);

                out.write(newClient.toString());
                new LogInOrSignUpMenu(users,products,cat0_subcat);
            }
            catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            frame.dispose();
        }
    }

}
