import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class UsernamePasswordFrame{
    private JFrame frame;
    private String username;
    private String password;

    public UsernamePasswordFrame(ArrayList<User> users,ArrayList<Product> products,ArrayList<String []> cat0_subcat) throws IOException {
        makeFrame(users,products,cat0_subcat);
    }

    public void makeFrame(ArrayList<User> users,ArrayList<Product> products,ArrayList<String []> cat0_subcat) throws IOException
    {
        frame=new JFrame();
        frame.setTitle("Είσοδος χρήστη");
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        GridLayout layout = new GridLayout(6, 2, 2, 2);
        JPanel panel=new JPanel();
        panel.setLayout(layout);

        JLabel labelUsername=new JLabel("username: ");
        TextField textField=new TextField(10);

        panel.add(labelUsername);
        panel.add(textField);

        JLabel labelPassword=new JLabel("password: ");
        JPasswordField passwordField=new JPasswordField(10);

        panel.add(labelPassword);
        panel.add(passwordField);

        JButton button=new JButton("Είσοδος");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                username=textField.getText();
                password= new String(passwordField.getPassword());
                frame.dispose();
                try
                {
                    Main.ManagerClientMenuActions(users,username,password,products,cat0_subcat);
                } catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        panel.add(button);

        frame.add(panel);
        frame.setVisible(true);



    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }


}