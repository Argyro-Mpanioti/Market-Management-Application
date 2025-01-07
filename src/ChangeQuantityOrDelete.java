import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangeQuantityOrDelete {
    private JFrame frame;
    private String answer;
    public ChangeQuantityOrDelete()
    {
        makeFrame();
    }
    private void makeFrame()
    {
        frame=new JFrame();
        frame=new JFrame();
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel();

        JRadioButton changeQuantity=new JRadioButton("Αλλαγή ποσότητας");
        JRadioButton delete=new JRadioButton("Διαγραφή προϊόντος από το καλάθι");

        panel.add(changeQuantity);
        panel.add(delete);

        changeQuantity.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                answer=changeQuantity.getText();
            }
        });

        delete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                answer=delete.getText();
            }
        });

        frame.add(panel);

        frame.setVisible(true);
    }

    public String getAnswer() {
        return answer;
    }
}
