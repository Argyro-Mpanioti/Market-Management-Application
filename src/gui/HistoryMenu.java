package gui;

import api.Client;
import api.ClientOrder;
import api.ProductOrder;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**
 * Η κλάση HistoryMenu εμφανίζει το ιστορικό παραγγελιών ενός πελάτη.
 * Εάν υπάρχουν παραγγελίες, εμφανίζει το ιστορικό με τη μορφή λίστας.
 * Εάν δεν υπάρχουν παραγγελίες, εμφανίζει κατάλληλο μήνυμα.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class HistoryMenu {

     /**
     * Δημιουργεί και εμφανίζει ένα παράθυρο με το ιστορικό παραγγελιών του πελάτη.
     *
     * @param client Ο πελάτης του οποίου το ιστορικό παραγγελιών θα προβληθεί.
     */
    public HistoryMenu(Client client)
    {
        // Δημιουργεί το παράθυρο
        JDialog dialog=new JDialog();
        dialog.setTitle("Ιστορικό παραγγελιών");
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Δημιουργεί τα πάνελ που χρησιμοποιούνται για την εμφάνιση περιεχομένου
        JPanel panel2=new JPanel();

        JPanel panel=new JPanel();


        // Ελέγχει αν υπάρχουν παραγγελίες στο ιστορικό του πελάτη
        if(client.getHistory().size()!=0)
        {
            // Εμφάνιση των παραγγελιών σε μορφή λίστας
            panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
            for(ClientOrder clientOrder: client.getHistory())
            {
                panel.add(show(clientOrder));
            }

            panel2.setSize(300,300);
            panel2.removeAll();
            panel2.add(panel);

            // Προσθήκη του πάνελ σε scroll pane
            JScrollPane scrollPane= new JScrollPane();
            scrollPane.setViewportView(panel2);
            dialog.getContentPane().add(scrollPane);
        }
        else
        {
            // Εμφάνιση μηνύματος όταν δεν υπάρχουν παραγγελίες
            JLabel label=new JLabel("Δεν έχει γίνει καμία παραγγελία.");

            label.setForeground(Color.red);
            Border borderPanel=BorderFactory.createDashedBorder(Color.GRAY);
            label.setBorder(borderPanel);
            panel.add(label);
            dialog.add(panel);
        }

        // Ρυθμίζει τις διαστάσεις και εμφανίζει το παράθυρο
        dialog.pack();

        dialog.setModal(true);
        dialog.setVisible(true);
    }

/**
 * Δημιουργεί και επιστρέφει ένα γραφικό περιβάλλον χρήστη (JPanel) για την εμφάνιση
 * των στοιχείων της παραγγελίας.
 *
 * Αυτή η μέθοδος εμφανίζει την ημερομηνία της παραγγελίας,
     * προσθέτει τα προϊόντα της παραγγελίας με τις αντίστοιχες ποσότητες,
     * εμφανίζει το συνολικό κόστος της παραγγελίας και
     * δημιουργεί ένα περίγραμμα γύρω από το πάνελ.
 *
 * @return ένα JPanel που περιέχει τα στοιχεία της παραγγελίας.
 */
    public JPanel show(ClientOrder clientOrder)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));

        JLabel labelDate=new JLabel("Ημερομηνία παραγγελίας: "+clientOrder.getDate());
        panel.add(labelDate);


        JPanel panelProducts=new JPanel();

        panelProducts.setLayout(new BoxLayout(panelProducts,BoxLayout.Y_AXIS));

        for(ProductOrder productOrder:clientOrder.getProductOrders())
        {
            JPanel panelProduct=BasketMenu.show(productOrder.getQuantity(),productOrder.getProduct());
            panelProducts.add(panelProduct);
        }


        panel.add(panelProducts);


        JLabel labelCost=new JLabel("Κόστος παραγγελίας: "+clientOrder.getCost());
        panel.add(labelCost);

        Border border=BorderFactory.createLineBorder(Color.BLUE);
        panel.setBorder(border);

        return panel;
    }
}
