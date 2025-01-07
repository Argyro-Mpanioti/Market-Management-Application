import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SelectPieces {
    private String pieces;
    private String kgOrPieces;
    public SelectPieces(String subcategory)
    {
        askForPieces(subcategory);
    }

    public void askForPieces(String subcategory)
    {
        if(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά"))
        {
            kgOrPieces="kg";
        }
        else
        {
            kgOrPieces="τεμάχια";
        }

        JDialog dialog=new JDialog();
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel panel2=new JPanel();
        JLabel label=new JLabel("Δώσε ποσότητα σε " +kgOrPieces+" : ");
        panel2.add(label);

        TextField textField=new TextField(10);
        panel2.add(textField);

        JButton button=new JButton("Enter");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                doAction(textField,dialog);
            }
        });

        textField.addKeyListener(new KeyAdapter()
        {
             @Override
             public void keyPressed(KeyEvent e) {
                 if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                     doAction(textField,dialog);
                 }
             }
         });

        panel2.add(button);

        dialog.add(panel2);
        dialog.setModal(true);
        dialog.setVisible(true);
    }

    private void doAction(TextField textField,JDialog dialog)
    {
        if(kgOrPieces.equals("kg"))
        {
            try
            {
                String quantityString=textField.getText();
                quantityString=quantityString.replace(",",".");
                Double.parseDouble(quantityString);
                pieces=quantityString;
                dialog.dispose();
            }
            catch(NumberFormatException numberFormatException)
            {
                JOptionPane.showMessageDialog(null,"Δεν έδωσες αριθμό στην ποσότητα","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
            }
            catch (NullPointerException nullPointerException)
            {
                JOptionPane.showMessageDialog(null,"Δεν συμπλήρωσες το πεδίο της ποσότητας","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
            }
        }
        else
        {
            try
            {
                String quantityString=textField.getText();
                Integer.parseInt(quantityString);
                pieces=quantityString;
                dialog.dispose();
            }
            catch(NumberFormatException numberFormatException)
            {
                JOptionPane.showMessageDialog(null,"Τα τεμάχια πρέπει να είναι ακέραιος αριθμός","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
            }
            catch (NullPointerException nullPointerException)
            {
                JOptionPane.showMessageDialog(null,"Δεν συμπλήρωσες το πεδίο της ποσότητας","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public String getPieces() {
        return pieces;
    }

    public String getKgOrPieces() {
        return kgOrPieces;
    }
}
