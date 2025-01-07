import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;

public class ClientOrder implements Serializable {
    private ArrayList<ProductOrder> productOrders;
    private String date;
    private double cost;


    public ClientOrder(ClientOrder clientOrder)
    {
        productOrders=new ArrayList<>();
        for(ProductOrder productOrder:clientOrder.productOrders)
        {
            productOrders.add(productOrder);
        }
        date=clientOrder.date;
        cost=clientOrder.cost;
    }

    public ClientOrder()
    {
        productOrders =new ArrayList<>();
        cost=0;
    }

    public ArrayList<ProductOrder> getProductOrders() {
        return productOrders;
    }

    public void addClientOrderList(ProductOrder productOrder) {
        productOrders.add(productOrder);
    }


    public void addCost(double cost)
    {
        this.cost+=cost;
    }


    public JPanel show()
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));

        JLabel labelDate=new JLabel("Ημερομηνία παραγγελίας: "+date);
        //panel.add(labelDate,BorderLayout.PAGE_START);
        panel.add(labelDate);



        JPanel panelProducts=new JPanel();

        //panelProducts.setLayout(new GridBagLayout());
        panelProducts.setLayout(new BoxLayout(panelProducts,BoxLayout.Y_AXIS));

        for(ProductOrder productOrder: productOrders)
        {
            JPanel panelProduct=productOrder.getProduct().show(productOrder.getPieces());
            //panelProduct.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
            panelProducts.add(panelProduct);
        }


        //panel.add(panelProducts,BorderLayout.CENTER);
        panel.add(panelProducts);


        JLabel labelCost=new JLabel("Κόστος παραγγελίας: "+cost);
        //panel.add(labelCost,BorderLayout.PAGE_END);
        panel.add(labelCost);

        Border border=BorderFactory.createLineBorder(Color.BLUE);
        panel.setBorder(border);

        return panel;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setDate(String date) {
        this.date = date;
    }


}
