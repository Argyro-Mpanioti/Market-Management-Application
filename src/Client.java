import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class Client extends User {
    private String firstName,lastName;
    private static ClientOrder clientOrder;
    private ArrayList<ClientOrder> history;


    public Client(String firstName,String lastName,String username,String password)
    {
        super(username,password);
        this.firstName=firstName;
        this.lastName=lastName;
        clientOrder=new ClientOrder();
        history=new ArrayList<>();
    }
/*
    public void changeQuantity(String title,double newPieces)
    {
        if(newPieces>0)
        {
            for(int i = 0; i<clientOrder.getProductOrders().size(); i++)
            {
                Product product;
                product=clientOrder.getProductOrders().get(i).getProduct();

                if(product.getTitle().equals(title))
                {
                    //Αφαιρούμε παλιά τιμή προιόντος
                    clientOrder.addCost((-1)*product.getPrice()* clientOrder.getProductOrders().get(i).getPieces());
                    //Προσθέτουμε νέα τιμή προιόντος
                    clientOrder.addCost(product.getPrice()*newPieces);
                    //Ενημερώνουμε την τιμή
                    clientOrder.getProductOrders().get(i).setPieces(newPieces);
                }
            }
        }
        else if(newPieces==0)
        {
            deleteProductFromBasket(title);
        }
        else
        {
            JOptionPane.showMessageDialog("Δεν μπορείς να δώσεις αρνητική ποσότητα",);
        }
    }


    public void deleteProductFromBasket(String title)
    {
        for(int i = 0; i<clientOrder.getProductOrders().size(); i++)
        {
            Product product;
            product=(Product)clientOrder.getProductOrders().get(i).getProduct();
            if(product.getTitle().equals(title))
            {
                clientOrder.getProductOrders().remove(i);
                //Αφαιρούμε παλιά τιμή προιόντος
                clientOrder.addCost((-1)*product.getPrice()*clientOrder.getProductOrders().get(i).getPieces());
            }
        }
    }

 */

    public static ClientOrder getClientOrder() {
        return clientOrder;
    }

    public ArrayList<ProductOrder> getOrder() {
        return clientOrder.getProductOrders();
    }


    public void completeClientOrder()
    {
        history.add(new ClientOrder(clientOrder));
        clientOrder=new ClientOrder();
        //dhmiourgia neou arxeiou

        try(ObjectOutputStream out =new ObjectOutputStream(new FileOutputStream("src/resources/"+getUsername()+".txt",true)))
        {
            out.writeObject(history);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }


    }



    public static void addProductInBasket(ArrayList<String[]> cat0_subcat, ArrayList<Product> products,boolean searchByTitle,boolean searchByCategory) throws IOException
    {
        SearchProduct searchProduct = new SearchProduct(cat0_subcat,products,searchByTitle,searchByCategory);


        Product product=searchProduct.getProduct();
        SelectPieces selectPieces=new SelectPieces(product.getSubcategory());

        double pieces;
        pieces= Double.parseDouble(selectPieces.getPieces());

        if(pieces<=product.getPieces())
        {
            ProductOrder newProductOrder=new ProductOrder(product,pieces);
            clientOrder.addClientOrderList(newProductOrder);
            clientOrder.addCost(product.getPrice()*pieces);
            product.increaseOrderCounter();
            product.setPieces(product.getPieces()-pieces);
            new UpdateFile(products,cat0_subcat);
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Δεν υπάρχει αρκετό απόθεμα σε "+selectPieces.getKgOrPieces()+".","Σφάλμα",JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateBasket()
    {
        new BasketMenu(this);
    }

    public void accessHistory()
    {
        new HistoryMenu(this);
    }


    public ArrayList<ClientOrder> getHistory()
    {
        return history;
    }

    public void setHistory(ArrayList<ClientOrder> history) {
        this.history = history;
    }
}
