package gui;

import api.*;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

/**
 * Η κλάση αυτή αναπαριστά το μενού καλάθι της εφαρμογής. Παρέχει τη δυνατότητα εμφάνισης των προϊόντων στο καλάθι,
 * την εμφάνιση του συνολικού κόστους και την αλληλεπίδραση με τον χρήστη για τη διαχείριση της παραγγελίας.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class BasketMenu {


    private JDialog dialog;              // Παράθυρο για την εμφάνιση του μενού καλάθι
    private JLabel labelCost;            // Ετικέτα για την εμφάνιση του συνολικού κόστους
    JPanel panelShowProducts;           // Πάνελ για την εμφάνιση των προϊόντων του καλαθιού
    ArrayList<JPanel> panelProducts;    // Λίστα από πάνελ που περιέχουν τα προϊόντα του καλαθιού
    private ClientOrder clientOrder;     // Η παραγγελία του πελάτη που περιέχει τα προϊόντα του καλαθιού

/**
 * Δημιουργεί ένα νέο μενού καλαθιού για τον δεδομένο πελάτη και αρχικοποιεί το παράθυρο.
 * Εισάγει την παραγγελία του πελάτη και δημιουργεί το παράθυρο με τη χρήση της μεθόδου makeDialog.
 *
 * @param client Ο πελάτης για τον οποίο δημιουργείται το μενού καλαθιού
 */
    public BasketMenu(Client client)
    {
        clientOrder=client.getClientOrder();
        dialog=new JDialog();
        makeDialog(client);
    }

/**
 * Δημιουργεί και ρυθμίζει το παράθυρο για την εμφάνιση του καλαθιού του πελάτη.
 * Το παράθυρο περιλαμβάνει τις πληροφορίες των προϊόντων στο καλάθι, την εμφάνιση του συνολικού κόστους
 * και επιλογές για επεξεργασία ή διαγραφή προϊόντων από το καλάθι.
 *
 * @param client Ο πελάτης για τον οποίο δημιουργείται το μενού καλαθιού
 */
    private void makeDialog(Client client)
    {
        JPanel panelUp;              // Πάνελ για το πάνω μέρος της οθόνης
        JPanel panelCenter;          // Πάνελ για το κεντρικό μέρος της οθόνης
        JPanel panelDown;            // Πάνελ για το κάτω μέρος της οθόνης

        dialog.setTitle("Καλάθι");
        // Ελέγχει αν υπάρχουν προϊόντα στο καλάθι του πελάτη
        if (!clientOrder.getProductOrders().isEmpty()) {

            dialog.setSize(950, 700);                          // Ορίζει το μέγεθος του παραθύρου
            dialog.setLocationRelativeTo(null);                // Κεντράρει το παράθυρο στην οθόνη
            dialog.setResizable(true);                          // Επιτρέπει την αλλαγή μεγέθους του παραθύρου
            dialog.setLayout(new BorderLayout());              // Ορίζει την διάταξη των στοιχείων στο παράθυρο
            dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);  // Ορίζει τη συμπεριφορά κλεισίματος του παραθύρου

            // Δημιουργία των πάνελ του παραθύρου
            panelUp = new JPanel();                             // Πάνελ για το πάνω μέρος (κόστος παραγγελίας)
            panelCenter = new JPanel();                         // Κεντρικό πάνελ για τις ενέργειες και τα προϊόντα
            panelDown = new JPanel();                           // Κάτω πάνελ

            // Εμφάνιση του συνολικού κόστους στο καλάθι
            labelCost = new JLabel("Κόστος: " + clientOrder.getCost() + " €");
            panelUp.add(labelCost);  // Προσθήκη της ετικέτας κόστους στο πάνω πάνελ


            // Δημιουργία ενός πάνελ για τις επιλογές δράσης (Επεξεργασία ή Διαγραφή)
            JPanel panelActionsButtons = new JPanel();
            Border borderPanelActionsButtons = BorderFactory.createTitledBorder("Επιλογή δράσης");
            panelActionsButtons.setBorder(borderPanelActionsButtons);  // Ρυθμίζει το περίγραμμα του πάνελ

            // Δημιουργία των κουμπιών για τις δράσεις
            JRadioButton radioButtonOpenEditMenu = new JRadioButton("Επεξεργασία");
            JRadioButton radioButtonOpenDeleteMenu = new JRadioButton("Διαγραφή");

            final JButton[] buttonEditProductFromOrder = new JButton[1];
            final JButton[] buttonDeleteProductFromOrder = new JButton[1];

            // Δημιουργία ομάδας κουμπιών για την επιλογή μιας μόνο δράσης
            ButtonGroup buttonGroup = new ButtonGroup();
            buttonGroup.add(radioButtonOpenEditMenu);
            buttonGroup.add(radioButtonOpenDeleteMenu);

            // Προσθήκη των κουμπιών στο πάνελ δράσης
            panelActionsButtons.add(radioButtonOpenEditMenu);
            panelActionsButtons.add(radioButtonOpenDeleteMenu);

            // Ρυθμίσεις του κεντρικού πάνελ
            panelCenter.setLayout(new BorderLayout());
            panelCenter.add(panelActionsButtons, BorderLayout.PAGE_START);

            // Δημιουργία του πάνελ που θα εμφανίζει τα προϊόντα του καλαθιού
            panelShowProducts = new JPanel();
            Border borderCenter = BorderFactory.createTitledBorder("Προϊόντα καλαθιού");
            panelShowProducts.setBorder(borderCenter);  // Ρυθμίζει το περίγραμμα του πάνελ
            panelShowProducts.setLayout(new BoxLayout(panelShowProducts, BoxLayout.Y_AXIS));  // Κατακόρυφη διάταξη των προϊόντων

            // Δημιουργία λίστας για τα προϊόντα
            panelProducts = new ArrayList<>();

            // Προσθήκη των προϊόντων του καλαθιού στο πάνελ
            for (int i = 0; i<clientOrder.getProductOrders().size(); i++)
            {
                ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                JPanel panelProduct;
                panelProduct=show(productOrder.getQuantity(),productOrder.getProduct());
                panelProduct.setSize(280, 20);  // Ρύθμιση μεγέθους του πάνελ προϊόντος
                panelShowProducts.add(panelProduct);  // Προσθήκη του προϊόντος στο πάνελ προϊόντων
                panelProducts.add(panelProduct);  // Προσθήκη του πάνελ προϊόντος στη λίστα
            }

            /**
             * Όταν ο χρήστης επιλέγει τη διαγραφή, το καλάθι ενημερώνεται με την αφαίρεση του επιλεγμένου προϊόντος
             * και τον επαναϋπολογισμό του κόστους.
             *
             * Αν το καλάθι μείνει άδειο μετά τη διαγραφή, το μενού καλαθιού κλείνει και εμφανίζεται ένα μήνυμα κενό.
             * Αν υπάρχουν ακόμα προϊόντα στο καλάθι, το κόστος ανανεώνεται και το προϊόν διαγράφεται από την οθόνη.
             */
            radioButtonOpenDeleteMenu.addActionListener(new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e)
                {
                    // Καθαρίζει το πάνελ που εμφανίζει τα προϊόντα του καλαθιού
                    panelShowProducts.removeAll();
                    panelShowProducts.updateUI();

                    // Απενεργοποιεί το κουμπί διαγραφής και ενεργοποιεί το κουμπί επεξεργασίας
                    radioButtonOpenDeleteMenu.setEnabled(false);
                    radioButtonOpenEditMenu.setEnabled(true);

                    // Επανασχεδιάζει το πάνελ για κάθε προϊόν στο καλάθι
                    for (int i = 0; i<clientOrder.getProductOrders().size(); i++)
                    {
                        ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                        // Δημιουργεί ένα πάνελ για το προϊόν και προσθέτει το κουμπί "Διαγραφή από το καλάθι"
                        JPanel panelProduct;
                        panelProduct=show(productOrder.getQuantity(),productOrder.getProduct());
                        panelProduct.setSize(280,20);

                         // Δημιουργία κουμπιού για τη διαγραφή του προϊόντος από το καλάθι
                        buttonDeleteProductFromOrder[0]=new JButton("Διαγραφή από το καλάθι");

                        // Για το κουμπί διαγραφής
                        buttonDeleteProductFromOrder[0].addActionListener(new ActionListener()
                        {
                            @Override
                            public void actionPerformed(ActionEvent e)
                            {
                                // Αφαιρεί το προϊόν από το καλάθι
                                clientOrder.getProductOrders().remove(productOrder);

                                // Ενημερώνει το κόστος του καλαθιού
                                clientOrder.addCost((-1)*productOrder.getProduct().getPrice()* productOrder.getQuantity());

                                // Ελέγχει αν το καλάθι είναι άδειο
                                if(clientOrder.getCost()==0)
                                {
                                    // Αν το καλάθι είναι άδειο, αφαιρεί όλα τα στοιχεία και κλείνει το παράθυρο
                                    dialog.remove(panelUp);
                                    dialog.remove(panelCenter);
                                    dialog.remove(panelDown);
                                    setBasketMenuEmpty(); // Ορίζει ότι το καλάθι είναι άδειο
                                }
                                else
                                {
                                    // Ενημερώνει το πάνελ με τα προϊόντα και ανανεώνει το κόστος
                                    panelShowProducts.remove(panelProduct);
                                    labelCost.setText("Κόστος: " + clientOrder.getCost()+" €");

                                    // Επανασχεδιάζει το παράθυρο για να εμφανίσει τις αλλαγές
                                    dialog.revalidate();
                                    dialog.repaint();
                                }

                            }
                        });

                        // Προσθέτει το κουμπί διαγραφής στο πάνελ του προϊόντος και το προσθέτει στο πάνελ των προϊόντων
                        panelProduct.add(buttonDeleteProductFromOrder[0]);
                        panelShowProducts.add(panelProduct);
                    }

                    // Επανασχεδιάζει το παράθυρο για να εμφανίσει όλα τα προϊόντα και το κόστος
                    dialog.revalidate();
                    dialog.repaint();
                }
            });

             /**
             * Όταν ο χρήστης επιλέγει την επεξεργασία, το καλάθι ενημερώνεται με τις νέες ποσότητες των προϊόντων
             * και ανανεώνεται το περιεχόμενο του καλαθιού.
             *
             * Εάν ο χρήστης επεξεργαστεί την ποσότητα ενός προϊόντος, το καλάθι ανανεώνεται με την νέα ποσότητα
             * και το κόστος του καλαθιού υπολογίζεται εκ νέου.
             */
            radioButtonOpenEditMenu.addActionListener(new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e)
                {
                    // Καθαρίζει το πάνελ που εμφανίζει τα προϊόντα του καλαθιού
                    panelShowProducts.removeAll();
                    panelShowProducts.updateUI();

                    // Απενεργοποιεί το κουμπί επεξεργασίας και ενεργοποιεί το κουμπί διαγραφής
                    radioButtonOpenDeleteMenu.setEnabled(true);
                    radioButtonOpenEditMenu.setEnabled(false);

                    // Επανασχεδιάζει το πάνελ για κάθε προϊόν στο καλάθι
                    for (int i = 0; i<clientOrder.getProductOrders().size(); i++)
                    {
                        ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                        // Δημιουργεί ένα πάνελ για το προϊόν και προσθέτει το κουμπί "Επεξεργασία προϊόντος"
                        final JPanel[] panelProduct = new JPanel[1];
                        panelProduct[0] =show(productOrder.getQuantity(),productOrder.getProduct());
                        panelProduct[0].setSize(280,20);

                        // Δημιουργία κουμπιού για την επεξεργασία του προϊόντος στο καλάθι
                        buttonEditProductFromOrder[0]=new JButton("Επεξεργασία προϊόντος καλαθιού");


                        // Για το κουμπί επεξεργασίας
                        buttonEditProductFromOrder[0].addActionListener(new ActionListener()
                        {
                            @Override
                            public void actionPerformed(ActionEvent e)
                            {
                                // Δημιουργεί το παράθυρο για την επιλογή νέας ποσότητας
                                SelectQuantity selectQuantity =new SelectQuantity(productOrder.getProduct().getSubcategory());

                                if(!selectQuantity.isWindowClosedAbruptly())
                                {
                                    //Ενημερώνει την ποσότητα του προϊόντος με την επιλεγμένη ποσότητα
                                    productOrder.getProduct().setQuantity(Double.parseDouble(selectQuantity.getQuantity()));

                                    productOrder.setQuantity(Double.parseDouble(selectQuantity.getQuantity()));

                                    dialog.dispose();
                                    new BasketMenu(client);
                                }
                                else
                                {
                                    JOptionPane.showMessageDialog(null,"Δεν ολοκληρώθηκε η επεξεργασία");
                                }

                            }
                        });

                        // Προσθέτει το κουμπί επεξεργασίας στο πάνελ του προϊόντος και το προσθέτει στο πάνελ των προϊόντων
                        panelProduct[0].add(buttonEditProductFromOrder[0]);
                        panelShowProducts.add(panelProduct[0]);
                    }

                    // Επανασχεδιάζει το παράθυρο για να εμφανίσει τις αλλαγές
                    dialog.pack();
                    dialog.revalidate();
                    dialog.repaint();
                }
            });



            // Δημιουργεί κουμπί για την ολοκλήρωση της παραγγελίας
            JButton buttonCompleteOrder=new JButton("Ολοκλήρωση Παραγγελίας");
            panelDown.add(buttonCompleteOrder);

            // Όταν ολοκληρώνεται η παραγγελία
            buttonCompleteOrder.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Ορίζει την ημερομηνία της παραγγελίας
                    clientOrder.setDate(String.valueOf(new Date()));
                    // Ολοκληρώνει την παραγγελία και αποθηκεύει το ιστορικό της
                    client.completeClientOrder();

                    // Αφαιρεί τα πάνελ από το παράθυρο και εμφανίζει μήνυμα ολοκλήρωσης
                    dialog.remove(panelUp);
                    dialog.remove(panelCenter);
                    dialog.remove(panelDown);

                    JOptionPane.showMessageDialog(dialog, "Η παραγγελία σου ολοκληρώθηκε","Μήνυμα", JOptionPane.INFORMATION_MESSAGE);

                    // Ενημερώνει το παράθυρο ώστε να εμφανίζει ότι το καλάθι είναι άδειο
                    setBasketMenuEmpty();
                }
            });

             // Προσθέτει τα πάνελ στο παράθυρο
            dialog.add(panelUp, BorderLayout.PAGE_START);

            // Δημιουργεί ένα scroll pane για τα προϊόντα στο καλάθι
            JScrollPane scrollPane = new JScrollPane();
            scrollPane.setViewportView(panelShowProducts);

            panelCenter.add(scrollPane, BorderLayout.CENTER);
            dialog.add(panelCenter, BorderLayout.CENTER);

            dialog.add(panelDown, BorderLayout.PAGE_END);

            // Πακετάρει τα περιεχόμενα και εμφανίζει το παράθυρο
            dialog.pack();

        }
        else {
            // Εάν το καλάθι είναι άδειο, εμφανίζει το κατάλληλο μήνυμα
            setBasketMenuEmpty();
        }

        dialog.setModal(true);
        dialog.setVisible(true);
    }

    /**
     * Ρυθμίζει το παράθυρο καλαθιού ώστε να εμφανίζει μήνυμα όταν το καλάθι είναι άδειο.
     * Ενημερώνει τη διάταξη και το περιεχόμενο του παραθύρου για να υποδεικνύει ότι δεν υπάρχουν προϊόντα.
     */
    private void setBasketMenuEmpty()
    {
        // Ορίζει τις διαστάσεις και τις ιδιότητες του παραθύρου
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Δημιουργεί ένα πάνελ για το περιεχόμενο του παραθύρου
        JPanel panel = new JPanel();

        // Δημιουργεί μια ετικέτα με μήνυμα "Το καλάθι είναι άδειο."
        JLabel label = new JLabel("Το καλάθι είναι άδειο.");

        // Ορίζει την εμφάνιση της ετικέτας
        label.setForeground(Color.red);
        Border borderPanel = BorderFactory.createDashedBorder(Color.GRAY);
        label.setBorder(borderPanel);

        // Προσθέτει την ετικέτα στο πάνελ
        panel.add(label);

        // Προσθέτει το πάνελ στο παράθυρο
        dialog.add(panel);
    }

/**
 * Προσθέτει ένα προϊόν στο καλάθι του πελάτη αφού πραγματοποιηθεί η αναζήτηση και επιλογή του προϊόντος.
 *
 * Αυτή η μέθοδος δημιουργεί μια διαδικασία αναζήτησης προϊόντος με βάση τον τίτλο ή την κατηγορία,
     * επιτρέπει την επιλογή τεμαχίων για το προϊόν,
     * ελέγχει αν υπάρχει επαρκές απόθεμα και, εάν ναι, προσθέτει το προϊόν στο καλάθι και
     * ενημερώνει το αρχείο αποθήκης προϊόντων.
 *
 * @param client ο πελάτης
 * @param product το προϊόν
 * @param products       λίστα με τα προϊόντα που είναι διαθέσιμα
 * @throws IOException αν παρουσιαστεί σφάλμα κατά την εγγραφή στο αρχείο αποθήκης
 */
    public static void addProductInBasket(Client client,Product product,ArrayList<Product> products) throws IOException
    {
        if(product==null)
        {
            return;
        }
        SelectQuantity selectQuantity =new SelectQuantity(product.getSubcategory());
        if(selectQuantity.isWindowClosedAbruptly())
        {
            return;
        }
        double pieces;
        pieces= Double.parseDouble(selectQuantity.getQuantity());

        if(pieces<=product.getQuantity())
        {
            client.addProductInBasket(product,pieces);
            InitializationsAndUpdates.updateFileProducts(products);
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Δεν υπάρχει αρκετό απόθεμα σε "+ product.kgOrPieces()+".","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
    }

/**
 * Δημιουργεί και επιστρέφει ένα γραφικό περιβάλλον χρήστη (JPanel) για την εμφάνιση
 * των στοιχείων της παραγγελίας.
 *
 * Αυτή η μέθοδος εμφανίζει το όνομα του προϊόντος που παραγγέλνει ο πελάτης,
     * την ποσότητα του προϊόντος που παραγγέλνει και
     * το συνολικό κόστος της παραγγελίας.
 *
 * @param quantityOrdered η ποσότητα της παραγγελίας
 * @param product το προϊόν
 * @return ένα JPanel που περιέχει τα στοιχεία της παραγγελίας.
 */

    public static JPanel show(double quantityOrdered, Product product)
    {
        JPanel panelProduct=new JPanel();

        Border border= BorderFactory.createBevelBorder(BevelBorder.RAISED);
        panelProduct.setBorder(border);

        panelProduct.setSize(500,500);

        panelProduct.setLayout(new BoxLayout(panelProduct,BoxLayout.Y_AXIS));

        panelProduct.add(new JLabel("Όνομα: "+product.getTitle()),BorderLayout.PAGE_START);

        int quantityOrderedInt =(int) quantityOrdered;

        if(quantityOrdered == quantityOrderedInt)
        {
            panelProduct.add(new JLabel("Ποσότητα: "+ quantityOrderedInt +" "+ product.kgOrPieces()));
        }
        else
        {
            panelProduct.add(new JLabel("Ποσότητα: "+ quantityOrdered +" "+ product.kgOrPieces()));
        }

        double totalPrice=product.getPrice()*quantityOrdered;
        totalPrice=((int)(totalPrice*100)/100.0);
        panelProduct.add(new JLabel("Συνολικό Κόστος: "+totalPrice+"€"),BorderLayout.PAGE_END);

        panelProduct.setVisible(true);
        return panelProduct;
    }


}
