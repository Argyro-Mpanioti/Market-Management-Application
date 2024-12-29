import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

public class UserMenu {
    private JFrame frame;
    String action;
    public UserMenu(String role,ArrayList<String> actions,ArrayList<Product> products,ArrayList<String[]> cat0_subcat,User user)
    {
        makeFrame(role,actions,products,cat0_subcat,user);
    }
    private void makeFrame(String role,ArrayList<String> actions,ArrayList<Product> products,ArrayList<String[]> cat0_subcat,User user)
    {
        frame=new JFrame();

        frame.setTitle("Μενού "+role);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GridLayout layout = new GridLayout(6, 2, 2, 2);
        JPanel panel=new JPanel();
        panel.setLayout(layout);


        TitledBorder border = BorderFactory.createTitledBorder("select action: ");
        panel.setBorder(border);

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
                    try {
                        Main.performAction(role,action,products,cat0_subcat,user);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });


            panel.add(labels.get(i));
            panel.add(buttons.get(i));
        }
        frame.add(panel);
        frame.setVisible(true);
    }

    public String getAction() {
        return action;
    }
}

