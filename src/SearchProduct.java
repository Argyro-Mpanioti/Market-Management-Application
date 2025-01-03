import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SearchProduct {
    private Product product;

    public SearchProduct(ArrayList<String[]> cat0_subcat, ArrayList<Product> products, boolean searchByTitle, boolean searchByCategory)
    {
        makeDialogSearch(cat0_subcat,products,searchByTitle,searchByCategory);
    }


    private void makeDialogSearch(ArrayList<String[]> cat0_subcat,ArrayList<Product> products,boolean searchByTitle,boolean searchByCategory)
    {
        JDialog dialog=new JDialog();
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

        SelectCategory selectCategory = null;

        if(searchByTitle)
        {
            label=new JLabel("Δώσε τον τίτλο του προϊόντος: ");
            textField=new JTextField(10);
            panel1.add(label);
            panel1.add(textField);
        }
        if(searchByCategory)
        {

            selectCategory=new SelectCategory(cat0_subcat,true,false,false);
            panel1.add(selectCategory.getPanelReturned());

            if(!searchByTitle)
            {

                SelectCategory finalSelectCategory2 = selectCategory;


                panel1.addMouseMotionListener(new MouseAdapter() {
                    @Override
                    public void mouseMoved(MouseEvent e) {

                        dialog.setModal(false);

                        JPanel panelShowProducts=new JPanel();
                        panelShowProducts.setLayout(new GridLayout(0,2,20,20));

                        JPanel panelProduct;


                        for(Product pr:products)
                        {
                            if(pr.getSubcategory().equals(finalSelectCategory2.getSubcategory()))
                            {
                                panelProduct=pr.show(cat0_subcat);
                                panelProduct.addMouseListener(new MouseAdapter() {
                                    @Override
                                    public void mouseClicked(MouseEvent e) {
                                        product=pr;
                                        dialog.dispose();
                                    }
                                });

                                panelShowProducts.add(panelProduct);
                            }
                        }

                        panel2[0].setSize(300,300);
                        panel2[0].removeAll();
                        panel2[0].add(panelShowProducts);

                        panelShowProducts.revalidate();
                        panelShowProducts.repaint();

                        panel2[0].revalidate();
                        panel2[0].repaint();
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
                panelProduct=pr.show(cat0_subcat);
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


        SelectCategory finalSelectCategory=selectCategory;
        JTextField finalTextField = textField;
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                handleEvent(dialog,products,finalTextField,searchByCategory,finalSelectCategory,cat0_subcat,panel2);

            }
        });
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e)
            {

                handleEvent(dialog,products,finalTextField,searchByCategory,finalSelectCategory,cat0_subcat,panel2);

            }
        });


        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                product=null;
            }
        });


        dialog.setModal(true);
        dialog.setVisible(true);
    }


    private void handleEvent(JDialog dialog, ArrayList<Product> products, JTextField finalTextField, boolean searchByCategory,SelectCategory finalSelectCategory,ArrayList<String[]> cat0_subcat,JPanel[] panel2)
    {
        dialog.setModal(false);

        JPanel panelShowProducts=new JPanel();
        panelShowProducts.setLayout(new GridLayout(0,2,20,20));

        JPanel panelProduct;
        for(Product pr:products)
        {
            String productTitle=pr.getTitle().toLowerCase();
            String textSearched=finalTextField.getText().toLowerCase();

            productTitle=replaceSpecialCharacters(productTitle);
            textSearched=replaceSpecialCharacters(textSearched);

            boolean show=productTitle.contains(textSearched);

            if(searchByCategory)
            {
                show=show && pr.getSubcategory().equals(finalSelectCategory.getSubcategory());
            }

            if(show)
            {
                panelProduct=pr.show(cat0_subcat);

                panelProduct.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        product=pr;
                        dialog.dispose();
                    }
                });

                panelShowProducts.add(panelProduct);

                panelShowProducts.revalidate();
                panelShowProducts.repaint();

            }
        }


        panel2[0].setSize(300,300);
        panel2[0].removeAll();
        panel2[0].add(panelShowProducts);

        panelShowProducts.revalidate();
        panelShowProducts.repaint();


        panel2[0].revalidate();
        panel2[0].repaint();

    }


    public Product getProduct()
    {
        return product;
    }

    private String replaceSpecialCharacters(String text)
    {
        text=text.replace("ά","α");
        text=text.replace("έ","ε");
        text=text.replace("ό","ο");
        text=text.replace("ί","ι");
        text=text.replace("ύ","υ");
        text=text.replace("ή","η");
        text=text.replace("ώ","ω");
        text=text.replace("ϊ","ι");
        text=text.replace("ΐ","ι");
        return text;
    }

}

