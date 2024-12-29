import java.util.ArrayList;

public class ClientOrder {
    private ArrayList<ProductOrder> clientOrderList;
    private String date;
    private double cost;

    public ClientOrder(ArrayList<ProductOrder> clientOrderList, String date, double cost)
    {
        this.clientOrderList=clientOrderList;
        this.date=date;
        this.cost=cost;
    }

    public ClientOrder()
    {
        cost=0;
    }

    public ArrayList<ProductOrder> getClientOrderList() {
        return clientOrderList;
    }

    public void addClientOrderList(ProductOrder productOrder) {
        clientOrderList.add(productOrder);
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public void addCost(double cost)
    {
        this.cost+=cost;
    }
}
