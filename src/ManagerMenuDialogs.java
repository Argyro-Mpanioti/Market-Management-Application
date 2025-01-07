import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

public class ManagerMenuDialogs {
    private JDialog dialog;
    private ArrayList<String> returnArray;

    public ManagerMenuDialogs(ArrayList<String[]> cat0_subcat,ArrayList<Product> products)
    {
        makeDialogSubmit(cat0_subcat,products);
    }

    public ManagerMenuDialogs(ArrayList<String> array,ArrayList<String[]> cat0_subcat,boolean askCategory,boolean askSubcategory,int cat0_subcatPosition,boolean[] changes,Product productToEdit) throws IOException
    {
        makeDialogEdit(array,cat0_subcat,askCategory,askSubcategory,cat0_subcatPosition,changes,productToEdit);
    }

    public ManagerMenuDialogs(boolean selectDepleted,boolean selectMostShown,ArrayList<Product> products,ArrayList<String[]> cat0_subcat)
    {
        makeDialogShowStatistics(selectDepleted,selectMostShown,products,cat0_subcat);
    }

    private void makeDialogSubmit(ArrayList<String[]> cat0_subcat,ArrayList<Product> products)
    {
        dialog=new JDialog();
        dialog.setSize(700, 510);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLayout(new GridLayout(0,1));

        JPanel panel=new JPanel();

        returnArray=new ArrayList<>();

        JLabel labelTitle=new JLabel("Δώσε τον τίτλο: ");
        panel.add(labelTitle);
        TextField textFieldTitle=new TextField(10);
        panel.add(textFieldTitle);

        JLabel labelDescription=new JLabel("Δώσε την περιγραφή: ");
        panel.add(labelDescription);
        TextField textFieldDescription=new TextField(10);
        panel.add(textFieldDescription);

        JLabel labelPrice=new JLabel("Δώσε την τιμή: ");
        panel.add(labelPrice);
        TextField textFieldPrice=new TextField(10);
        panel.add(textFieldPrice);


        final SelectCategory selectCategory;

        selectCategory =new SelectCategory(cat0_subcat,true,false,true);
        panel.add(selectCategory.getPanelReturned());


        JButton button=new JButton("Submit");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    String priceString=textFieldPrice.getText();
                    priceString=priceString.replace(",",".");
                    Double.parseDouble(priceString);
                    dialog.dispose();
                    try {
                        returnArray.add(textFieldTitle.getText());
                        returnArray.add(textFieldDescription.getText());
                        returnArray.add(priceString);
                        returnArray.add(selectCategory.getCategory());
                        returnArray.add(selectCategory.getSelectSubcategoryReturn().getSubcategory());
                        returnArray.add(selectCategory.getSelectSubcategoryReturn().getPieces());

                        Manager.continueSubmit(returnArray,products,cat0_subcat);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                catch (NumberFormatException|NullPointerException nullPointerException)
                {
                    JOptionPane.showMessageDialog(dialog,"Δεν έδωσες αριθμό στην τιμή","Σφάλμα τιμής εισόδου",JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panel.add(button);

        dialog.add(panel);
        dialog.setModal(true);
        dialog.setVisible(true);
    }

    private void makeDialogEdit(ArrayList<String> array,ArrayList<String[]> cat0_subcat,boolean askCategory,boolean askSubcategory,int cat0_subcat_position,boolean[] changes,Product productToEdit) throws IOException
    {
        boolean onlyPiecesChange=true;

        for(int i=0;i<=4;i++)
        {
            if(changes[i])
            {
                onlyPiecesChange=false;
            }
        }
        if(!changes[5])
        {
            onlyPiecesChange=false;
        }


        if(onlyPiecesChange)
        {
            returnArray=new ArrayList<>();
            SelectPieces selectPieces=new SelectPieces(productToEdit.getSubcategory());
            returnArray.add(selectPieces.getPieces());
            Manager.continueEdit(returnArray,cat0_subcat,productToEdit,changes);
        }
        else
        {
            final String[] pieces = {String.valueOf(productToEdit.getPieces())};

            dialog=new JDialog();
            dialog.setSize(300, 200);
            dialog.setLocationRelativeTo(null);
            dialog.setResizable(true);
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setLayout(new GridLayout(0,1));

            JPanel panel=new JPanel();

            returnArray=new ArrayList<>();

            ArrayList<TextField> textFields=new ArrayList<>();

            for(String str:array)
            {
                JLabel label=new JLabel("Δώσε "+str+" : ");
                panel.add(label);
                TextField textField=new TextField(10);
                panel.add(textField);
                textFields.add(textField);
            }


            final SelectCategory[] selectCategory = {null};
            final SelectSubcategory[] selectSubcategory = {null};


            if(askCategory)
            {
                selectCategory[0] =new SelectCategory(cat0_subcat,true,false,changes[5]);
                panel.add(selectCategory[0].getPanelReturned());
            }
            else if(askSubcategory)
            {
                selectSubcategory[0] =new SelectSubcategory(cat0_subcat.get(cat0_subcat_position),false,false);
                panel.add(selectSubcategory[0].getPanelReturned());
                if(changes[5])
                {
                    SelectPieces selectPieces=new SelectPieces(selectSubcategory[0].getSubcategory());
                    pieces[0] =selectPieces.getPieces();
                }
            }
            else if(changes[5])
            {
                SelectPieces selectPieces=new SelectPieces(productToEdit.getSubcategory());
                pieces[0] =selectPieces.getPieces();
            }



            JButton button=new JButton("Enter");
            SelectCategory finalSelectCategory = selectCategory[0];
            final SelectSubcategory[] finalSelectSubcategory = {selectSubcategory[0]};
            final String[] finalPieces = {pieces[0]};
            panel.add(button);
            button.addActionListener(new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e)
                {
                    dialog.dispose();
                    try
                    {
                        for(int i=0;i<textFields.size();i++)
                        {
                            returnArray.add(textFields.get(i).getText());
                        }

                        if(askCategory)
                        {
                            returnArray.add(finalSelectCategory.getCategory());
                            returnArray.add(finalSelectCategory.getSelectSubcategoryReturn().getSubcategory());
                        }
                        else if(askSubcategory)
                        {
                            returnArray.add(finalSelectSubcategory[0].getSubcategory());
                        }

                        if(changes[5])
                        {
                            if(askCategory)
                            {
                                finalPieces[0]=selectCategory[0].getSelectSubcategoryReturn().getPieces();
                            }
                            returnArray.add(finalPieces[0]);
                        }

                        Manager.continueEdit(returnArray,cat0_subcat,productToEdit,changes);

                    }
                    catch (IOException ex)
                    {
                        throw new RuntimeException(ex);
                    }
                }
            });

            /*
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    windowClosedAbruptly[0] =true;
                }
            });

             */




            dialog.add(panel);
            dialog.setModal(true);
            dialog.setVisible(true);
        }


    }

    public void makeDialogShowStatistics(boolean selectDepleted,boolean selectMostShown,ArrayList<Product> products,ArrayList<String[]> cat0_subcat)
    {
        JDialog dialog=new JDialog();
        dialog.setSize(950, 700);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setLayout(new BorderLayout());
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JScrollPane scrollPane=new JScrollPane();

        JPanel panel1=new JPanel();

        JPanel panel2=new JPanel();

        dialog.add(panel1,BorderLayout.PAGE_START);
        scrollPane.setViewportView(panel2);
        dialog.getContentPane().add(scrollPane, BorderLayout.CENTER);

        JPanel panelShowProducts=new JPanel();
        panelShowProducts.setLayout(new GridLayout(0,2,20,20));

        if(selectDepleted)
        {
            JLabel labelDepleted=new JLabel("Τα προϊόντα που έχουν εξαντληθεί είναι:");
            panel1.add(labelDepleted);
            for(Product product:products)
            {
                if(product.getPieces()==0)
                {
                    JPanel panelProduct;
                    panelProduct=product.show(cat0_subcat);
                    panelShowProducts.add(panelProduct);
                }
                panel2.setSize(300,300);
                panel2.removeAll();
                panel2.add(panelShowProducts);

                panelShowProducts.revalidate();
                panelShowProducts.repaint();

                panel2.revalidate();
                panel2.repaint();
            }
        }
        else if(selectMostShown)
        {
            int maxOrderCounter=0;
            for(Product product:products)
            {
                if(product.getOrderCounter()>maxOrderCounter)
                {
                    maxOrderCounter=product.getOrderCounter();
                }
            }

            JLabel labelDepleted=new JLabel("Τα προϊόντα που έχουν εμφανιστεί στις περισσότερες παραγγελίες είναι:");
            panel1.add(labelDepleted);
            for(Product product:products)
            {
                if(product.getOrderCounter()==maxOrderCounter)
                {
                    JPanel panelProduct;
                    panelProduct=product.show(cat0_subcat);
                    panelShowProducts.add(panelProduct);

                }
                panel2.setSize(300,300);
                panel2.removeAll();
                panel2.add(panelShowProducts);

                panelShowProducts.revalidate();
                panelShowProducts.repaint();

                panel2.revalidate();
                panel2.repaint();
            }
        }


        dialog.setModal(true);
        dialog.setVisible(true);

    }
}
