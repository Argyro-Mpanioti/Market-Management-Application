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
