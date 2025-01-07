package gui;

import api.*;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Κλάση που χρησιμοποιείται για την δημιουργία των παραθύρων που χρειάζονται για τις δράσεις του διαχειριστή σε
 * συνεργασία με την κλάση ManagerGUI.
 * <br>
 * Η ManagerMenuDialogs δημιουργεί το απαραίτητο dialog για την δράση που θέλει να εκτελέσει ο διαχειριστής.
 *
 *  @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 *
 */
public class ManagerMenuDialogs {
    private JDialog dialog;
    private ArrayList<String> returnArray;
    private boolean windowClosedAbruptly;  //Μία boolean μεταβλητή που παίρνει την τιμή true αν και μόνο αν το παράθυρο κλείσει απότομα


    /**
     * Κατασκευαστής που χρησιμοποιείται για την δημιουργία του dialog για την υποβολή νέου προϊόντος.
     */
    public ManagerMenuDialogs() throws IOException
    {
        makeDialogSubmit();
    }

    /**
     * Κατασκευαστής που χρησιμοποιείται για την δημιουργία του dialog για την επεξεργασία ενός προϊόντος.
     *
     * @param changes       Ένας boolean πίνακας που περιέχει true για τα στοιχεία για τα οποία θέλουμε να επεξεργαστούμε στο προϊόν <br><br>
     *                      Η αντιστοίχηση των θέσεων του changes με τα στοιχεία του προϊόντος είναι:<br>
     *                      0 : τίτλος<br>
     *                      1 : περιγραφή<br>
     *                      2 : τιμή<br>
     *                      3 : κατηγορία<br>
     *                      4 : υποκατηγορία<br>
     *                      5 : ποσότητα<br>
     * @param productToEdit Το προϊόν το οποίο δέχεται επεξεργασία
     */
    public ManagerMenuDialogs(boolean[] changes,Product productToEdit) throws IOException
    {
        makeDialogEdit(changes,productToEdit);
    }


    /**
     * Κατασκευαστής που χρησιμοποιείται για την δημιουργία του dialog για την εμφάνιση των σταιστικών στοιχείων του καταστήματος.
     *
     * @param selectDepleted boolean μεταβλητή που είναι true αν επιλεχθεί να εμφανιστούν τα προϊόντα που έχουν εξαντληθεί
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων products.txt και client_details.txt
     */
    public ManagerMenuDialogs(boolean selectDepleted) throws IOException {
        makeDialogShowStatistics(selectDepleted);
    }


    /**
     * Μέθοδος που χρησιμοποιείται για την δημιουργία του dialog για την υποβολή νέου προϊόντος.
     */
    private void makeDialogSubmit() throws IOException {
        dialog=new JDialog();
        dialog.setSize(700, 510);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        dialog.setLayout(new BorderLayout());
        dialog.setTitle("Προσθήκη νέου προϊόντος");

        JPanel panelTextFields =new JPanel();

        returnArray=new ArrayList<>();

        JLabel labelTitle=new JLabel("Δώσε τον τίτλο: ");
        panelTextFields.add(labelTitle);
        TextField textFieldTitle=new TextField(10);
        panelTextFields.add(textFieldTitle);

        JLabel labelDescription=new JLabel("Δώσε την περιγραφή: ");
        panelTextFields.add(labelDescription);
        TextField textFieldDescription=new TextField(10);
        panelTextFields.add(textFieldDescription);

        JLabel labelPrice=new JLabel("Δώσε την τιμή: ");
        panelTextFields.add(labelPrice);
        TextField textFieldPrice=new TextField(10);
        panelTextFields.add(textFieldPrice);

        final SelectCategory selectCategory;

        JPanel panelCategory;
        selectCategory=new SelectCategory(true,true);
        panelCategory=selectCategory.getPanelReturned();

        JPanel panelButton=new JPanel();
        JButton button=new JButton("Υποβολή");


        //Αν πατηθεί το κουμπεί της υποβολής
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    String priceString=textFieldPrice.getText();
                    priceString=priceString.replace(",",".");

                    if(priceString.equals("") || textFieldTitle.getText().equals("") || textFieldDescription.getText().equals(""))
                    {
                        JOptionPane.showMessageDialog(dialog,"Δεν συμπλήρωσες όλα τα πεδία","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
                    }
                    else if(Double.parseDouble(priceString)*100!=(int)(Double.parseDouble(priceString)*100))
                    {
                        JOptionPane.showMessageDialog(dialog,"Η τιμή πρέπει να έχει μέχρι 2 δεκαδικά ψηφία","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
                    }
                    else if(Double.parseDouble(priceString)<0)
                    {
                        JOptionPane.showMessageDialog(dialog,"Η τιμή πρέπει να είναι θετική","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
                    }
                    else
                    {
                        //Αν δεν έχει πάει τίποτα λάθος με τις τιμές που δίνει ο χρήστης τότε στην returnArray τοποθετούνται τα στοιχεία
                        //του νέου προϊόντος και κλείνεται το dialog της υποβολής
                        dialog.dispose();
                        returnArray.add(textFieldTitle.getText());
                        returnArray.add(textFieldDescription.getText());
                        returnArray.add(priceString);
                        returnArray.add(selectCategory.getCategory());
                        returnArray.add(selectCategory.getSelectSubcategoryReturn().getSubcategory());
                        returnArray.add(selectCategory.getSelectSubcategoryReturn().getQuantity());

                    }

                }
                catch (NumberFormatException|NullPointerException nullPointerException)
                {
                    dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    windowClosedAbruptly=true;
                    JOptionPane.showMessageDialog(dialog,"Δεν έδωσες ορθές τιμές στα πεδία","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
                    dialog.dispose();
                }
            }
        });



        panelButton.add(button);


        dialog.add(panelTextFields,BorderLayout.PAGE_START);
        dialog.add(panelCategory,BorderLayout.CENTER);
        dialog.add(panelButton,BorderLayout.PAGE_END);

        windowClosedAbruptly=false;

        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int answer;
                answer=JOptionPane.showConfirmDialog(null,"Θέλεις να επιστρέψεις στο μενού επιλογής δράσης; (Αν όχι τότε θα παραμείνεις στο μενού συμπλήρωσης στοιχείων νέου προϊόντος)","Κλείσιμο submit?",JOptionPane.YES_NO_OPTION);
                if(answer==JOptionPane.YES_OPTION)
                {
                    //Αν κλειστεί απότομα το μενού της υποβολής τότε δίνουμε στο windowClosedAbruptly την τιμή true
                    dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    windowClosedAbruptly=true;
                }
            }
        });

        dialog.setModal(true);
        dialog.setVisible(true);
    }

    /**
     * Μέθοδος που χρησιμοποιείται για την δημιουργία του dialog για την επεξεργασία ενός προϊόντος.
     *
     * @param changes Ένας boolean πίνακας που περιέχει true για τα στοιχεία για τα οποία θέλουμε να επεξεργαστούμε στο προϊόν <br><br>
     *                Η αντιστοίχηση των θέσεων του changes με τα στοιχεία του προϊόντος είναι:<br>
     *                0 : τίτλος<br>
     *                1 : περιγραφή<br>
     *                2 : τιμή<br>
     *                3 : κατηγορία<br>
     *                4 : υποκατηγορία<br>
     *                5 : ποσότητα<br>
     * @param productToEdit Το προϊόν το οποίο δέχεται επεξεργασία
     */
    private void makeDialogEdit(boolean[] changes,Product productToEdit) throws IOException
    {
        ArrayList<String []> cat0_subcat=InitializationsAndUpdates.initialization_cat0_subcat();
        windowClosedAbruptly=false;
        returnArray=new ArrayList<>();

        //Αν αλλάζει μόνο η ποσότητα εμφανίζεται μόνο το παράθυρο αλλαγης της ποσότητας
        if(changes[5] && !changes[0] && !changes[1] && !changes[2] && !changes[3] && !changes[4])
        {
            SelectQuantity selectQuantity =new SelectQuantity(productToEdit.getSubcategory());
            if(selectQuantity.isWindowClosedAbruptly())
            {
                windowClosedAbruptly=true;
                JOptionPane.showMessageDialog(null,"Η επεξεργασία διακόπηκε.","Σφάλμα",JOptionPane.ERROR_MESSAGE);
            }
            else
            {
                returnArray.add(selectQuantity.getQuantity());
            }
        }
        //Αλλιώς, αν αλλάζει μόνο η υποκατηγορία ή αν αλλάζει μόνο η υποκατηγορία και η ποσότητα τότε εμφανίζονται μόνο αυτά τα δύο παράθυρα
        else if(changes[4] && !changes[0] && !changes[1] && !changes[2] && !changes[3])
        {
            SelectSubcategory selectSubcategory=new SelectSubcategory(cat0_subcat.get(Manager.findCat0_subcatPosition(cat0_subcat,productToEdit.getCategory())),changes[5]);
            if(selectSubcategory.isWindowClosedAbruptly())
            {
                windowClosedAbruptly=true;
                JOptionPane.showMessageDialog(null,"Η επεξεργασία διακόπηκε.","Σφάλμα",JOptionPane.ERROR_MESSAGE);
            }
            else
            {
                returnArray.add(selectSubcategory.getSubcategory());
                if (changes[5]) {
                    returnArray.add(selectSubcategory.getQuantity());
                }
            }
        }
        //Αλλιώς στο dialog τοποθετούμε όλα απαραίτητα textFields και radioButtons για να εισαχθούν τα νέα στοιχεία
        //Αν αλλάξει η ποσότητα ή η υποκατηγορία εμφανίζονται ξεχωριστά παράθυρα για την αλλαγή τους
        else
        {
            final String[] pieces = {String.valueOf(productToEdit.getQuantity())};

            dialog=new JDialog();
            dialog.setResizable(true);
            dialog.setLayout(new BorderLayout());


            JPanel panelTextFields =new JPanel();

            JPanel panelCategory=new JPanel();

            JPanel panelButton=new JPanel();

            ArrayList<TextField> textFields=new ArrayList<>();



            TextField textFieldTitle;
            if(changes[0])
            {
                JLabel label=new JLabel("Δώσε τον νέο τίτλο : ");
                panelTextFields.add(label);
                textFieldTitle=new TextField(10);
                panelTextFields.add(textFieldTitle);
                textFields.add(textFieldTitle);
            }

            TextField textFieldDescription;
            if(changes[1])
            {
                JLabel label=new JLabel("Δώσε την νέα περιγραφή : ");
                panelTextFields.add(label);
                textFieldDescription=new TextField(10);
                panelTextFields.add(textFieldDescription);
                textFields.add(textFieldDescription);
            }

            TextField textFieldPrice = null;
            if(changes[2])
            {
                JLabel label=new JLabel("Δώσε την νέα τιμή : ");
                panelTextFields.add(label);
                textFieldPrice=new TextField(10);
                panelTextFields.add(textFieldPrice);
                textFields.add(textFieldPrice);
            }


            final SelectCategory[] selectCategory = {null};
            final SelectSubcategory[] selectSubcategory = {null};
            SelectQuantity selectQuantity = null;

            //Αν αλλάζει η κατηγορία
            if(changes[3])
            {
                selectCategory[0] =new SelectCategory(changes[5],true);
                panelCategory=selectCategory[0].getPanelReturned();
                panelCategory.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,5,true)));
            }
            else if(changes[4])
            {
                selectSubcategory[0] =new SelectSubcategory(cat0_subcat.get(Manager.findCat0_subcatPosition(cat0_subcat, productToEdit.getCategory())),changes[5]);
                if(changes[5])
                {
                    pieces[0]=selectSubcategory[0].getQuantity();
                }
            }
            else if(changes[5])
            {
                selectQuantity =new SelectQuantity(productToEdit.getSubcategory());
                pieces[0]= selectQuantity.getQuantity();
            }



            JButton button=new JButton("Enter");
            final SelectCategory[] finalSelectCategory = {selectCategory[0]};
            final SelectSubcategory[] finalSelectSubcategory = {selectSubcategory[0]};
            final String[] finalPieces = {pieces[0]};
            panelButton.add(button);
            final SelectQuantity[] finalSelectPieces = {selectQuantity};
            TextField finalTextFieldPrice = textFieldPrice;
            button.addActionListener(new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e)
                {

                    //Αν κάποιο από τα πεδία έμεινε κενό τότε το emptyTextField γίνεται true
                    boolean emptyTextField;
                    emptyTextField=false;
                    for(TextField textField:textFields)
                    {
                        if(textField.getText().equals(""))
                        {
                            emptyTextField=true;
                        }
                    }

                    //Αν κάποιο από τα παράθυρα έκλεισε απότομα τότε το somethingWrong γίνεται true
                    boolean somethingGoesWrong;
                    somethingGoesWrong=false;
                    if(changes[3])
                    {
                        if(finalSelectCategory[0].isWindowClosedAbruptly())
                        {
                            somethingGoesWrong=true;
                        }
                        else if(finalSelectCategory[0].getSubcategory()==null)
                        {
                            somethingGoesWrong=true;
                        }
                    }
                    else if(changes[4])
                    {
                        if(finalSelectSubcategory[0].isWindowClosedAbruptly())
                        {
                            somethingGoesWrong=true;
                        }
                    }
                    else if(changes[5])
                    {
                        if(finalSelectPieces[0].isWindowClosedAbruptly())
                        {
                            somethingGoesWrong=true;
                        }
                    }

                    //Αν η τιμή αλλάζει και κάτι πάει λάθος με την νέα τιμή τότε το somethingGoesWrongWithThePrice γίνεται true
                    boolean somethingGoesWrongWithThePrice=false;
                    if(changes[2])
                    {
                        try
                        {
                            if (Double.parseDouble(finalTextFieldPrice.getText()) * 100 != (int) (Double.parseDouble(finalTextFieldPrice.getText()) * 100)) {
                                somethingGoesWrongWithThePrice=true;
                                JOptionPane.showMessageDialog(null, "Η τιμή πρέπει να έχει μέχρι 2 δεκαδικά ψηφία", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException numberFormatException) {
                            somethingGoesWrongWithThePrice=true;
                            JOptionPane.showMessageDialog(null, "Δεν έδωσες αριθμό στην τιμή", "Σφάλμα τιμής εισόδου", JOptionPane.ERROR_MESSAGE);
                        }
                    }


                    if(somethingGoesWrong)
                    {
                        JOptionPane.showMessageDialog(null,"Δεν συμπλήρωσες όλα τα πεδία","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
                        windowClosedAbruptly=true;
                        dialog.dispose();
                    }
                    else if(emptyTextField)
                    {
                        JOptionPane.showMessageDialog(null,"Δεν συμπλήρωσες όλα τα πεδία");
                    }
                    else if(!somethingGoesWrongWithThePrice)
                    {
                        //Αν δεν πάει τίποτα λάθος με τις τιμές που δίνει ο χρήστης τότε επιστρέφονται αυτές οι τιμές (δηλαδή εισάγονται στο
                        //returnArray) και κλείνει το dialog

                        dialog.dispose();


                        for(int i=0;i<textFields.size();i++)
                        {
                            returnArray.add(textFields.get(i).getText());
                        }

                        if(changes[3])
                        {
                            returnArray.add(finalSelectCategory[0].getCategory());
                            returnArray.add(finalSelectCategory[0].getSelectSubcategoryReturn().getSubcategory());
                        }
                        else if(changes[4])
                        {
                            returnArray.add(finalSelectSubcategory[0].getSubcategory());
                        }

                        if(changes[5])
                        {
                            if(changes[3])
                            {
                                finalPieces[0]=selectCategory[0].getSelectSubcategoryReturn().getQuantity();
                            }
                            returnArray.add(finalPieces[0]);
                        }

                    }

                }
            });

            windowClosedAbruptly=false;
            dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
            dialog.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    int answer;
                    answer=JOptionPane.showConfirmDialog(null,"Είσαι σίγουρος ότι θέλεις να κλείσεις το παράθυρο?","Ερώτηση",JOptionPane.YES_NO_OPTION);
                    if(answer==JOptionPane.YES_OPTION)
                    {
                        windowClosedAbruptly=true;
                        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                        dialog.dispose();
                    }
                }
            });




            dialog.add(panelTextFields,BorderLayout.PAGE_START);
            dialog.add(panelCategory,BorderLayout.CENTER);
            dialog.add(panelButton,BorderLayout.PAGE_END);

            dialog.setTitle("Μενού επεξεργασίας");
            dialog.pack();
            dialog.setLocationRelativeTo(null);
            dialog.setModal(true);
            dialog.setVisible(true);
        }


    }


    /**
     * Κατασκευαστής που χρησιμοποιείται για την δημιουργία του dialog για την εμφάνιση των σταιστικών στοιχείων του καταστήματος.
     *
     * @param selectDepleted boolean μεταβλητή που είναι true αν επιλεχθεί να εμφανιστούν τα προϊόντα που έχουν εξαντληθεί
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό των αρχείων products.txt και client_details.txt
     */
    public void makeDialogShowStatistics(boolean selectDepleted) throws IOException
    {
        JDialog dialog=new JDialog();
        dialog.setSize(950, 700);
        dialog.setResizable(true);
        dialog.setLayout(new BorderLayout());
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);



        ArrayList<Product> productsShown;

        JLabel label;
        JLabel labelNoProducts=new JLabel();

        if(selectDepleted)
        {
            label=new JLabel("Τα προϊόντα που έχουν εξαντληθεί είναι:");
            productsShown=Manager.findDepletedProducts();
            labelNoProducts.setText("Κανένα προϊόν δεν έχει εξαντληθεί");
        }
        else
        {
            label=new JLabel("Τα προϊόντα που έχουν εμφανιστεί στις περισσότερες παραγγελίες είναι:");
            productsShown=Manager.findMostShownProducts();
            labelNoProducts.setText("Δεν έχει γίνει καμία παραγγελία ακόμα");
        }


        if(productsShown.isEmpty())
        {
            JPanel panel=new JPanel();
            labelNoProducts.setBorder(BorderFactory.createEtchedBorder());
            panel.add(labelNoProducts);
            dialog.add(panel);
            dialog.pack();
        }
        else
        {
            JScrollPane scrollPane=new JScrollPane();

            JPanel panel1=new JPanel();
            JPanel panel2=new JPanel();


            dialog.getContentPane().add(scrollPane, BorderLayout.CENTER);

            JPanel panelShowProducts=new JPanel();
            panelShowProducts.setLayout(new GridLayout(0,2,20,20));

            panel1.add(label);
            for (Product product : productsShown) {
                JPanel panelProduct;
                panelProduct=show(product);
                panelShowProducts.add(panelProduct);
                panel2.setSize(300, 300);
                panel2.removeAll();
                panel2.add(panelShowProducts);

                panelShowProducts.revalidate();
                panelShowProducts.repaint();

                panel2.revalidate();
                panel2.repaint();
            }

            dialog.add(panel1,BorderLayout.PAGE_START);
            scrollPane.setViewportView(panel2);
        }

        dialog.setLocationRelativeTo(null);
        dialog.setModal(true);
        dialog.setVisible(true);

    }

    /**
     * Μέθοδος που δημιουργεί ένα panel με τα στοιχεία του προϊόντος που δέχεται ως παράμετρο
     *
     * @param product Το προϊόν του οποίου τα στοιχεία τοποθετούνται στο πάνελ
     * @return Το πάνελ που δημιουργείται
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    public static JPanel show(Product product) throws IOException
    {
        JPanel panelProduct=new JPanel();

        Border border= BorderFactory.createBevelBorder(BevelBorder.RAISED);
        panelProduct.setBorder(border);

        panelProduct.setSize(500,500);
        panelProduct.setLayout(new GridLayout(6,1));


        panelProduct.add(new JLabel("Τίτλος: "+product.getTitle()));
        panelProduct.add(new JLabel("Περιγραφή: "+product.getDescription()));
        panelProduct.add(new JLabel("Κατηγορία: "+ product.getCategory()));
        panelProduct.add(new JLabel("Υποκατηγορία: "+product.getSubcategory()));
        panelProduct.add(new JLabel("Τιμή: "+product.getPrice()+"€"));



        int quantityInt =(int) product.getQuantity();

        if(product.getQuantity()==quantityInt)
        {
            panelProduct.add(new JLabel("Ποσότητα: "+quantityInt+" "+product.kgOrPieces()));
        }
        else
        {
            panelProduct.add(new JLabel("Ποσότητα: "+product.getQuantity()+" "+product.kgOrPieces()));
        }



        panelProduct.setVisible(true);
        return panelProduct;
    }

    /**
     * Μία getter για την returnArray
     * @return Η ArrayList returnArray
     */
    public ArrayList<String> getReturnArray() {
        return returnArray;
    }

    /**
     * Μία getter για την windowClosedAbruptly, η οποία παίρνει την τιμή true αν και μόνο αν το παράθυρο κλείσει απότομα
     * @return Η boolean μεταβλητή windowClosedAbruptly
     */
    public boolean isWindowClosedAbruptly() {
        return windowClosedAbruptly;
    }
}
