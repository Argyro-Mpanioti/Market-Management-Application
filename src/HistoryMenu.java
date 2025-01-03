import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class HistoryMenu {
    public HistoryMenu(Client client)
    {
        JDialog dialog=new JDialog();
        dialog.setTitle("Ιστορικό παραγγελιών");
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel2=new JPanel();

        JPanel panel=new JPanel();


        if(client.getHistory().size()!=0)
        {
            panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
            for(ClientOrder clientOrder: client.getHistory())
            {
                panel.add(clientOrder.show());
            }

            panel2.setSize(300,300);
            panel2.removeAll();
            panel2.add(panel);

            JScrollPane scrollPane= new JScrollPane();
            scrollPane.setViewportView(panel2);
            dialog.getContentPane().add(scrollPane);
        }
        else
        {
            JLabel label=new JLabel("Δεν έχει γίνει καμία παραγγελία.");

            label.setForeground(Color.red);
            Border borderPanel=BorderFactory.createDashedBorder(Color.GRAY);
            label.setBorder(borderPanel);
            panel.add(label);
            dialog.add(panel);
        }

        dialog.pack();

        dialog.setModal(true);
        dialog.setVisible(true);
    }
}
