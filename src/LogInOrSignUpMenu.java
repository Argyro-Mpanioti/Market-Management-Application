import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

public class LogInOrSignUpMenu {
    public LogInOrSignUpMenu(ArrayList<User> users,ArrayList<Product> products, ArrayList<String []> cat0_subcat) throws IOException {

        ArrayList<Client> clients=new ArrayList<>();
        for(User user:users)
        {
            if(user instanceof Client)
            {
                clients.add((Client) user);
            }
        }

        JFrame frame=new JFrame();
        frame.setTitle("Είσοδος ή Εγγραφή");
        frame.setSize(300, 80);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel=new JPanel();


        JButton buttonSignUp=new JButton("Εγγραφή");
        buttonSignUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try
                {
                    SignUpMenu signUpMenu=new SignUpMenu(clients,users,products,cat0_subcat);
                    frame.dispose();
                }
                catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        JButton buttonLogIn=new JButton("Είσοδος");

        buttonLogIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try
                {
                    new LogInMenu(users,products,cat0_subcat);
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
