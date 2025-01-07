import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.ArrayList;

public class UserMenu {
    private JDialog dialog;
    String action;
    public UserMenu(String role,ArrayList<String> actions,ArrayList<Product> products,ArrayList<String[]> cat0_subcat,User user,ArrayList<User> users)
    {
        makeDialog(role,actions,products,cat0_subcat,user,users);
    }


    private void makeDialog(String role,ArrayList<String> actions,ArrayList<Product> products,ArrayList<String[]> cat0_subcat,User user,ArrayList<User> users)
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


        TitledBorder border = BorderFactory.createTitledBorder("select action: ");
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
                        dialog.setModal(false);
                        performAction(role,action,products,cat0_subcat,user);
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


        JPanel panel2=new JPanel();
        JButton buttonLogOut=new JButton("Αποσύνδεση");

        buttonLogOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(dialog,"Αποσυνδέθηκες");
                try
                {
                    dialog.dispose();
                    new LogInOrSignUpMenu(users,products,cat0_subcat);
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });



        panel2.add(buttonLogOut);

        panel.add(panel2,BorderLayout.PAGE_END);

        dialog.add(panel);


        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                {
                    int answer;
                    answer=JOptionPane.showConfirmDialog(dialog,"Είσαι σίγουρος πως θέλεις να κλείσεις την εφαρμογή?","Μήνυμα",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
                    if(answer==JOptionPane.YES_OPTION)
                    {
                        System.exit(0);
                    }
                    else
                    {
                        new UserMenu(role,actions,products,cat0_subcat,user,users);
                    }
                }
            }
        });

        dialog.setModal(true);
        dialog.setVisible(true);
    }

    public static void performAction(String role,String action,ArrayList<Product> products,ArrayList<String[]> cat0_subcat,User user) throws IOException {
        if(role.equals("διαχειριστή"))
        {
            if(action.equals("submit"))
            {
                ((Manager)user).submit(cat0_subcat,products);
            }
            else if(action.equals("search and edit"))
            {
                user.search(cat0_subcat,products);
            }
            else if(action.equals("show statistics"))
            {
                ((Manager)user).showStatistics(products,cat0_subcat);
            }
        }
        else
        {
            if(action.equals("add product in basket"))
            {
                user.search(cat0_subcat,products);
            }
            else if(action.equals("update basket"))
            {
                ((Client)user).updateBasket();
            }
            else if(action.equals("access history"))
            {
                ((Client)user).accessHistory();
            }
        }
    }

}

