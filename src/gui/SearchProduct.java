package gui;

import api.InitializationsAndUpdates;
import api.Manager;
import api.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Κλάση που χρησιμοποιείται για την δημιουργία του dialog για την αναζήτηση προϊόντος.
 *
 * @author Αργυρώ Μπανιώτη ΑΕΜ:4687
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 *
 */
public class SearchProduct
{
    JDialog dialog; //dialog για την αναζήτηση προϊόντος
    private Product product; //Το προϊόν που επιλέγεται από την αναζήτηση


    /**
     * Κατασκευαστής που φτιάχνει το παράθυρο της αναζήτησης.
     *
     * @param products Το ArrayList που περιέχει τα προϊόντα του καταστήματος
     * @param searchByTitle Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση τον τίτλο, αλλιώς παίρνει την τιμή false
     * @param searchByCategory Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση την κατηγορία, αλλιώς παίρνει την
     *                         τιμή false
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    public SearchProduct(ArrayList<Product> products, boolean searchByTitle, boolean searchByCategory) throws IOException
    {
        ArrayList<String []> cat0_subcat=InitializationsAndUpdates.initialization_cat0_subcat();
        dialog=new JDialog();
        dialog.setSize(950, 700);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setLayout(new BorderLayout());
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JScrollPane scrollPane=new JScrollPane();

        JPanel panel1=new JPanel();

        JLabel label;
        JTextField textField=new JTextField();

        final JPanel[] panel2 = {new JPanel()};

        SelectCategory selectCategory=null;
        final SelectSubcategory[] selectSubcategory = {null};
        boolean searchBySubcategory =false;

        if(searchByTitle)
        {
            label=new JLabel("Δώσε τον τίτλο του προϊόντος: ");
            textField=new JTextField(10);
            panel1.add(label);
            panel1.add(textField);

        }


        if(searchByCategory)
        {
            int answer;
            answer=JOptionPane.showConfirmDialog(null,"Θες να γίνει αναζήτηση και με βάση την υποκατηγορία?","Ερώτηση",JOptionPane.YES_NO_OPTION);
            if(answer==JOptionPane.YES_OPTION)
            {
                searchBySubcategory =true;
            }
            else
            {
                searchBySubcategory =false;
            }
            selectCategory=new SelectCategory(false,false);
            panel1.add(selectCategory.getPanelReturned());
            SelectCategory finalSelectCategory2 = selectCategory;


            for(JRadioButton radioButton:finalSelectCategory2.getRadioButtons())
            {

                boolean finalSearchBySubcategory = searchBySubcategory;
                JTextField finalTextField = textField;
                radioButton.addActionListener(new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e)  {
                        if(radioButton.isSelected())
                        {
                            if(finalSearchBySubcategory)
                            {
                                selectSubcategory[0] =new SelectSubcategory(cat0_subcat.get(Manager.findCat0_subcatPosition(cat0_subcat,radioButton.getText())),false);
                            }
                            try
                            {
                                handleEvent(products,finalTextField.getText(),searchByTitle, finalSearchBySubcategory,radioButton.getText(),selectSubcategory[0],panel2[0]);
                            }
                            catch (IOException ex)
                            {
                                throw new RuntimeException(ex);
                            }


                        }
                    }
                });
            }


        }
        if(!searchByTitle && !searchByCategory)
        {
            dialog.setModal(false);

            JPanel panelShowProducts=new JPanel();
            panelShowProducts.setLayout(new GridLayout(0,2,20,20));

            JPanel panelProduct;

            for(Product pr:products)
            {
                panelProduct=ManagerMenuDialogs.show(pr);
                panelProduct.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        product=pr;
                        dialog.dispose();
                    }
                });

                panelShowProducts.add(panelProduct);

            }
            panel2[0].setSize(300,300);
            panel2[0].removeAll();
            panel2[0].add(panelShowProducts);

            panelShowProducts.revalidate();
            panelShowProducts.repaint();

            panel2[0].revalidate();
            panel2[0].repaint();
        }


        dialog.add(panel1,BorderLayout.PAGE_START);
        scrollPane.setViewportView(panel2[0]);
        dialog.getContentPane().add(scrollPane, BorderLayout.CENTER);


        JTextField finalTextField = textField;
        SelectCategory finalSelectCategory = selectCategory;
        boolean finalSearchBySubcategory = searchBySubcategory;
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                try
                {
                    handleEvent(products,finalTextField.getText(),searchByTitle,searchByCategory,finalSearchBySubcategory,finalSelectCategory,selectSubcategory[0], panel2[0]);
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });



        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e)
            {
                try
                {
                    handleEvent(products,finalTextField.getText(),searchByTitle,searchByCategory,finalSearchBySubcategory,finalSelectCategory,selectSubcategory[0],panel2[0]);
                }
                catch (IOException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });

        //Αν το παράθυρο κλείσει απότομα τότε το προϊόν γίνεται το null
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                product=null;
            }
        });


        dialog.setModal(true);
        dialog.setVisible(true);
    }


    /**
     * Μέθοδος που δημιουργεί το panel με τα προϊόντα όταν αλλάξει ο τίτλος ή η κατηγορία ή η υποκατηγορία.
     *
     * @param products            Το ArrayList που περιέχει τα προϊόντα του καταστήματος
     * @param text                Ο τίτλος που δίνεται από την αναζήτηση
     * @param searchByTitle       Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση τον τίτλο, αλλιώς παίρνει την τιμή false
     * @param searchByCategory    Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση την κατηγορία, αλλιώς παίρνει την
     *                            τιμή false
     * @param searchBySubcategory Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση την υποκατηγορία, αλλιώς παίρνει
     *                            την τιμή false
     * @param selectCategory      Το αντικείμενο της κλάσης SelectCategory με το οποίο γίνεται επιλογή της κατηγορίας
     * @param selectSubcategory   Το αντικείμενο της κλάσης SelectSubcategory με το οποίο γίνεται επιλογή της υποκατηγορίας
     * @param panel               Το panel στο οποίο προσθέτουμε όλα τα panel των προϊόντων που θέλουμε να εμφανίσουμε
     * @throws IOException        Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    private void handleEvent(ArrayList<Product> products, String text,boolean searchByTitle,boolean searchByCategory,boolean searchBySubcategory,SelectCategory selectCategory, SelectSubcategory selectSubcategory, JPanel panel) throws IOException
    {
        dialog.setModal(false);

        JPanel panelShowProducts=new JPanel();
        panelShowProducts.setLayout(new GridLayout(0,2,20,20));

        boolean showProduct;

        for(Product product:products)
        {
            String category=null;
            if(selectCategory!=null)
            {
                category=selectCategory.getCategory();
            }

            String subcategory=null;
            if(selectSubcategory!=null)
            {
                subcategory=selectSubcategory.getSubcategory();
            }
            showProduct=product.isProductShown(searchByTitle,searchByCategory,searchBySubcategory,text,category,subcategory);


            if(showProduct)
            {
                showProduct(panelShowProducts, product);
            }
        }


        panel.setSize(300,300);
        panel.removeAll();
        panel.add(panelShowProducts);

        panelShowProducts.revalidate();
        panelShowProducts.repaint();


        panel.revalidate();
        panel.repaint();

    }

    /**
     * Μέθοδος που δημιουργεί το panel με τα προϊόντα όταν αλλάξει η κατηγορία ή και ο τίτλος ή και η υποκατηγορία.
     *
     * @param products Το ArrayList που περιέχει τα προϊόντα του καταστήματος
     * @param text Ο τίτλος που δίνεται από την αναζήτηση
     * @param searchByTitle Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση τον τίτλο, αλλιώς παίρνει την τιμή false
     * @param searchBySubcategory Η boolean παράμετρος που παίρνει την τιμή true αν γίνεται αναζήτηση με βάση την υποκατηγορία, αλλιώς παίρνει
     *                            την τιμή false
     * @param category Η νέα κατηγορία που επιλέγεται
     * @param selectSubcategory Το αντικείμενο της κλάσης SelectSubcategory με το οποίο γίνεται επιλογή της υποκατηγορίας
     * @param panel Το panel στο οποίο προσθέτουμε όλα τα panel των προϊόντων που θέλουμε να εμφανίσουμε
     * @throws IOException Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    private void handleEvent(ArrayList<Product> products, String text,boolean searchByTitle,boolean searchBySubcategory,String category, SelectSubcategory selectSubcategory, JPanel panel) throws IOException
    {

        dialog.setModal(false);

        JPanel panelShowProducts=new JPanel();
        panelShowProducts.setLayout(new GridLayout(0,2,20,20));

        boolean showProduct;

        for(Product product:products)
        {

            String subcategory=null;
            if(selectSubcategory!=null)
            {
                subcategory=selectSubcategory.getSubcategory();
            }
            showProduct=product.isProductShown(searchByTitle,true,searchBySubcategory,text,category, subcategory);


            if(showProduct)
            {
                showProduct(panelShowProducts, product);
            }
        }


        panel.setSize(300,300);
        panel.removeAll();
        panel.add(panelShowProducts);

        panelShowProducts.revalidate();
        panelShowProducts.repaint();


        panel.revalidate();
        panel.repaint();

    }


    /**
     * Μέθοδος που δέχετα ένα panel, ένα dialog και ένα προϊόν και προσθέτει στο πάνελ που δέχεται ένα πάνελ που περιέχει τα στοιχεία του
     * προϊόντος. Όταν πατηθεί το πάνελ με τα στοιχεία του προϊόντος τότε το dialog που δέχεται ως παράμετρο κλείνει
     *
     * @param panelShowProducts Το πάνελ στο οποίο προστίθεται το πάνελ με τα στοιχεία του προϊόντος
     * @param product           Το προϊόν του οποίου τα στοιχεία υπάρχουν στο panel που προστίθεται στο panel
     * @throws IOException      Αν υπάρξει κάποιο σφάλμα κατά τον χειρισμό του αρχείου categories_subcategories.txt
     */
    private void showProduct(JPanel panelShowProducts,Product product) throws IOException
    {
        JPanel panelProduct;

        panelProduct=ManagerMenuDialogs.show(product);
        //Αν επιλεχθεί το προϊόν τότε κλείσε το dialog και όρισέ το ως το προϊόν που επιλέγεται
        panelProduct.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SearchProduct.this.product = product;
                dialog.dispose();
            }
        });

        panelShowProducts.add(panelProduct);
        panelShowProducts.revalidate();
        panelShowProducts.repaint();
    }


    /**
     * Getter για το προϊόν που επιλέγεται
     *
     * @return το προϊόν που επιλέγεται
     */
    public Product getProduct()
    {
        return product;
    }



}

