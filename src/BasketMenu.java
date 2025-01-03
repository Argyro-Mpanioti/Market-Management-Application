import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;

public class BasketMenu {

    private JDialog dialog;
    private JPanel panelUp;
    private JPanel panelCenter;
    private JPanel panelDown;
    private JLabel labelCost;
    JPanel panelShowProducts;
    ArrayList<JPanel> panelProducts;
    private ClientOrder clientOrder;

    public BasketMenu(Client client)
    {
        clientOrder=client.getClientOrder();
        dialog=new JDialog();
        makeDialog(client);
    }

    private void makeDialog(Client client) {

        dialog.setTitle("Καλάθι");
        if(!clientOrder.getProductOrders().isEmpty())
        {
            dialog.setSize(950, 700);
            dialog.setLocationRelativeTo(null);
            dialog.setResizable(true);
            dialog.setLayout(new BorderLayout());
            dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            panelUp = new JPanel();
            panelCenter = new JPanel();
            panelDown = new JPanel();

            labelCost = new JLabel("Κόστος: " + clientOrder.getCost()+" €");
            panelUp.add(labelCost);


            JPanel panelActionsButtons = new JPanel();
            Border borderPanelActionsButtons = BorderFactory.createTitledBorder("Επιλογή δράσης");
            panelActionsButtons.setBorder(borderPanelActionsButtons);

            JRadioButton radioButtonOpenEditMenu = new JRadioButton("Επεξεργασία");
            JRadioButton radioButtonOpenDeleteMenu = new JRadioButton("Διαγραφή");

            final JButton[] buttonEditProductFromOrder = new JButton[1];
            final JButton[] buttonDeleteProductFromOrder = new JButton[1];

            ButtonGroup buttonGroup=new ButtonGroup();
            buttonGroup.add(radioButtonOpenEditMenu);
            buttonGroup.add(radioButtonOpenDeleteMenu);

            panelActionsButtons.add(radioButtonOpenEditMenu);
            panelActionsButtons.add(radioButtonOpenDeleteMenu);

            panelCenter.setLayout(new BorderLayout());

            panelCenter.add(panelActionsButtons,BorderLayout.PAGE_START);

            panelShowProducts = new JPanel();
            Border borderCenter = BorderFactory.createTitledBorder("Προϊόντα καλαθιού");
            panelShowProducts.setBorder(borderCenter);

            panelShowProducts.setLayout(new BoxLayout(panelShowProducts,BoxLayout.Y_AXIS));

            panelProducts=new ArrayList<>();

            for (int i = 0; i<clientOrder.getProductOrders().size(); i++)
            {
                ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                JPanel panelProduct;
                panelProduct=productOrder.getProduct().show(productOrder.getPieces());
                panelProduct.setSize(280,20);
                panelShowProducts.add(panelProduct);
                panelProducts.add(panelProduct);
            }

            radioButtonOpenDeleteMenu.addActionListener(new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e)
                {
                    panelShowProducts.removeAll();
                    panelShowProducts.updateUI();
                    radioButtonOpenDeleteMenu.setEnabled(false);
                    radioButtonOpenEditMenu.setEnabled(true);

                    for (int i = 0; i<clientOrder.getProductOrders().size(); i++)
                    {
                        ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                        JPanel panelProduct;
                        panelProduct=productOrder.getProduct().show(productOrder.getPieces());
                        panelProduct.setSize(280,20);
                        buttonDeleteProductFromOrder[0]=new JButton("Διαγραφή από το καλάθι");

                        buttonDeleteProductFromOrder[0].addActionListener(new ActionListener()
                        {
                            @Override
                            public void actionPerformed(ActionEvent e)
                            {
                                clientOrder.getProductOrders().remove(productOrder);

                                clientOrder.addCost((-1)*productOrder.getProduct().getPrice()* productOrder.getPieces());


                                if(clientOrder.getCost()==0)
                                {
                                    dialog.remove(panelUp);
                                    dialog.remove(panelCenter);
                                    dialog.remove(panelDown);
                                    setBasketMenuEmpty();
                                }
                                else
                                {
                                    panelShowProducts.remove(panelProduct);
                                    labelCost.setText("Κόστος: " + clientOrder.getCost()+" €");

                                    dialog.revalidate();
                                    dialog.repaint();
                                }

                            }
                        });


                        panelProduct.add(buttonDeleteProductFromOrder[0]);
                        panelShowProducts.add(panelProduct);
                    }

                    dialog.revalidate();
                    dialog.repaint();
                }
            });


            radioButtonOpenEditMenu.addActionListener(new ActionListener()
            {
                @Override
                public void actionPerformed(ActionEvent e)
                {
                    panelShowProducts.removeAll();
                    panelShowProducts.updateUI();
                    radioButtonOpenDeleteMenu.setEnabled(true);
                    radioButtonOpenEditMenu.setEnabled(false);

                    for (int i = 0; i<clientOrder.getProductOrders().size(); i++)
                    {
                        ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                        JPanel panelProduct;
                        panelProduct=productOrder.getProduct().show(productOrder.getPieces());
                        panelProduct.setSize(280,20);
                        buttonEditProductFromOrder[0]=new JButton("Επεξεργασία προϊόντος καλαθιού");


                        buttonEditProductFromOrder[0].addActionListener(new ActionListener()
                        {
                            @Override
                            public void actionPerformed(ActionEvent e)
                            {
                                editMenu();
                            }
                        });


                        panelProduct.add(buttonEditProductFromOrder[0]);
                        panelShowProducts.add(panelProduct);
                    }

                    dialog.revalidate();
                    dialog.repaint();
                }
            });




            JButton buttonCompleteOrder=new JButton("Ολοκλήρωση Παραγγελίας");
            panelDown.add(buttonCompleteOrder);

            buttonCompleteOrder.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    clientOrder.setDate(String.valueOf(new Date()));
                    client.completeClientOrder();
                    dialog.remove(panelUp);
                    dialog.remove(panelCenter);
                    dialog.remove(panelDown);

                    JOptionPane.showMessageDialog(dialog, "Η παραγγελία σου ολοκληρώθηκε","Μήνυμα", JOptionPane.INFORMATION_MESSAGE);

                    setBasketMenuEmpty();
                }
            });

            dialog.add(panelUp, BorderLayout.PAGE_START);

            JScrollPane scrollPane = new JScrollPane();
            scrollPane.setViewportView(panelShowProducts);

            panelCenter.add(scrollPane,BorderLayout.CENTER);
            dialog.add(panelCenter,BorderLayout.CENTER);

            dialog.add(panelDown, BorderLayout.PAGE_END);

            dialog.pack();

        }
        else
        {
            setBasketMenuEmpty();
        }
        dialog.setModal(true);
        dialog.setVisible(true);
    }

    private void setBasketMenuEmpty()
    {
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);
        dialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel();

        JLabel label=new JLabel("Το καλάθι είναι άδειο.");

        label.setForeground(Color.red);
        Border borderPanel=BorderFactory.createDashedBorder(Color.GRAY);
        label.setBorder(borderPanel);

        panel.add(label);
        dialog.add(panel);
    }

    private boolean doAction(ActionEvent e,boolean radioButtonDeleteIsSelected,boolean radioButtonEditIsSelected,ClientOrder clientOrder)
    {
        String buttonText;
        boolean actionIsSelected;


        if(e.getActionCommand().equals("Διαγραφή"))
        {
            actionIsSelected=radioButtonDeleteIsSelected;
            buttonText="Διαγραφή από το καλάθι";
        }
        else
        {
            actionIsSelected=radioButtonEditIsSelected;
            buttonText="Επεξεργασία παραγγελίας προϊόντος";
        }


        if(!actionIsSelected)
        {
            for(int i=0;i<panelProducts.size();i++)
            {
                JPanel panelProduct=panelProducts.get(i);
                JButton buttonDoAction=new JButton(buttonText);

                ProductOrder productOrder=clientOrder.getProductOrders().get(i);

                buttonDoAction.addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        clientOrder.getProductOrders().remove(productOrder);
                        clientOrder.addCost((-1)*productOrder.getProduct().getPrice()* productOrder.getPieces());

                        if(clientOrder.getCost()==0)
                        {
                            dialog.remove(panelUp);
                            dialog.remove(panelCenter);
                            dialog.remove(panelDown);
                            setBasketMenuEmpty();
                        }
                        else
                        {
                            panelShowProducts.remove(panelProduct);
                            clientOrder.setCost(Math.round(clientOrder.getCost()*100)/100);
                            labelCost.setText("Κόστος: " + clientOrder.getCost()+" €");

                            dialog.revalidate();
                            dialog.repaint();
                        }

                    }
                });

                panelProduct.add(buttonDoAction);
                panelShowProducts.revalidate();
                panelShowProducts.repaint();

                actionIsSelected=true;

            }
        }
        return(actionIsSelected);
    }

    private int editMenu()
    {
        JDialog dialog1=new JDialog();
        dialog1.setSize(400, 300);
        dialog1.setLocationRelativeTo(null);
        dialog1.setResizable(true);
        dialog1.setLayout(new BorderLayout());
        dialog1.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel=new JPanel();

        JLabel label=new JLabel("Δώσε νέα ποσότητα");
        JSpinner spinner=new JSpinner();

        panel.add(label);
        panel.add(spinner);

        dialog1.add(panel);
        dialog1.setModal(true);
        dialog1.setVisible(true);


        return (int) spinner.getValue();

    }


}
