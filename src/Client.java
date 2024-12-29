import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Client extends User {
    private String firstName,lastName;
    private ClientOrder clientOrder;
    private ArrayList<ClientOrder> history;



    public Client(String firstName,String lastName,String username,String password)
    {
        super(username,password);
        this.firstName=firstName;
        this.lastName=lastName;
        clientOrder=new ClientOrder();
        history=new ArrayList<>();
    }

    public void changeQuantity(String title,int newPieces)
    {
        if(newPieces>0)
        {
            for(int i=0;i<clientOrder.getClientOrderList().size();i++)
            {
                Product product;
                product=clientOrder.getClientOrderList().get(i).getProduct();

                if(product.getTitle().equals(title))
                {
                    //Αφαιρούμε παλιά τιμή προιόντος
                    clientOrder.addCost((-1)*product.getPrice()* product.getPieces());
                    //Προσθέτουμε νέα τιμή προιόντος
                    clientOrder.addCost(product.getPrice()*newPieces);
                    //Ενημερώνουμε την τιμή
                    clientOrder.getClientOrderList().get(i).setPieces(newPieces);
                }
            }
        }
        else if(newPieces==0)
        {
            deleteProductFromBasket(title);
        }
        else
        {
            WriteText writeText=new WriteText("Δεν μπορείς να δώσεις αρνητική ποσότητα");
        }
    }

    public void deleteProductFromBasket(String title)
    {
        for(int i=0;i<clientOrder.getClientOrderList().size();i++)
        {
            Product product;
            product=(Product)clientOrder.getClientOrderList().get(i).getProduct();
            if(product.getTitle().equals(title))
            {
                clientOrder.getClientOrderList().remove(i);
                //Αφαιρούμε παλιά τιμή προιόντος
                clientOrder.addCost((-1)*product.getPrice()* product.getPieces());
            }
        }
    }

    public ArrayList<ProductOrder> getOrder() {
        return clientOrder.getClientOrderList();
    }

    public void setOrderDate(String date)
    {
        clientOrder.setDate(date);
    }

    public void completeClientOrder()
    {
        history.add(clientOrder);
        clientOrder=new ClientOrder();
    }

    public ArrayList<ClientOrder> getHistory()
    {
        return history;
    }


    public void addProductInBasket(ArrayList<Product> products)
    {
        String title;
        int pieces;
        String piecesString;

        ReadText readText;

        readText=new ReadText("τίτλο");
        title= readText.getText();



        for(Product product:products)
        {
            if(product.getTitle().equals(title))
            {
                String kgOrPieces;
                if(product.getSubcategory().equals("Φρούτα")||product.getSubcategory().equals("Λαχανικά"))
                {
                    kgOrPieces="κιλά";
                }
                else
                {
                    kgOrPieces="τεμάχια";
                }
                readText=new ReadText(kgOrPieces);
                piecesString= readText.getText();
                pieces=Integer.parseInt(piecesString);

                if(pieces<=product.getPieces())
                {
                    ProductOrder newProductOrder=new ProductOrder(product,pieces);
                    clientOrder.addClientOrderList(newProductOrder);
                    clientOrder.addCost(product.getPrice()*product.getPieces());
                    product.increaseOrderCounter();
                }
                else
                {
                    WriteText writeText=new WriteText("Όχι αρκετά "+kgOrPieces);
                }
            }
        }
    }

    public void updateBasket(ArrayList<Product> products)
    {
        ChangeQuantityOrDelete changeQuantityOrDelete=new ChangeQuantityOrDelete();
        String answer=changeQuantityOrDelete.getAnswer();

        if(answer.equals("Αλλαγή ποσότητας"))
        {
            String title;
            String newPiecesString;
            int newPieces;

            ReadText readText;

            readText=new ReadText("τίτλο");
            title=readText.getText();

            readText=new ReadText("νέα ποσότητα");
            newPiecesString=readText.getText();

            newPieces=Integer.parseInt(newPiecesString);

            changeQuantity(title,newPieces);
        }
        else if(answer.equals("Διαγραφή προϊόντος από το καλάθι"))
        {
            ReadText readText;

            readText=new ReadText("τίτλο");
            String title=readText.getText();

            deleteProductFromBasket(title);
            for(Product product:products)
            {
                if(product.getTitle().equals(title))
                {
                    product.decreaseOrderCounter();
                }
            }
        }
    }

    public ArrayList<Product> completeOrder(ArrayList<Product> products) throws IOException
    {
        ReadText readText=new ReadText("ημερομηνία");
        String date=readText.getText();

        String titleOrdered;
        int piecesOrdered;
        Product product;

        setOrderDate(date);

        completeClientOrder();

        //Ενημέρωση κομματιών/κιλών
        for(ProductOrder thisOrder: getOrder())
        {
            product=thisOrder.getProduct();
            piecesOrdered=thisOrder.getPieces();
            titleOrdered=product.getTitle();

            //Ενημέρωση κομματιών/κιλών στον πίνακα products
            for(Product pr:products)
            {
                if(pr.getTitle().equals(titleOrdered))
                {
                    pr.setPieces(pr.getPieces()-piecesOrdered);
                }
            }


            //Ενημέρωση κομματιών/κιλών στο αρχείο
            String title;
            int newPieces;
            int oldPieces;
            String oldPiecesString;

            String subcategory="";

            try (BufferedReader in = new BufferedReader(new FileReader("products.txt"));
                 BufferedWriter out = new BufferedWriter(new FileWriter("products.txt")))
            {
                String line2;
                while((line2=in.readLine())!=null)
                {
                    if(line2.startsWith("Τίτλος:"))
                    {
                        title=line2.substring(8);
                        if(titleOrdered.equals(title))
                        {
                            for(int i=0;i<4;i++)
                            {
                                line2=in.readLine();
                                out.write(line2);
                                if(i==2)
                                {
                                    subcategory=line2.substring(14);
                                }
                            }
                            line2=in.readLine();
                            oldPiecesString=line2.substring(10);
                            oldPieces=Integer.parseInt(oldPiecesString);
                            if(piecesOrdered>oldPieces)
                            {
                                WriteText writeText=new WriteText("Δε φτάνουν τα κομμάτια");
                            }
                            else
                            {
                                newPieces=oldPieces-piecesOrdered;
                                out.write("Ποσότητα: "+newPieces);

                                if(subcategory.equals("Φρούτα")||subcategory.equals("Λαχανικά"))
                                {
                                    out.write("kg\n");
                                }
                                else
                                {
                                    out.write(" τεμάχια\n");
                                }
                            }
                        }
                        else
                        {
                            out.write(line2);
                        }
                    }
                    else
                    {
                        out.write(line2);
                    }
                }
            }
        }
        return products;
    }

    public static ArrayList<Client> initializationClients() throws IOException
    {
        ArrayList<Client> clientList=new ArrayList<>();

        String username="";
        String password="";

        String line;

        String[] arrayLine;

        Client client;

        InputStream f;
        f = Main.class.getResourceAsStream("/resources/client_details.txt");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(f)))
        {
            while((line=in.readLine())!=null)
            {
                arrayLine=line.split("[:\\s\\,]");
                for(int i=2;i<arrayLine.length;i++)
                {
                    if(arrayLine[i-2].equals("Username"))
                    {
                        username=arrayLine[i];
                    }
                    else if(arrayLine[i-2].equals("password"))
                    {
                        password=arrayLine[i];
                    }
                }
                client=new Client("firstName","lastName",username,password);
                clientList.add(client);
            }
        }
        return clientList;
    }
}
